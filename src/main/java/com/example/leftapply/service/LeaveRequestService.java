package com.example.leftapply.service;

import com.example.leftapply.dto.AuditActionRequest;
import com.example.leftapply.dto.LeaveRequestDto;
import com.example.leftapply.model.LeaveRequest;
import com.example.leftapply.repository.LeaveRequestRepository;
import com.example.leftapply.statemachine.LeaveEvent;
import com.example.leftapply.statemachine.LeaveState;
import java.util.List;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.statemachine.StateMachine;
import org.springframework.statemachine.config.StateMachineFactory;
import org.springframework.statemachine.support.DefaultStateMachineContext;

@Service
public class LeaveRequestService {

  private final LeaveRequestRepository repository;
  private final StateMachineFactory<LeaveState, LeaveEvent> factory;

  public LeaveRequestService(
      LeaveRequestRepository repository,
      StateMachineFactory<LeaveState, LeaveEvent> factory) {
    this.repository = repository;
    this.factory = factory;
  }

  public LeaveRequest apply(LeaveRequestDto dto) {
    var request = new LeaveRequest();
    request.setApplicant(dto.getApplicant());
    request.setStartAt(dto.getStartAt());
    request.setEndAt(dto.getEndAt());
    request.setReason(dto.getReason());
    request.setState(LeaveState.APPLIED);
    request = repository.save(request);
    return publishStateEvent(request, LeaveEvent.SUBMIT);
  }

  @Transactional
  public LeaveRequest cancel(Long id) {
    var request = findById(id);
    if (request.getState() == LeaveState.APPROVED
        || request.getState() == LeaveState.REJECTED
        || request.getState() == LeaveState.CANCELLED) {
      throw new IllegalStateException("Cannot cancel a completed request.");
    }
    request.setComment("Canceled by applicant");
    return publishStateEvent(request, LeaveEvent.CANCEL);
  }

  @Transactional
  public LeaveRequest auditL1(Long id, AuditActionRequest action) {
    var request = findById(id);
    var event = mapAction(action.getAction(), true);
    request.setComment(action.getComment());
    return publishStateEvent(request, event);
  }

  @Transactional
  public LeaveRequest auditL2(Long id, AuditActionRequest action) {
    var request = findById(id);
    var event = mapAction(action.getAction(), false);
    request.setComment(action.getComment());
    return publishStateEvent(request, event);
  }

  public List<LeaveRequest> listAll() {
    return repository.findAll();
  }

  private LeaveRequest findById(Long id) {
    return repository
        .findById(id)
        .orElseThrow(() -> new IllegalArgumentException("Leave request not found: " + id));
  }

  private LeaveRequest publishStateEvent(LeaveRequest request, LeaveEvent event) {
    var machine = buildMachine(request);
    if (!machine.sendEvent(event)) {
      throw new IllegalStateException("Unable to process event: " + event);
    }
    request.setState(machine.getState().getId());
    return repository.save(request);
  }

  private StateMachine<LeaveState, LeaveEvent> buildMachine(LeaveRequest request) {
    var stateMachine = factory.getStateMachine(request.getId().toString());
    stateMachine.stop();
    stateMachine
        .getStateMachineAccessor()
        .doWithAllRegions(
            access ->
                access.resetStateMachine(
                    new DefaultStateMachineContext<>(request.getState(), null, null, null)));
    stateMachine.start();
    return stateMachine;
  }

  private LeaveEvent mapAction(String action, boolean isL1) {
    return switch (action.toLowerCase()) {
      case "pass" -> isL1 ? LeaveEvent.L1_PASS : LeaveEvent.L2_PASS;
      case "return" -> isL1 ? LeaveEvent.L1_RETURN : LeaveEvent.L2_RETURN;
      case "reject" -> isL1 ? LeaveEvent.L1_REJECT : LeaveEvent.L2_REJECT;
      default -> throw new IllegalArgumentException("Unknown action: " + action);
    };
  }
}
