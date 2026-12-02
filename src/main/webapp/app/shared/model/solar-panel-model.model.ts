export interface ISolarPanelModel {
  id?: number;
  modelCode?: string;
  manufacturer?: string | null;
  model?: string;
  ratedPowerW?: number;
  moduleEfficiencyPct?: number | null;
  openCircuitVoltageV?: number | null;
  shortCircuitCurrentA?: number | null;
  maxPowerVoltageV?: number | null;
  maxPowerCurrentA?: number | null;
  powerTemperatureCoefficientPctPerC?: number | null;
  warrantyYears?: number | null;
}

export class SolarPanelModel implements ISolarPanelModel {
  constructor(
    public id?: number,
    public modelCode?: string,
    public manufacturer?: string | null,
    public model?: string,
    public ratedPowerW?: number,
    public moduleEfficiencyPct?: number | null,
    public openCircuitVoltageV?: number | null,
    public shortCircuitCurrentA?: number | null,
    public maxPowerVoltageV?: number | null,
    public maxPowerCurrentA?: number | null,
    public powerTemperatureCoefficientPctPerC?: number | null,
    public warrantyYears?: number | null,
  ) {}
}
