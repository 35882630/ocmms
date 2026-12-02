export interface IObservationStatus {
  id?: number;
  code?: string | null;
  description?: string | null;
}

export class ObservationStatus implements IObservationStatus {
  constructor(
    public id?: number,
    public code?: string | null,
    public description?: string | null,
  ) {}
}
