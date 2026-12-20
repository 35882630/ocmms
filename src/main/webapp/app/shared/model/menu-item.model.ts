export interface IMenuItem {
  id?: number;
  path?: string | null;
  labelKey?: string | null;
  authorities?: string | null;
  displayOrder?: number | null;
  newWindow?: boolean | null;
  active?: boolean | null;
  code?: string | null;
  createdBy?: string;
  createdDate?: Date;
  lastModifiedBy?: string;
  lastModifiedDate?: Date;
  menuItem?: IMenuItem | null;
}

export class MenuItem implements IMenuItem {
  constructor(
    public id?: number,
    public path?: string | null,
    public labelKey?: string | null,
    public authorities?: string | null,
    public displayOrder?: number | null,
    public newWindow?: boolean | null,
    public active?: boolean | null,
    public code?: string | null,
    public createdBy?: string,
    public createdDate?: Date,
    public lastModifiedBy?: string,
    public lastModifiedDate?: Date,
    public menuItem?: IMenuItem | null,
  ) {
    this.newWindow = this.newWindow ?? false;
    this.active = this.active ?? false;
  }
}
