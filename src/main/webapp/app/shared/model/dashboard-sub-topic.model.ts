import { type IDashboardTopic } from '@/shared/model/dashboard-topic.model';
import { type ChartType } from '@/shared/model/enumerations/chart-type.model';
import { type PeriodType } from '@/shared/model/enumerations/period-type.model';
import { type IOrganizationMember } from '@/shared/model/organization-member.model';
import { type IOtTagConfiguration } from '@/shared/model/ot-tag-configuration.model';

export interface IDashboardSubTopic {
  id?: number;
  department?: string | null;
  title?: string | null;
  subTopic?: string | null;
  description?: string | null;
  sequence?: number | null;
  periodCount?: number | null;
  uom?: string | null;
  format?: string | null;
  legend?: string | null;
  enabled?: boolean | null;
  serviceClass?: string | null;
  periodType?: keyof typeof PeriodType | null;
  chartType?: keyof typeof ChartType | null;
  createdBy?: string | null;
  createdDate?: Date | null;
  lastModifiedBy?: string | null;
  lastModifiedDate?: Date | null;
  dashboardTopic?: IDashboardTopic | null;
  owner?: IOrganizationMember | null;
  otTagName?: IOtTagConfiguration | null;
}

export class DashboardSubTopic implements IDashboardSubTopic {
  constructor(
    public id?: number,
    public department?: string | null,
    public title?: string | null,
    public subTopic?: string | null,
    public description?: string | null,
    public sequence?: number | null,
    public periodCount?: number | null,
    public uom?: string | null,
    public format?: string | null,
    public legend?: string | null,
    public enabled?: boolean | null,
    public serviceClass?: string | null,
    public periodType?: keyof typeof PeriodType | null,
    public chartType?: keyof typeof ChartType | null,
    public createdBy?: string | null,
    public createdDate?: Date | null,
    public lastModifiedBy?: string | null,
    public lastModifiedDate?: Date | null,
    public dashboardTopic?: IDashboardTopic | null,
    public owner?: IOrganizationMember | null,
    public otTagName?: IOtTagConfiguration | null,
  ) {
    this.enabled = this.enabled ?? false;
  }
}
