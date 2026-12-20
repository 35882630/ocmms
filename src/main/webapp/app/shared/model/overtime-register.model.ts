import { type CompensationType } from '@/shared/model/enumerations/compensation-type.model';
import { type OvertimeRate } from '@/shared/model/enumerations/overtime-rate.model';
import { type OvertimeRequestStatus } from '@/shared/model/enumerations/overtime-request-status.model';
import { type OvertimeType } from '@/shared/model/enumerations/overtime-type.model';
import { type IOrganizationMember } from '@/shared/model/organization-member.model';
export interface IOvertimeRegister {
  id?: number;
  requestCode?: string;
  startDateTime?: Date | null;
  endDateTime?: Date | null;
  description?: string | null;
  overtimeHours?: number | null;
  approvedHours?: number | null;
  confirmedHours?: number | null;
  payroll?: keyof typeof OvertimeRate | null;
  overtimeType?: keyof typeof OvertimeType | null;
  compensationType?: keyof typeof CompensationType | null;
  status?: keyof typeof OvertimeRequestStatus;
  submittedAt?: Date | null;
  requestDate?: Date | null;
  requestApproveDate?: Date | null;
  confirmApproveDate?: Date | null;
  memo?: string | null;
  createdBy?: string | null;
  createdDate?: Date | null;
  lastModifiedBy?: string | null;
  lastModifiedDate?: Date | null;
  requester?: IOrganizationMember | null;
  approvedBy?: IOrganizationMember | null;
  confirmedBy?: IOrganizationMember | null;
}

export class OvertimeRegister implements IOvertimeRegister {
  constructor(
    public id?: number,
    public requestCode?: string,
    public startDateTime?: Date | null,
    public endDateTime?: Date | null,
    public description?: string | null,
    public overtimeHours?: number | null,
    public approvedHours?: number | null,
    public confirmedHours?: number | null,
    public payroll?: keyof typeof OvertimeRate | null,
    public overtimeType?: keyof typeof OvertimeType | null,
    public compensationType?: keyof typeof CompensationType | null,
    public status?: keyof typeof OvertimeRequestStatus,
    public submittedAt?: Date | null,
    public requestDate?: Date | null,
    public requestApproveDate?: Date | null,
    public confirmApproveDate?: Date | null,
    public memo?: string | null,
    public createdBy?: string | null,
    public createdDate?: Date | null,
    public lastModifiedBy?: string | null,
    public lastModifiedDate?: Date | null,
    public requester?: IOrganizationMember | null,
    public approvedBy?: IOrganizationMember | null,
    public confirmedBy?: IOrganizationMember | null,
  ) {}
}
