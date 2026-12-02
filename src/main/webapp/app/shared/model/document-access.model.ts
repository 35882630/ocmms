import { type IDocument } from '@/shared/model/document.model';
import { type AccessPermission } from '@/shared/model/enumerations/access-permission.model';
import { type IOrganizationMember } from '@/shared/model/organization-member.model';

export interface IDocumentAccess {
  id?: number;
  permission?: keyof typeof AccessPermission;
  grantedAt?: Date;
  document?: IDocument;
  member?: IOrganizationMember;
  grantedBy?: IOrganizationMember | null;
}

export class DocumentAccess implements IDocumentAccess {
  constructor(
    public id?: number,
    public permission?: keyof typeof AccessPermission,
    public grantedAt?: Date,
    public document?: IDocument,
    public member?: IOrganizationMember,
    public grantedBy?: IOrganizationMember | null,
  ) {}
}
