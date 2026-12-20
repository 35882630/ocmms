export interface ICurrency {
  id?: number;
  code?: string;
  showabled?: boolean | null;
  description?: string | null;
  createdBy?: string | null;
  createdDate?: Date | null;
  lastModifiedBy?: string | null;
  lastModifiedDate?: Date | null;
}

export class Currency implements ICurrency {
  constructor(
    public id?: number,
    public code?: string,
    public showabled?: boolean | null,
    public description?: string | null,
    public createdBy?: string | null,
    public createdDate?: Date | null,
    public lastModifiedBy?: string | null,
    public lastModifiedDate?: Date | null,
  ) {
    this.showabled = this.showabled ?? false;
  }
}
