import { type IOrganization } from '@/shared/model/organization.model';

export interface IPlantSection {
  id?: number;
  description?: string | null;
  code?: string | null;
  sectionPhoneNumber?: string | null;
  memo?: string | null;
  organization?: IOrganization | null;
}

export class PlantSection implements IPlantSection {
  constructor(
    public id?: number,
    public description?: string | null,
    public code?: string | null,
    public sectionPhoneNumber?: string | null,
    public memo?: string | null,
    public organization?: IOrganization | null,
  ) {}
}
