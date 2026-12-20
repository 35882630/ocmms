import { type PpeCategory } from '@/shared/model/enumerations/ppe-category.model';
export interface IPpeType {
  id?: number;
  ppeCode?: string;
  name?: string;
  category?: keyof typeof PpeCategory;
  description?: string | null;
  standard?: string | null;
  active?: boolean;
  createdBy?: string | null;
  createdDate?: Date | null;
  lastModifiedBy?: string | null;
  lastModifiedDate?: Date | null;
}

export class PpeType implements IPpeType {
  constructor(
    public id?: number,
    public ppeCode?: string,
    public name?: string,
    public category?: keyof typeof PpeCategory,
    public description?: string | null,
    public standard?: string | null,
    public active?: boolean,
    public createdBy?: string | null,
    public createdDate?: Date | null,
    public lastModifiedBy?: string | null,
    public lastModifiedDate?: Date | null,
  ) {
    this.active = this.active ?? false;
  }
}
