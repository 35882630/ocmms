import { type IOrganizationMember } from '@/shared/model/organization-member.model';
import { type IProcessAlarmDefinition } from '@/shared/model/process-alarm-definition.model';

export interface IProcessAlarmChangeLog {
  id?: number;
  changedAttribute?: string | null;
  beforeValue?: string | null;
  newValue?: string | null;
  changeReason?: string | null;
  changeDate?: Date | null;
  memo?: string | null;
  createdBy?: string | null;
  createdDate?: Date | null;
  lastModifiedBy?: string | null;
  lastModifiedDate?: Date | null;
  releasedBy?: IOrganizationMember | null;
  reviewedBy?: IOrganizationMember | null;
  developedBy?: IOrganizationMember | null;
  processAlarmDefinition?: IProcessAlarmDefinition | null;
}

export class ProcessAlarmChangeLog implements IProcessAlarmChangeLog {
  constructor(
    public id?: number,
    public changedAttribute?: string | null,
    public beforeValue?: string | null,
    public newValue?: string | null,
    public changeReason?: string | null,
    public changeDate?: Date | null,
    public memo?: string | null,
    public createdBy?: string | null,
    public createdDate?: Date | null,
    public lastModifiedBy?: string | null,
    public lastModifiedDate?: Date | null,
    public releasedBy?: IOrganizationMember | null,
    public reviewedBy?: IOrganizationMember | null,
    public developedBy?: IOrganizationMember | null,
    public processAlarmDefinition?: IProcessAlarmDefinition | null,
  ) {}
}
