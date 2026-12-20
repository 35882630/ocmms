import { type WorkHourPeriodType } from '@/shared/model/enumerations/work-hour-period-type.model';
import { type IOrganizationMember } from '@/shared/model/organization-member.model';
import { type IPlantSection } from '@/shared/model/plant-section.model';

export interface IWorkHourSummary {
  id?: number;
  periodType?: keyof typeof WorkHourPeriodType;
  periodStart?: Date;
  periodEnd?: Date;
  scheduledHours?: number | null;
  actualHours?: number | null;
  regularHours?: number | null;
  overtimeHours?: number | null;
  approvedOvertimeHours?: number | null;
  leaveHours?: number | null;
  absenceHours?: number | null;
  lateCount?: number | null;
  calculatedAt?: Date;
  createdBy?: string | null;
  createdDate?: Date | null;
  lastModifiedBy?: string | null;
  lastModifiedDate?: Date | null;
  member?: IOrganizationMember;
  plantSection?: IPlantSection | null;
}

export class WorkHourSummary implements IWorkHourSummary {
  constructor(
    public id?: number,
    public periodType?: keyof typeof WorkHourPeriodType,
    public periodStart?: Date,
    public periodEnd?: Date,
    public scheduledHours?: number | null,
    public actualHours?: number | null,
    public regularHours?: number | null,
    public overtimeHours?: number | null,
    public approvedOvertimeHours?: number | null,
    public leaveHours?: number | null,
    public absenceHours?: number | null,
    public lateCount?: number | null,
    public calculatedAt?: Date,
    public createdBy?: string | null,
    public createdDate?: Date | null,
    public lastModifiedBy?: string | null,
    public lastModifiedDate?: Date | null,
    public member?: IOrganizationMember,
    public plantSection?: IPlantSection | null,
  ) {}
}
