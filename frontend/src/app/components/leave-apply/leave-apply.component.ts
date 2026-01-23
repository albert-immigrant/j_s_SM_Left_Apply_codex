import { Component, OnInit } from '@angular/core';
import { Router } from '@angular/router';
import { FormBuilder, FormGroup, Validators } from '@angular/forms';
import { LeaveRequestService } from '../../services/leave-request.service';

@Component({
  selector: 'app-leave-apply',
  templateUrl: './leave-apply.component.html',
  styleUrls: ['./leave-apply.component.css']
})
export class LeaveApplyComponent implements OnInit {
  leaveForm: FormGroup;
  submitting = false;
  error: string | null = null;

  constructor(
    private fb: FormBuilder,
    private leaveService: LeaveRequestService,
    private router: Router
  ) {
    this.leaveForm = this.fb.group({
      applicant: ['', [Validators.required]],
      startAt: ['', [Validators.required]],
      endAt: ['', [Validators.required]],
      reason: ['', [Validators.required]]
    }, { validators: this.dateRangeValidator });
  }

  ngOnInit(): void {
  }

  dateRangeValidator(form: FormGroup) {
    const startAt = form.get('startAt')?.value;
    const endAt = form.get('endAt')?.value;
    
    if (startAt && endAt) {
      const start = new Date(startAt);
      const end = new Date(endAt);
      const today = new Date();
      today.setHours(0, 0, 0, 0);
      
      if (start < today) {
        return { pastDate: true };
      }
      
      if (end < start) {
        return { invalidRange: true };
      }
    }
    
    return null;
  }

  onSubmit(): void {
    if (this.leaveForm.valid) {
      this.submitting = true;
      this.error = null;
      
      const formValue = this.leaveForm.value;
      const leaveRequest = {
        applicant: formValue.applicant,
        startAt: formValue.startAt,
        endAt: formValue.endAt,
        reason: formValue.reason
      };

      this.leaveService.apply(leaveRequest).subscribe(
        () => {
          this.submitting = false;
          alert('Leave request submitted successfully!');
          this.router.navigate(['/']);
        },
        (error) => {
          this.submitting = false;
          this.error = error.error?.message || 'Failed to submit leave request';
          console.error(error);
        }
      );
    }
  }

  getFieldError(fieldName: string): string {
    const field = this.leaveForm.get(fieldName);
    if (field?.hasError('required') && field?.touched) {
      return `${fieldName} is required`;
    }
    return '';
  }

  getFormError(): string {
    if (this.leaveForm.hasError('pastDate')) {
      return 'Start date cannot be in the past';
    }
    if (this.leaveForm.hasError('invalidRange')) {
      return 'End date must be on or after start date';
    }
    return '';
  }
}
