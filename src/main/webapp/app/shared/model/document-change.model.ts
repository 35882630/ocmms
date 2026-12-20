import { type IDocumentVersion } from '@/shared/model/document-version.model';
import { type IDocument } from '@/shared/model/document.model';
import { type DocumentChangeType } from '@/shared/model/enumerations/document-change-type.model';
import { type IOrganizationMember } from '@/shared/model/organization-member.model';
export interface IDocumentChange {
  id?: number;
  changeType?: keyof typeof DocumentChangeType;
  changedAt?: Date;
  summary?: string;
  changedFields?: string | null;
  previousTitle?: string | null;
  currentTitle?: string | null;
  previousParentCode?: string | null;
  currentParentCode?: string | null;
  previousVersionNumber?: number | null;
  currentVersionNumber?: number | null;
  previousContentHash?: string | null;
  currentContentHash?: string | null;
  beforeMetadata?: string | null;
  afterMetadata?: string | null;
  createdBy?: string | null;
  createdDate?: Date | null;
  lastModifiedBy?: string | null;
  lastModifiedDate?: Date | null;
  document?: IDocument;
  documentVersion?: IDocumentVersion | null;
  changedBy?: IOrganizationMember;
}

export class DocumentChange implements IDocumentChange {
  constructor(
    public id?: number,
    public changeType?: keyof typeof DocumentChangeType,
    public changedAt?: Date,
    public summary?: string,
    public changedFields?: string | null,
    public previousTitle?: string | null,
    public currentTitle?: string | null,
    public previousParentCode?: string | null,
    public currentParentCode?: string | null,
    public previousVersionNumber?: number | null,
    public currentVersionNumber?: number | null,
    public previousContentHash?: string | null,
    public currentContentHash?: string | null,
    public beforeMetadata?: string | null,
    public afterMetadata?: string | null,
    public createdBy?: string | null,
    public createdDate?: Date | null,
    public lastModifiedBy?: string | null,
    public lastModifiedDate?: Date | null,
    public document?: IDocument,
    public documentVersion?: IDocumentVersion | null,
    public changedBy?: IOrganizationMember,
  ) {}
}
