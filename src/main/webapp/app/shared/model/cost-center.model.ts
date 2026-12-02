import { type IOrganization } from '@/shared/model/organization.model';

export interface ICostCenter {
  id?: number;
  code?: string;
  description?: string | null;
  organization?: IOrganization | null;
}

export class CostCenter implements ICostCenter {
  constructor(
    public id?: number,
    public code?: string,
    public description?: string | null,
    public organization?: IOrganization | null,
  ) {}
}
