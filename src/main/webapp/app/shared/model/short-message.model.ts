import { type MessageType } from '@/shared/model/enumerations/message-type.model';
import { type IOrganizationMember } from '@/shared/model/organization-member.model';

export interface IShortMessage {
  id?: number;
  message?: string | null;
  messageType?: keyof typeof MessageType | null;
  enabled?: boolean | null;
  startDay?: Date | null;
  endDate?: Date | null;
  memo?: string | null;
  createdBy?: string | null;
  createdDate?: Date | null;
  lastModifiedBy?: string | null;
  lastModifiedDate?: Date | null;
  submitter?: IOrganizationMember | null;
  approver?: IOrganizationMember | null;
}

export class ShortMessage implements IShortMessage {
  constructor(
    public id?: number,
    public message?: string | null,
    public messageType?: keyof typeof MessageType | null,
    public enabled?: boolean | null,
    public startDay?: Date | null,
    public endDate?: Date | null,
    public memo?: string | null,
    public createdBy?: string | null,
    public createdDate?: Date | null,
    public lastModifiedBy?: string | null,
    public lastModifiedDate?: Date | null,
    public submitter?: IOrganizationMember | null,
    public approver?: IOrganizationMember | null,
  ) {
    this.enabled = this.enabled ?? false;
  }
}
