import { type RfidEventType } from '@/shared/model/enumerations/rfid-event-type.model';
import { type RfidGoodsType } from '@/shared/model/enumerations/rfid-goods-type.model';
import { type RfidTagStatus } from '@/shared/model/enumerations/rfid-tag-status.model';
import { type RfidTagType } from '@/shared/model/enumerations/rfid-tag-type.model';
import { type RfidTrackingStatus } from '@/shared/model/enumerations/rfid-tracking-status.model';
import { type IEquipment } from '@/shared/model/equipment.model';
import { type IFixedAsset } from '@/shared/model/fixed-asset.model';
import { type IFunctionalLocation } from '@/shared/model/functional-location.model';
import { type IMaterialInventory } from '@/shared/model/material-inventory.model';
import { type IWarehouse } from '@/shared/model/warehouse.model';

export interface IRfidTag {
  id?: number;
  tagUid?: string;
  tid?: string | null;
  tagType?: keyof typeof RfidTagType;
  goodsType?: keyof typeof RfidGoodsType;
  goodsCode?: string;
  goodsName?: string;
  tagStatus?: keyof typeof RfidTagStatus;
  trackingStatus?: keyof typeof RfidTrackingStatus;
  registeredAt?: Date;
  lastSeenAt?: Date | null;
  lastSignalStrength?: number | null;
  lastEventType?: keyof typeof RfidEventType | null;
  createdBy?: string | null;
  createdDate?: Date | null;
  lastModifiedBy?: string | null;
  lastModifiedDate?: Date | null;
  equipment?: IEquipment | null;
  materialInventory?: IMaterialInventory | null;
  fixedAsset?: IFixedAsset | null;
  lastKnownFunctionalLocation?: IFunctionalLocation | null;
  lastKnownWarehouse?: IWarehouse | null;
}

export class RfidTag implements IRfidTag {
  constructor(
    public id?: number,
    public tagUid?: string,
    public tid?: string | null,
    public tagType?: keyof typeof RfidTagType,
    public goodsType?: keyof typeof RfidGoodsType,
    public goodsCode?: string,
    public goodsName?: string,
    public tagStatus?: keyof typeof RfidTagStatus,
    public trackingStatus?: keyof typeof RfidTrackingStatus,
    public registeredAt?: Date,
    public lastSeenAt?: Date | null,
    public lastSignalStrength?: number | null,
    public lastEventType?: keyof typeof RfidEventType | null,
    public createdBy?: string | null,
    public createdDate?: Date | null,
    public lastModifiedBy?: string | null,
    public lastModifiedDate?: Date | null,
    public equipment?: IEquipment | null,
    public materialInventory?: IMaterialInventory | null,
    public fixedAsset?: IFixedAsset | null,
    public lastKnownFunctionalLocation?: IFunctionalLocation | null,
    public lastKnownWarehouse?: IWarehouse | null,
  ) {}
}
