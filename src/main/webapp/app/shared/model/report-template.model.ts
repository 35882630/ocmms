import { type IMailTemplate } from '@/shared/model/mail-template.model';
import { type IReportDefine } from '@/shared/model/report-define.model';

export interface IReportTemplate {
  id?: number;
  entityName?: string | null;
  description?: string | null;
  parameters?: string | null;
  sqlQuery?: string | null;
  reportTemplate?: string | null;
  title?: string | null;
  subReport?: string | null;
  subReportEntityName?: string | null;
  createdBy?: string | null;
  createdDate?: Date | null;
  lastModifiedBy?: string | null;
  lastModifiedDate?: Date | null;
  mailTemplates?: IMailTemplate[] | null;
  reportDefines?: IReportDefine[] | null;
}

export class ReportTemplate implements IReportTemplate {
  constructor(
    public id?: number,
    public entityName?: string | null,
    public description?: string | null,
    public parameters?: string | null,
    public sqlQuery?: string | null,
    public reportTemplate?: string | null,
    public title?: string | null,
    public subReport?: string | null,
    public subReportEntityName?: string | null,
    public createdBy?: string | null,
    public createdDate?: Date | null,
    public lastModifiedBy?: string | null,
    public lastModifiedDate?: Date | null,
    public mailTemplates?: IMailTemplate[] | null,
    public reportDefines?: IReportDefine[] | null,
  ) {}
}
