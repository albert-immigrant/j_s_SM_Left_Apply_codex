package com.example.leftapply.dto;

import com.fasterxml.jackson.annotation.JsonFormat;
import jakarta.validation.constraints.AssertTrue;
import jakarta.validation.constraints.FutureOrPresent;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import java.time.LocalDate;

public class LeaveRequestDto {

  @NotBlank
  private String applicant;

  @NotNull
  @FutureOrPresent
  @JsonFormat(pattern = "yyyy-MM-dd")
  private LocalDate startAt;

  @NotNull
  @FutureOrPresent
  @JsonFormat(pattern = "yyyy-MM-dd")
  private LocalDate endAt;

  @NotBlank
  private String reason;

  public String getApplicant() {
    return applicant;
  }

  public void setApplicant(String applicant) {
    this.applicant = applicant;
  }

  public LocalDate getStartAt() {
    return startAt;
  }

  public void setStartAt(LocalDate startAt) {
    this.startAt = startAt;
  }

  public LocalDate getEndAt() {
    return endAt;
  }

  public void setEndAt(LocalDate endAt) {
    this.endAt = endAt;
  }

  public String getReason() {
    return reason;
  }

  public void setReason(String reason) {
    this.reason = reason;
  }

  @AssertTrue(message = "endAt must be on or after startAt")
  public boolean isRangeValid() {
    if (startAt == null || endAt == null) {
      return true;
    }
    return !endAt.isBefore(startAt);
  }
}
