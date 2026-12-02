import { type IOrganization } from '@/shared/model/organization.model';

export interface IPlantLocation {
  id?: number;
  code?: string | null;
  description?: string | null;
  organization?: IOrganization | null;
}

export class PlantLocation implements IPlantLocation {
  constructor(
    public id?: number,
    public code?: string | null,
    public description?: string | null,
    public organization?: IOrganization | null,
  ) {}
}
