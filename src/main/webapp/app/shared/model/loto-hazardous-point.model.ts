import { type LotoStatus } from '@/shared/model/enumerations/loto-status.model';
import { type ILotoLabelInformation } from '@/shared/model/loto-label-information.model';
import { type ILotoPotentialHazardous } from '@/shared/model/loto-potential-hazardous.model';
import { type IOrganizationMember } from '@/shared/model/organization-member.model';

export interface ILotoHazardousPoint {
  id?: number;
  location?: string | null;
  method?: string | null;
  note?: string | null;
  pointTag?: string | null;
  verification?: string | null;
  energyDimension?: string | null;
  energyRelease?: string | null;
  status?: keyof typeof LotoStatus | null;
  version?: number | null;
  createdBy?: string | null;
  createdDate?: Date | null;
  lastModifiedBy?: string | null;
  lastModifiedDate?: Date | null;
  lotoPotentialHazardous?: ILotoPotentialHazardous | null;
  developedBy?: IOrganizationMember | null;
  reviewedBy?: IOrganizationMember | null;
  releasedBy?: IOrganizationMember | null;
  lotoLabelInformations?: ILotoLabelInformation[] | null;
}

export class LotoHazardousPoint implements ILotoHazardousPoint {
  constructor(
    public id?: number,
    public location?: string | null,
    public method?: string | null,
    public note?: string | null,
    public pointTag?: string | null,
    public verification?: string | null,
    public energyDimension?: string | null,
    public energyRelease?: string | null,
    public status?: keyof typeof LotoStatus | null,
    public version?: number | null,
    public createdBy?: string | null,
    public createdDate?: Date | null,
    public lastModifiedBy?: string | null,
    public lastModifiedDate?: Date | null,
    public lotoPotentialHazardous?: ILotoPotentialHazardous | null,
    public developedBy?: IOrganizationMember | null,
    public reviewedBy?: IOrganizationMember | null,
    public releasedBy?: IOrganizationMember | null,
    public lotoLabelInformations?: ILotoLabelInformation[] | null,
  ) {}
}
