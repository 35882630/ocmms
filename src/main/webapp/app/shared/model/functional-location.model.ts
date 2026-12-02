import { type IAbcIndicator } from '@/shared/model/abc-indicator.model';
import { type IOrganizationMember } from '@/shared/model/organization-member.model';
import { type IOrganization } from '@/shared/model/organization.model';
import { type IPlantLocation } from '@/shared/model/plant-location.model';
import { type IPlantSection } from '@/shared/model/plant-section.model';

export interface IFunctionalLocation {
  id?: number;
  root?: boolean | null;
  tag?: string | null;
  description?: string | null;
  memo?: string | null;
  abcIndicator?: IAbcIndicator | null;
  organization?: IOrganization | null;
  plantSection?: IPlantSection | null;
  plantLocation?: IPlantLocation | null;
  owner?: IOrganizationMember | null;
  parentLocation?: IFunctionalLocation | null;
}

export class FunctionalLocation implements IFunctionalLocation {
  constructor(
    public id?: number,
    public root?: boolean | null,
    public tag?: string | null,
    public description?: string | null,
    public memo?: string | null,
    public abcIndicator?: IAbcIndicator | null,
    public organization?: IOrganization | null,
    public plantSection?: IPlantSection | null,
    public plantLocation?: IPlantLocation | null,
    public owner?: IOrganizationMember | null,
    public parentLocation?: IFunctionalLocation | null,
  ) {
    this.root = this.root ?? false;
  }
}
