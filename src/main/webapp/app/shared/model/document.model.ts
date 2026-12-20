import { type DocumentNodeType } from '@/shared/model/enumerations/document-node-type.model';
import { type DocumentStatus } from '@/shared/model/enumerations/document-status.model';
import { type IOrganizationMember } from '@/shared/model/organization-member.model';
import { type IWorkPermit } from '@/shared/model/work-permit.model';

export interface IDocument {
  id?: number;
  documentCode?: string;
  title?: string;
  description?: string | null;
  category?: string | null;
  status?: keyof typeof DocumentStatus;
  nodeType?: keyof typeof DocumentNodeType;
  sortOrder?: number;
  currentVersion?: number;
  createdBy?: string | null;
  createdDate?: Date | null;
  lastModifiedBy?: string | null;
  lastModifiedDate?: Date | null;
  parent?: IDocument | null;
  owner?: IOrganizationMember;
  workPermits?: IWorkPermit[] | null;
}

export class Document implements IDocument {
  constructor(
    public id?: number,
    public documentCode?: string,
    public title?: string,
    public description?: string | null,
    public category?: string | null,
    public status?: keyof typeof DocumentStatus,
    public nodeType?: keyof typeof DocumentNodeType,
    public sortOrder?: number,
    public currentVersion?: number,
    public createdBy?: string | null,
    public createdDate?: Date | null,
    public lastModifiedBy?: string | null,
    public lastModifiedDate?: Date | null,
    public parent?: IDocument | null,
    public owner?: IOrganizationMember,
    public workPermits?: IWorkPermit[] | null,
  ) {}
}
