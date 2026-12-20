export interface IDashboardCarousel {
  id?: number;
  intervalSeconds?: number | null;
  itemOrder?: number | null;
  route?: string | null;
  cronExpression?: string | null;
  createdBy?: string;
  createdDate?: Date;
  lastModifiedBy?: string;
  lastModifiedDate?: Date;
}

export class DashboardCarousel implements IDashboardCarousel {
  constructor(
    public id?: number,
    public intervalSeconds?: number | null,
    public itemOrder?: number | null,
    public route?: string | null,
    public cronExpression?: string | null,
    public createdBy?: string,
    public createdDate?: Date,
    public lastModifiedBy?: string,
    public lastModifiedDate?: Date,
  ) {}
}
