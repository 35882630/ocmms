import { type IOrganizationMember } from '@/shared/model/organization-member.model';
import { type IOrganization } from '@/shared/model/organization.model';

export interface IRewardRecognition {
  id?: number;
  description?: string | null;
  department?: string | null;
  avatar?: string | null;
  enabled?: boolean | null;
  memo?: string | null;
  createdBy?: string | null;
  createdDate?: Date | null;
  lastModifiedBy?: string | null;
  lastModifiedDate?: Date | null;
  member?: IOrganizationMember | null;
  release?: IOrganization | null;
}

export class RewardRecognition implements IRewardRecognition {
  constructor(
    public id?: number,
    public description?: string | null,
    public department?: string | null,
    public avatar?: string | null,
    public enabled?: boolean | null,
    public memo?: string | null,
    public createdBy?: string | null,
    public createdDate?: Date | null,
    public lastModifiedBy?: string | null,
    public lastModifiedDate?: Date | null,
    public member?: IOrganizationMember | null,
    public release?: IOrganization | null,
  ) {
    this.enabled = this.enabled ?? false;
  }
}
