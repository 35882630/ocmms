import { type AttendanceSource } from '@/shared/model/enumerations/attendance-source.model';
import { type AttendanceStatus } from '@/shared/model/enumerations/attendance-status.model';
import { type ILeaveRequest } from '@/shared/model/leave-request.model';
import { type IOrganizationMember } from '@/shared/model/organization-member.model';
import { type IRfidReadRecord } from '@/shared/model/rfid-read-record.model';
import { type IShiftAssignment } from '@/shared/model/shift-assignment.model';
export interface IAttendanceRecord {
  id?: number;
  recordCode?: string;
  workDate?: Date;
  checkInAt?: Date | null;
  checkOutAt?: Date | null;
  breakMinutes?: number | null;
  workedMinutes?: number | null;
  overtimeMinutes?: number | null;
  lateMinutes?: number | null;
  earlyLeaveMinutes?: number | null;
  status?: keyof typeof AttendanceStatus;
  source?: keyof typeof AttendanceSource;
  correctionReason?: string | null;
  createdBy?: string | null;
  createdDate?: Date | null;
  lastModifiedBy?: string | null;
  lastModifiedDate?: Date | null;
  member?: IOrganizationMember;
  shiftAssignment?: IShiftAssignment | null;
  leaveRequest?: ILeaveRequest | null;
  checkInRead?: IRfidReadRecord | null;
  checkOutRead?: IRfidReadRecord | null;
}

export class AttendanceRecord implements IAttendanceRecord {
  constructor(
    public id?: number,
    public recordCode?: string,
    public workDate?: Date,
    public checkInAt?: Date | null,
    public checkOutAt?: Date | null,
    public breakMinutes?: number | null,
    public workedMinutes?: number | null,
    public overtimeMinutes?: number | null,
    public lateMinutes?: number | null,
    public earlyLeaveMinutes?: number | null,
    public status?: keyof typeof AttendanceStatus,
    public source?: keyof typeof AttendanceSource,
    public correctionReason?: string | null,
    public createdBy?: string | null,
    public createdDate?: Date | null,
    public lastModifiedBy?: string | null,
    public lastModifiedDate?: Date | null,
    public member?: IOrganizationMember,
    public shiftAssignment?: IShiftAssignment | null,
    public leaveRequest?: ILeaveRequest | null,
    public checkInRead?: IRfidReadRecord | null,
    public checkOutRead?: IRfidReadRecord | null,
  ) {}
}
