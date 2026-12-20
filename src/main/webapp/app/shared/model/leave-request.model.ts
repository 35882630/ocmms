import { type LeaveRequestStatus } from '@/shared/model/enumerations/leave-request-status.model';
import { type LeaveType } from '@/shared/model/enumerations/leave-type.model';
import { type IOrganizationMember } from '@/shared/model/organization-member.model';

export interface ILeaveRequest {
  id?: number;
  requestCode?: string;
  leaveType?: keyof typeof LeaveType | null;
  startDateTime?: Date | null;
  endDateTime?: Date | null;
  approveDateTime?: Date | null;
  requestDate?: Date | null;
  durationHours?: number | null;
  description?: string | null;
  attachments?: string | null;
  status?: keyof typeof LeaveRequestStatus;
  submittedAt?: Date | null;
  decisionComment?: string | null;
  createdBy?: string | null;
  createdDate?: Date | null;
  lastModifiedBy?: string | null;
  lastModifiedDate?: Date | null;
  requestor?: IOrganizationMember | null;
  approver?: IOrganizationMember | null;
}

export class LeaveRequest implements ILeaveRequest {
  constructor(
    public id?: number,
    public requestCode?: string,
    public leaveType?: keyof typeof LeaveType | null,
    public startDateTime?: Date | null,
    public endDateTime?: Date | null,
    public approveDateTime?: Date | null,
    public requestDate?: Date | null,
    public durationHours?: number | null,
    public description?: string | null,
    public attachments?: string | null,
    public status?: keyof typeof LeaveRequestStatus,
    public submittedAt?: Date | null,
    public decisionComment?: string | null,
    public createdBy?: string | null,
    public createdDate?: Date | null,
    public lastModifiedBy?: string | null,
    public lastModifiedDate?: Date | null,
    public requestor?: IOrganizationMember | null,
    public approver?: IOrganizationMember | null,
  ) {}
}
