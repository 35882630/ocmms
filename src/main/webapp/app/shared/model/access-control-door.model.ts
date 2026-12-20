import { type DoorFunctionType } from '@/shared/model/enumerations/door-function-type.model';
export interface IAccessControlDoor {
  id?: number;
  doorIndexCode?: string | null;
  doorName?: string | null;
  memo?: string | null;
  description?: string | null;
  functionType?: keyof typeof DoorFunctionType | null;
  inAndOutType?: string | null;
  createdBy?: string | null;
  createdDate?: Date | null;
  lastModifiedBy?: string | null;
  lastModifiedDate?: Date | null;
}

export class AccessControlDoor implements IAccessControlDoor {
  constructor(
    public id?: number,
    public doorIndexCode?: string | null,
    public doorName?: string | null,
    public memo?: string | null,
    public description?: string | null,
    public functionType?: keyof typeof DoorFunctionType | null,
    public inAndOutType?: string | null,
    public createdBy?: string | null,
    public createdDate?: Date | null,
    public lastModifiedBy?: string | null,
    public lastModifiedDate?: Date | null,
  ) {}
}
