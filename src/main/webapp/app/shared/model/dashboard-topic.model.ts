import { type Topic } from '@/shared/model/enumerations/topic.model';
export interface IDashboardTopic {
  id?: number;
  title?: string | null;
  department?: string | null;
  description?: string | null;
  topic?: keyof typeof Topic | null;
  enabled?: boolean | null;
  cronExpression?: string | null;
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
  ) {
    this.enabled = this.enabled ?? false;
  }
}
