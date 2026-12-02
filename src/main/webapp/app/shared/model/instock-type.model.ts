export interface IInstockType {
  id?: number;
  code?: string | null;
  description?: string | null;
}

export class InstockType implements IInstockType {
  constructor(
    public id?: number,
    public code?: string | null,
    public description?: string | null,
  ) {}
}
