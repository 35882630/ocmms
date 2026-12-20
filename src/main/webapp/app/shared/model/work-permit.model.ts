import { type IDocument } from '@/shared/model/document.model';
import { type WorkPermitStatus } from '@/shared/model/enumerations/work-permit-status.model';
import { type WorkPermitType } from '@/shared/model/enumerations/work-permit-type.model';
import { type IEquipment } from '@/shared/model/equipment.model';
import { type IFunctionalLocation } from '@/shared/model/functional-location.model';
import { type IOrganizationMember } from '@/shared/model/organization-member.model';
export interface IWorkPermit {
  id?: number;
  permitNumber?: string;
  title?: string;
  workDescription?: string;
  worksite?: string;
  permitType?: keyof typeof WorkPermitType;
  status?: keyof typeof WorkPermitStatus;
  plannedStart?: Date;
  plannedEnd?: Date;
  submittedAt?: Date | null;
  approvedAt?: Date | null;
  closedAt?: Date | null;
  emergency?: boolean;
  createdBy?: string | null;
  createdDate?: Date | null;
  lastModifiedBy?: string | null;
  lastModifiedDate?: Date | null;
  requester?: IOrganizationMember;
  functionalLocation?: IFunctionalLocation | null;
  equipment?: IEquipment | null;
  supportingDocumentses?: IDocument[] | null;
}

export class WorkPermit implements IWorkPermit {
  constructor(
    public id?: number,
    public permitNumber?: string,
    public title?: string,
    public workDescription?: string,
    public worksite?: string,
    public permitType?: keyof typeof WorkPermitType,
    public status?: keyof typeof WorkPermitStatus,
    public plannedStart?: Date,
    public plannedEnd?: Date,
    public submittedAt?: Date | null,
    public approvedAt?: Date | null,
    public closedAt?: Date | null,
    public emergency?: boolean,
    public createdBy?: string | null,
    public createdDate?: Date | null,
    public lastModifiedBy?: string | null,
    public lastModifiedDate?: Date | null,
    public requester?: IOrganizationMember,
    public functionalLocation?: IFunctionalLocation | null,
    public equipment?: IEquipment | null,
    public supportingDocumentses?: IDocument[] | null,
  ) {
    this.emergency = this.emergency ?? false;
  }
}
