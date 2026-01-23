import { NgModule } from '@angular/core';
import { RouterModule, Routes } from '@angular/router';
import { LeaveListComponent } from './components/leave-list/leave-list.component';
import { LeaveApplyComponent } from './components/leave-apply/leave-apply.component';
import { LeaveAuditComponent } from './components/leave-audit/leave-audit.component';
import { LoginComponent } from './components/login/login.component';
import { AuthGuard } from './guards/auth.guard';

const routes: Routes = [
  { path: 'login', component: LoginComponent },
  { path: '', component: LeaveListComponent, canActivate: [AuthGuard] },
  { path: 'apply', component: LeaveApplyComponent, canActivate: [AuthGuard] },
  { path: 'audit/:id/:level', component: LeaveAuditComponent, canActivate: [AuthGuard] },
  { path: '**', redirectTo: '' }
];

@NgModule({
  imports: [RouterModule.forRoot(routes)],
  exports: [RouterModule]
})
export class AppRoutingModule { }
