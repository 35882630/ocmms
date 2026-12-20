import { type IReportTemplate } from '@/shared/model/report-template.model';

export interface IReportDefine {
  id?: number;
  name?: string | null;
  parameters?: string | null;
  title?: string | null;
  entityName?: string | null;
  createdBy?: string | null;
  createdDate?: Date | null;
  lastModifiedBy?: string | null;
  lastModifiedDate?: Date | null;
  reportTemplates?: IReportTemplate[] | null;
}

export class ReportDefine implements IReportDefine {
  constructor(
    public id?: number,
    public name?: string | null,
    public parameters?: string | null,
    public title?: string | null,
    public entityName?: string | null,
    public createdBy?: string | null,
    public createdDate?: Date | null,
    public lastModifiedBy?: string | null,
    public lastModifiedDate?: Date | null,
    public reportTemplates?: IReportTemplate[] | null,
  ) {}
}
