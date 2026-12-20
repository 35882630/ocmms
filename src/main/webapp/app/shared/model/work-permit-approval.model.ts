import { type PermitApprovalStage } from '@/shared/model/enumerations/permit-approval-stage.model';
import { type PermitApprovalStatus } from '@/shared/model/enumerations/permit-approval-status.model';
import { type IOrganizationMember } from '@/shared/model/organization-member.model';
import { type IWorkPermit } from '@/shared/model/work-permit.model';
export interface IWorkPermitApproval {
  id?: number;
  stepNumber?: number;
  stage?: keyof typeof PermitApprovalStage;
  status?: keyof typeof PermitApprovalStatus;
  comment?: string | null;
  assignedAt?: Date;
  decidedAt?: Date | null;
  createdBy?: string | null;
  createdDate?: Date | null;
  lastModifiedBy?: string | null;
  lastModifiedDate?: Date | null;
  workPermit?: IWorkPermit;
  reviewer?: IOrganizationMember;
  actionBy?: IOrganizationMember | null;
}

export class WorkPermitApproval implements IWorkPermitApproval {
  constructor(
    public id?: number,
    public stepNumber?: number,
    public stage?: keyof typeof PermitApprovalStage,
    public status?: keyof typeof PermitApprovalStatus,
    public comment?: string | null,
    public assignedAt?: Date,
    public decidedAt?: Date | null,
    public createdBy?: string | null,
    public createdDate?: Date | null,
    public lastModifiedBy?: string | null,
    public lastModifiedDate?: Date | null,
    public workPermit?: IWorkPermit,
    public reviewer?: IOrganizationMember,
    public actionBy?: IOrganizationMember | null,
  ) {}
}
