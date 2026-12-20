import { type ConditionComparisonOperator } from '@/shared/model/enumerations/condition-comparison-operator.model';
import { type IMaintenanceStandard } from '@/shared/model/maintenance-standard.model';
import { type IOtTagConfiguration } from '@/shared/model/ot-tag-configuration.model';

export interface IMaintenanceConditionRule {
  id?: number;
  ruleCode?: string;
  name?: string;
  monitoredParameter?: string;
  comparisonOperator?: keyof typeof ConditionComparisonOperator;
  thresholdValue?: number;
  upperThresholdValue?: number | null;
  persistenceMinutes?: number | null;
  enabled?: boolean;
  memo?: string | null;
  createdBy?: string | null;
  createdDate?: Date | null;
  lastModifiedBy?: string | null;
  lastModifiedDate?: Date | null;
  standard?: IMaintenanceStandard;
  otTagConfiguration?: IOtTagConfiguration | null;
}

export class MaintenanceConditionRule implements IMaintenanceConditionRule {
  constructor(
    public id?: number,
    public ruleCode?: string,
    public name?: string,
    public monitoredParameter?: string,
    public comparisonOperator?: keyof typeof ConditionComparisonOperator,
    public thresholdValue?: number,
    public upperThresholdValue?: number | null,
    public persistenceMinutes?: number | null,
    public enabled?: boolean,
    public memo?: string | null,
    public createdBy?: string | null,
    public createdDate?: Date | null,
    public lastModifiedBy?: string | null,
    public lastModifiedDate?: Date | null,
    public standard?: IMaintenanceStandard,
    public otTagConfiguration?: IOtTagConfiguration | null,
  ) {
    this.enabled = this.enabled ?? false;
  }
}
