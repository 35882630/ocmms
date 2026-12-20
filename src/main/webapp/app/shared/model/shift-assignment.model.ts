import { type ShiftAssignmentStatus } from '@/shared/model/enumerations/shift-assignment-status.model';
import { type IOrganizationMember } from '@/shared/model/organization-member.model';
import { type IProductionShiftSchedule } from '@/shared/model/production-shift-schedule.model';

export interface IShiftAssignment {
  id?: number;
  assignmentCode?: string;
  assignmentRole?: string | null;
  status?: keyof typeof ShiftAssignmentStatus;
  assignedAt?: Date;
  memo?: string | null;
  createdBy?: string | null;
  createdDate?: Date | null;
  lastModifiedBy?: string | null;
  lastModifiedDate?: Date | null;
  schedule?: IProductionShiftSchedule;
  member?: IOrganizationMember;
}

export class ShiftAssignment implements IShiftAssignment {
  constructor(
    public id?: number,
    public assignmentCode?: string,
    public assignmentRole?: string | null,
    public status?: keyof typeof ShiftAssignmentStatus,
    public assignedAt?: Date,
    public memo?: string | null,
    public createdBy?: string | null,
    public createdDate?: Date | null,
    public lastModifiedBy?: string | null,
    public lastModifiedDate?: Date | null,
    public schedule?: IProductionShiftSchedule,
    public member?: IOrganizationMember,
  ) {}
}
