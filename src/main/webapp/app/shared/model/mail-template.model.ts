import { type IReportTemplate } from '@/shared/model/report-template.model';

export interface IMailTemplate {
  id?: number;
  content?: string | null;
  title?: string | null;
  template?: string | null;
  name?: string | null;
  recepientAddress?: string | null;
  copyAddress?: string | null;
  createdBy?: string | null;
  createdDate?: Date | null;
  lastModifiedBy?: string | null;
  lastModifiedDate?: Date | null;
  reportTemplates?: IReportTemplate[] | null;
}

export class MailTemplate implements IMailTemplate {
  constructor(
    public id?: number,
    public content?: string | null,
    public title?: string | null,
    public template?: string | null,
    public name?: string | null,
    public recepientAddress?: string | null,
    public copyAddress?: string | null,
    public createdBy?: string | null,
    public createdDate?: Date | null,
    public lastModifiedBy?: string | null,
    public lastModifiedDate?: Date | null,
    public reportTemplates?: IReportTemplate[] | null,
  ) {}
}
