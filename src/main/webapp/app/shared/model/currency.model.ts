export interface ICurrency {
  id?: number;
  code?: string;
  showabled?: boolean | null;
  description?: string | null;
}

export class Currency implements ICurrency {
  constructor(
    public id?: number,
    public code?: string,
    public showabled?: boolean | null,
    public description?: string | null,
  ) {
    this.showabled = this.showabled ?? false;
  }
}
