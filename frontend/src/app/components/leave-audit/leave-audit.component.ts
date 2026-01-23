import { Component, OnInit } from '@angular/core';
import { ActivatedRoute, Router } from '@angular/router';
import { FormBuilder, FormGroup, Validators } from '@angular/forms';
import { LeaveRequestService } from '../../services/leave-request.service';
import { LeaveRequest } from '../../models/leave-request.model';

@Component({
  selector: 'app-leave-audit',
  templateUrl: './leave-audit.component.html',
  styleUrls: ['./leave-audit.component.css']
})
export class LeaveAuditComponent implements OnInit {
  leaveId: number | null = null;
  leave: LeaveRequest | null = null;
  auditForm: FormGroup;
  level: 'l1' | 'l2' = 'l1';
  loading = false;
  submitting = false;
  error: string | null = null;

  constructor(
    private route: ActivatedRoute,
    private router: Router,
    private fb: FormBuilder,
    private leaveService: LeaveRequestService
  ) {
    this.auditForm = this.fb.group({
      action: ['', [Validators.required]],
      comment: ['']
    });
  }

  ngOnInit(): void {
    this.route.params.subscribe(params => {
      this.leaveId = +params['id'];
      this.level = params['level'] || 'l1';
      this.loadLeave();
    });
  }

  loadLeave(): void {
    if (!this.leaveId) return;
    
    this.loading = true;
    this.leaveService.getAll().subscribe(
      (leaves) => {
        this.leave = leaves.find(l => l.id === this.leaveId) || null;
        this.loading = false;
        if (!this.leave) {
          this.error = 'Leave request not found';
        }
      },
      (error) => {
        this.error = 'Failed to load leave request';
        this.loading = false;
        console.error(error);
      }
    );
  }

  onSubmit(): void {
    if (this.auditForm.valid && this.leaveId) {
      this.submitting = true;
      this.error = null;

      const action = this.auditForm.value;
      
      const auditCall = this.level === 'l1' 
        ? this.leaveService.auditL1(this.leaveId, action)
        : this.leaveService.auditL2(this.leaveId, action);

      auditCall.subscribe(
        () => {
          this.submitting = false;
          alert('Audit action completed successfully!');
          this.router.navigate(['/']);
        },
        (error) => {
          this.submitting = false;
          this.error = error.error?.message || 'Failed to perform audit action';
          console.error(error);
        }
      );
    }
  }

  formatDate(date: string | undefined): string {
    if (!date) return '';
    return new Date(date).toLocaleDateString();
  }
}
