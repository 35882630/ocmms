import { type IDocument } from '@/shared/model/document.model';
import { type DocumentVersionChangeType } from '@/shared/model/enumerations/document-version-change-type.model';
import { type IOrganizationMember } from '@/shared/model/organization-member.model';

export interface IDocumentVersion {
  id?: number;
  versionNumber?: number;
  versionLabel?: string | null;
  changeType?: keyof typeof DocumentVersionChangeType;
  previousVersionNumber?: number | null;
  originalFileName?: string;
  storageKey?: string;
  contentType?: string;
  sizeBytes?: number;
  sha256?: string;
  changeSummary?: string | null;
  createdAt?: Date;
  document?: IDocument;
  uploadedBy?: IOrganizationMember;
}

export class DocumentVersion implements IDocumentVersion {
  constructor(
    public id?: number,
    public versionNumber?: number,
    public versionLabel?: string | null,
    public changeType?: keyof typeof DocumentVersionChangeType,
    public previousVersionNumber?: number | null,
    public originalFileName?: string,
    public storageKey?: string,
    public contentType?: string,
    public sizeBytes?: number,
    public sha256?: string,
    public changeSummary?: string | null,
    public createdAt?: Date,
    public document?: IDocument,
    public uploadedBy?: IOrganizationMember,
  ) {}
}
