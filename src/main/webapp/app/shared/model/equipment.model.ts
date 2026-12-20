import { type IEhssCriticalType } from '@/shared/model/ehss-critical-type.model';
import { type IEquipmentCategory } from '@/shared/model/equipment-category.model';
import { type IEquipmentStatus } from '@/shared/model/equipment-status.model';
import { type IEquipmentType } from '@/shared/model/equipment-type.model';
import { type IFixedAsset } from '@/shared/model/fixed-asset.model';
import { type IMaterialInventory } from '@/shared/model/material-inventory.model';
import { type IOrganizationMember } from '@/shared/model/organization-member.model';
import { type IOrganization } from '@/shared/model/organization.model';
import { type IPlantLocation } from '@/shared/model/plant-location.model';
import { type IPlantSection } from '@/shared/model/plant-section.model';
import { type IProcurementInformation } from '@/shared/model/procurement-information.model';
import { type IRegulatoryType } from '@/shared/model/regulatory-type.model';
import { type IUnitOfMeasure } from '@/shared/model/unit-of-measure.model';
import { type IWorkTask } from '@/shared/model/work-task.model';

export interface IEquipment {
  id?: number;
  tag?: string | null;
  description?: string | null;
  modelNumber?: string | null;
  serialNumber?: string | null;
  memo?: string | null;
  manufactureDate?: Date | null;
  dimension?: string | null;
  grossWeight?: string | null;
  onServiceDate?: Date | null;
  ehssCritical?: boolean | null;
  regulatory?: boolean | null;
  warrantyStartDate?: Date | null;
  warrantyEndDate?: Date | null;
  disposedDate?: Date | null;
  createdBy?: string | null;
  createdDate?: Date | null;
  lastModifiedBy?: string | null;
  lastModifiedDate?: Date | null;
  manufacturer?: IOrganization | null;
  plantSection?: IPlantSection | null;
  equipmentCategory?: IEquipmentCategory | null;
  equipmentType?: IEquipmentType | null;
  plantLocation?: IPlantLocation | null;
  weightUom?: IUnitOfMeasure | null;
  procurementInformation?: IProcurementInformation | null;
  ehssCriticalType?: IEhssCriticalType | null;
  regulatoryType?: IRegulatoryType | null;
  equipmentStatus?: IEquipmentStatus | null;
  owner?: IOrganizationMember | null;
  fixedAsset?: IFixedAsset | null;
  materialInventory?: IMaterialInventory | null;
  workTasks?: IWorkTask[] | null;
}

export class Equipment implements IEquipment {
  constructor(
    public id?: number,
    public tag?: string | null,
    public description?: string | null,
    public modelNumber?: string | null,
    public serialNumber?: string | null,
    public memo?: string | null,
    public manufactureDate?: Date | null,
    public dimension?: string | null,
    public grossWeight?: string | null,
    public onServiceDate?: Date | null,
    public ehssCritical?: boolean | null,
    public regulatory?: boolean | null,
    public warrantyStartDate?: Date | null,
    public warrantyEndDate?: Date | null,
    public disposedDate?: Date | null,
    public createdBy?: string | null,
    public createdDate?: Date | null,
    public lastModifiedBy?: string | null,
    public lastModifiedDate?: Date | null,
    public manufacturer?: IOrganization | null,
    public plantSection?: IPlantSection | null,
    public equipmentCategory?: IEquipmentCategory | null,
    public equipmentType?: IEquipmentType | null,
    public plantLocation?: IPlantLocation | null,
    public weightUom?: IUnitOfMeasure | null,
    public procurementInformation?: IProcurementInformation | null,
    public ehssCriticalType?: IEhssCriticalType | null,
    public regulatoryType?: IRegulatoryType | null,
    public equipmentStatus?: IEquipmentStatus | null,
    public owner?: IOrganizationMember | null,
    public fixedAsset?: IFixedAsset | null,
    public materialInventory?: IMaterialInventory | null,
    public workTasks?: IWorkTask[] | null,
  ) {
    this.ehssCritical = this.ehssCritical ?? false;
    this.regulatory = this.regulatory ?? false;
  }
}
