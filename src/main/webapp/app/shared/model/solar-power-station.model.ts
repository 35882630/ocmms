import { type SolarStationStatus } from '@/shared/model/enumerations/solar-station-status.model';
export interface ISolarPowerStation {
  id?: number;
  stationCode?: string;
  name?: string;
  location?: string | null;
  latitude?: number | null;
  longitude?: number | null;
  ratedAcCapacityKw?: number;
  installedDcCapacityKw?: number;
  commissionedAt?: Date | null;
  timezone?: string | null;
  status?: keyof typeof SolarStationStatus;
  createdBy?: string | null;
  createdDate?: Date | null;
  lastModifiedBy?: string | null;
  lastModifiedDate?: Date | null;
}

export class SolarPowerStation implements ISolarPowerStation {
  constructor(
    public id?: number,
    public stationCode?: string,
    public name?: string,
    public location?: string | null,
    public latitude?: number | null,
    public longitude?: number | null,
    public ratedAcCapacityKw?: number,
    public installedDcCapacityKw?: number,
    public commissionedAt?: Date | null,
    public timezone?: string | null,
    public status?: keyof typeof SolarStationStatus,
    public createdBy?: string | null,
    public createdDate?: Date | null,
    public lastModifiedBy?: string | null,
    public lastModifiedDate?: Date | null,
  ) {}
}
