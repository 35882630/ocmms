import { type Topic } from '@/shared/model/enumerations/topic.model';
export interface IDashboardTopic {
  id?: number;
  title?: string | null;
  department?: string | null;
  description?: string | null;
  topic?: keyof typeof Topic | null;
  enabled?: boolean | null;
  cronExpression?: string | null;
  createdBy?: string | null;
  createdDate?: Date | null;
  lastModifiedBy?: string | null;
  lastModifiedDate?: Date | null;
}

export class DashboardTopic implements IDashboardTopic {
  constructor(
    public id?: number,
    public title?: string | null,
    public department?: string | null,
    public description?: string | null,
    public topic?: keyof typeof Topic | null,
    public enabled?: boolean | null,
    public cronExpression?: string | null,
    public createdBy?: string | null,
    public createdDate?: Date | null,
    public lastModifiedBy?: string | null,
    public lastModifiedDate?: Date | null,
  ) {
    this.enabled = this.enabled ?? false;
  }
}
