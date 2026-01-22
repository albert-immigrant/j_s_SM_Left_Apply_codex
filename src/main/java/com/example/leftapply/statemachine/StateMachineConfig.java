package com.example.leftapply.statemachine;

import java.util.EnumSet;
import org.springframework.context.annotation.Configuration;
import org.springframework.statemachine.config.EnableStateMachineFactory;
import org.springframework.statemachine.config.EnumStateMachineConfigurerAdapter;
import org.springframework.statemachine.config.builders.StateMachineStateConfigurer;
import org.springframework.statemachine.config.builders.StateMachineTransitionConfigurer;

@Configuration
@EnableStateMachineFactory
public class StateMachineConfig extends EnumStateMachineConfigurerAdapter<LeaveState, LeaveEvent> {

  @Override
  public void configure(StateMachineStateConfigurer<LeaveState, LeaveEvent> states) throws Exception {
    states.withStates().initial(LeaveState.APPLIED).states(EnumSet.allOf(LeaveState.class));
  }

  @Override
  public void configure(StateMachineTransitionConfigurer<LeaveState, LeaveEvent> transitions) throws Exception {
    transitions
        .withExternal()
        .source(LeaveState.APPLIED)
        .target(LeaveState.L1_PENDING)
        .event(LeaveEvent.SUBMIT)
        .and()
        .withExternal()
        .source(LeaveState.RETURNED)
        .target(LeaveState.L1_PENDING)
        .event(LeaveEvent.SUBMIT)
        .and()
        .withExternal()
        .source(LeaveState.L1_PENDING)
        .target(LeaveState.L2_PENDING)
        .event(LeaveEvent.L1_PASS)
        .and()
        .withExternal()
        .source(LeaveState.L1_PENDING)
        .target(LeaveState.RETURNED)
        .event(LeaveEvent.L1_RETURN)
        .and()
        .withExternal()
        .source(LeaveState.L1_PENDING)
        .target(LeaveState.REJECTED)
        .event(LeaveEvent.L1_REJECT)
        .and()
        .withExternal()
        .source(LeaveState.L2_PENDING)
        .target(LeaveState.APPROVED)
        .event(LeaveEvent.L2_PASS)
        .and()
        .withExternal()
        .source(LeaveState.L2_PENDING)
        .target(LeaveState.L1_PENDING)
        .event(LeaveEvent.L2_RETURN)
        .and()
        .withExternal()
        .source(LeaveState.L2_PENDING)
        .target(LeaveState.REJECTED)
        .event(LeaveEvent.L2_REJECT)
        .and()
        .withExternal()
        .source(LeaveState.APPLIED)
        .target(LeaveState.CANCELLED)
        .event(LeaveEvent.CANCEL)
        .and()
        .withExternal()
        .source(LeaveState.L1_PENDING)
        .target(LeaveState.CANCELLED)
        .event(LeaveEvent.CANCEL)
        .and()
        .withExternal()
        .source(LeaveState.L2_PENDING)
        .target(LeaveState.CANCELLED)
        .event(LeaveEvent.CANCEL)
        .and()
        .withExternal()
        .source(LeaveState.RETURNED)
        .target(LeaveState.CANCELLED)
        .event(LeaveEvent.CANCEL);
  }
}
