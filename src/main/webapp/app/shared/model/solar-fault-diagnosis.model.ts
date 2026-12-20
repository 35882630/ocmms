import { type SolarAlarmSeverity } from '@/shared/model/enumerations/solar-alarm-severity.model';
import { type SolarDiagnosisStatus } from '@/shared/model/enumerations/solar-diagnosis-status.model';
import { type SolarDiagnosisType } from '@/shared/model/enumerations/solar-diagnosis-type.model';
import { type ISolarDcArray } from '@/shared/model/solar-dc-array.model';
import { type ISolarInverter } from '@/shared/model/solar-inverter.model';
export interface ISolarFaultDiagnosis {
  id?: number;
  diagnosisType?: keyof typeof SolarDiagnosisType;
  severity?: keyof typeof SolarAlarmSeverity;
  status?: keyof typeof SolarDiagnosisStatus;
  detectedAt?: Date;
  lastDetectedAt?: Date | null;
  resolvedAt?: Date | null;
  expectedPowerKw?: number | null;
  measuredPowerKw?: number | null;
  deviationPct?: number | null;
  baselinePerformanceRatioPct?: number | null;
  observedPerformanceRatioPct?: number | null;
  confidencePct?: number | null;
  summary?: string;
  recommendation?: string | null;
  evidence?: string | null;
  createdBy?: string | null;
  createdDate?: Date | null;
  lastModifiedBy?: string | null;
  lastModifiedDate?: Date | null;
  inverter?: ISolarInverter;
  dcArray?: ISolarDcArray | null;
}

export class SolarFaultDiagnosis implements ISolarFaultDiagnosis {
  constructor(
    public id?: number,
    public diagnosisType?: keyof typeof SolarDiagnosisType,
    public severity?: keyof typeof SolarAlarmSeverity,
    public status?: keyof typeof SolarDiagnosisStatus,
    public detectedAt?: Date,
    public lastDetectedAt?: Date | null,
    public resolvedAt?: Date | null,
    public expectedPowerKw?: number | null,
    public measuredPowerKw?: number | null,
    public deviationPct?: number | null,
    public baselinePerformanceRatioPct?: number | null,
    public observedPerformanceRatioPct?: number | null,
    public confidencePct?: number | null,
    public summary?: string,
    public recommendation?: string | null,
    public evidence?: string | null,
    public createdBy?: string | null,
    public createdDate?: Date | null,
    public lastModifiedBy?: string | null,
    public lastModifiedDate?: Date | null,
    public inverter?: ISolarInverter,
    public dcArray?: ISolarDcArray | null,
  ) {}
}
