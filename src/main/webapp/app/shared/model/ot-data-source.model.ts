import { type IOtDevice } from '@/shared/model/ot-device.model';

export interface IOtDataSource {
  id?: number;
  name?: string | null;
  connectionString?: string | null;
  description?: string | null;
  otDevice?: IOtDevice | null;
}

export class OtDataSource implements IOtDataSource {
  constructor(
    public id?: number,
    public name?: string | null,
    public connectionString?: string | null,
    public description?: string | null,
    public otDevice?: IOtDevice | null,
  ) {}
}
