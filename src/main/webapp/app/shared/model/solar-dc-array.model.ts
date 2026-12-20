import { type ISolarInverter } from '@/shared/model/solar-inverter.model';
import { type ISolarPanelModel } from '@/shared/model/solar-panel-model.model';

export interface ISolarDcArray {
  id?: number;
  arrayCode?: string;
  stringCount?: number;
  modulesPerString?: number;
  ratedDcCapacityKw?: number;
  azimuthDegrees?: number | null;
  tiltDegrees?: number | null;
  validFrom?: Date;
  validTo?: Date | null;
  active?: boolean;
  createdBy?: string | null;
  createdDate?: Date | null;
  lastModifiedBy?: string | null;
  lastModifiedDate?: Date | null;
  inverter?: ISolarInverter;
  panelModel?: ISolarPanelModel;
}

export class SolarDcArray implements ISolarDcArray {
  constructor(
    public id?: number,
    public arrayCode?: string,
    public stringCount?: number,
    public modulesPerString?: number,
    public ratedDcCapacityKw?: number,
    public azimuthDegrees?: number | null,
    public tiltDegrees?: number | null,
    public validFrom?: Date,
    public validTo?: Date | null,
    public active?: boolean,
    public createdBy?: string | null,
    public createdDate?: Date | null,
    public lastModifiedBy?: string | null,
    public lastModifiedDate?: Date | null,
    public inverter?: ISolarInverter,
    public panelModel?: ISolarPanelModel,
  ) {
    this.active = this.active ?? false;
  }
}
