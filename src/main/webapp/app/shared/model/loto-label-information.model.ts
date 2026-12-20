import { type LotoStatus } from '@/shared/model/enumerations/loto-status.model';
import { type ILotoGeneralInformation } from '@/shared/model/loto-general-information.model';
import { type ILotoHazardousPoint } from '@/shared/model/loto-hazardous-point.model';
import { type IOrganizationMember } from '@/shared/model/organization-member.model';
export interface ILotoLabelInformation {
  id?: number;
  barContent?: string | null;
  lotoTag?: string | null;
  nextReviewDate?: Date | null;
  note?: string | null;
  deviceDescription?: string | null;
  location?: string | null;
  memo?: string | null;
  status?: keyof typeof LotoStatus | null;
  developedDate?: Date | null;
  reviewedDate?: Date | null;
  processComment?: string | null;
  releasedDate?: Date | null;
  version?: number | null;
  createdBy?: string | null;
  createdDate?: Date | null;
  lastModifiedBy?: string | null;
  lastModifiedDate?: Date | null;
  developedBy?: IOrganizationMember | null;
  reviewedBy?: IOrganizationMember | null;
  releasedBy?: IOrganizationMember | null;
  lotoGeneralInformation?: ILotoGeneralInformation | null;
  lotoHazardousPoints?: ILotoHazardousPoint[] | null;
}

export class LotoLabelInformation implements ILotoLabelInformation {
  constructor(
    public id?: number,
    public barContent?: string | null,
    public lotoTag?: string | null,
    public nextReviewDate?: Date | null,
    public note?: string | null,
    public deviceDescription?: string | null,
    public location?: string | null,
    public memo?: string | null,
    public status?: keyof typeof LotoStatus | null,
    public developedDate?: Date | null,
    public reviewedDate?: Date | null,
    public processComment?: string | null,
    public releasedDate?: Date | null,
    public version?: number | null,
    public createdBy?: string | null,
    public createdDate?: Date | null,
    public lastModifiedBy?: string | null,
    public lastModifiedDate?: Date | null,
    public developedBy?: IOrganizationMember | null,
    public reviewedBy?: IOrganizationMember | null,
    public releasedBy?: IOrganizationMember | null,
    public lotoGeneralInformation?: ILotoGeneralInformation | null,
    public lotoHazardousPoints?: ILotoHazardousPoint[] | null,
  ) {}
}
