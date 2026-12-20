import { type IOrganization } from '@/shared/model/organization.model';

export interface IPlantLocation {
  id?: number;
  code?: string | null;
  description?: string | null;
  createdBy?: string | null;
  createdDate?: Date | null;
  lastModifiedBy?: string | null;
  lastModifiedDate?: Date | null;
  organization?: IOrganization | null;
}

export class PlantLocation implements IPlantLocation {
  constructor(
    public id?: number,
    public code?: string | null,
    public description?: string | null,
    public createdBy?: string | null,
    public createdDate?: Date | null,
    public lastModifiedBy?: string | null,
    public lastModifiedDate?: Date | null,
    public organization?: IOrganization | null,
  ) {}
}
