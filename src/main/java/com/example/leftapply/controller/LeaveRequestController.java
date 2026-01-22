package com.example.leftapply.controller;

import com.example.leftapply.dto.AuditActionRequest;
import com.example.leftapply.dto.LeaveRequestDto;
import com.example.leftapply.model.LeaveRequest;
import com.example.leftapply.service.LeaveRequestService;
import jakarta.validation.Valid;
import java.util.List;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/leaves")
public class LeaveRequestController {

  private final LeaveRequestService service;

  public LeaveRequestController(LeaveRequestService service) {
    this.service = service;
  }

  @PostMapping
  public ResponseEntity<LeaveRequest> apply(@Valid @RequestBody LeaveRequestDto request) {
    var created = service.apply(request);
    return ResponseEntity.ok(created);
  }

  @PostMapping("/{id}/cancel")
  public ResponseEntity<LeaveRequest> cancel(@PathVariable Long id) {
    return ResponseEntity.ok(service.cancel(id));
  }

  @PostMapping("/{id}/l1")
  public ResponseEntity<LeaveRequest> auditL1(
      @PathVariable Long id, @Valid @RequestBody AuditActionRequest actionRequest) {
    return ResponseEntity.ok(service.auditL1(id, actionRequest));
  }

  @PostMapping("/{id}/l2")
  public ResponseEntity<LeaveRequest> auditL2(
      @PathVariable Long id, @Valid @RequestBody AuditActionRequest actionRequest) {
    return ResponseEntity.ok(service.auditL2(id, actionRequest));
  }

  @GetMapping
  public List<LeaveRequest> listAll() {
    return service.listAll();
  }
}
