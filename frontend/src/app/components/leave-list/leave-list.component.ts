import { Component, OnInit } from '@angular/core';
import { LeaveRequestService } from '../../services/leave-request.service';
import { LeaveRequest } from '../../models/leave-request.model';

@Component({
  selector: 'app-leave-list',
  templateUrl: './leave-list.component.html',
  styleUrls: ['./leave-list.component.css']
})
export class LeaveListComponent implements OnInit {
  leaves: LeaveRequest[] = [];
  loading = false;
  error: string | null = null;

  constructor(private leaveService: LeaveRequestService) { }

  ngOnInit(): void {
    this.loadLeaves();
  }

  loadLeaves(): void {
    this.loading = true;
    this.error = null;
    this.leaveService.getAll().subscribe(
      (data) => {
        this.leaves = data;
        this.loading = false;
      },
      (error) => {
        this.error = 'Failed to load leave requests';
        this.loading = false;
        console.error(error);
      }
    );
  }

  cancelLeave(id: number): void {
    if (confirm('Are you sure you want to cancel this leave request?')) {
      this.leaveService.cancel(id).subscribe(
        () => {
          this.loadLeaves();
        },
        (error) => {
          alert('Failed to cancel leave request');
          console.error(error);
        }
      );
    }
  }

  getStateClass(state: string | undefined): string {
    if (!state) return 'badge';
    const stateLower = state.toLowerCase();
    if (stateLower.includes('approved')) return 'badge badge-approved';
    if (stateLower.includes('rejected')) return 'badge badge-rejected';
    if (stateLower.includes('cancelled')) return 'badge badge-cancelled';
    return 'badge badge-pending';
  }

  formatDate(date: string | undefined): string {
    if (!date) return '';
    return new Date(date).toLocaleDateString();
  }
}
