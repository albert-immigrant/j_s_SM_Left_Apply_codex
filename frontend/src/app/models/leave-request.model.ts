export interface LeaveRequest {
  id?: number;
  applicant: string;
  startAt: string;
  endAt: string;
  reason: string;
  state?: string;
  createdAt?: string;
  updatedAt?: string;
}

export interface AuditActionRequest {
  action: string;
  comment?: string;
}
