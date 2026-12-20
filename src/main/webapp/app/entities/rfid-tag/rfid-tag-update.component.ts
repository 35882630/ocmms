import { type Ref, computed, defineComponent, inject, ref } from 'vue';
import { useI18n } from 'vue-i18n';
import { useRoute, useRouter } from 'vue-router';

import { useVuelidate } from '@vuelidate/core';

import EquipmentService from '@/entities/equipment/equipment.service';
import FixedAssetService from '@/entities/fixed-asset/fixed-asset.service';
import FunctionalLocationService from '@/entities/functional-location/functional-location.service';
import MaterialInventoryService from '@/entities/material-inventory/material-inventory.service';
import WarehouseService from '@/entities/warehouse/warehouse.service';
import { useAlertService } from '@/shared/alert/alert.service';
import { useDateFormat, useValidation } from '@/shared/composables';
import { RfidEventType } from '@/shared/model/enumerations/rfid-event-type.model';
import { RfidGoodsType } from '@/shared/model/enumerations/rfid-goods-type.model';
import { RfidTagStatus } from '@/shared/model/enumerations/rfid-tag-status.model';
import { RfidTagType } from '@/shared/model/enumerations/rfid-tag-type.model';
import { RfidTrackingStatus } from '@/shared/model/enumerations/rfid-tracking-status.model';
import { type IEquipment } from '@/shared/model/equipment.model';
import { type IFixedAsset } from '@/shared/model/fixed-asset.model';
import { type IMaterialInventory } from '@/shared/model/material-inventory.model';
import { type IFunctionalLocation } from '@/shared/model/functional-location.model';
import { type IRfidTag, RfidTag } from '@/shared/model/rfid-tag.model';
import { type IWarehouse } from '@/shared/model/warehouse.model';

import RfidTagService from './rfid-tag.service';

export default defineComponent({
  name: 'RfidTagUpdate',
  setup() {
    const rfidTagService = inject('rfidTagService', () => new RfidTagService());
    const alertService = inject('alertService', () => useAlertService(), true);

    const rfidTag: Ref<IRfidTag> = ref(new RfidTag());

    const equipmentService = inject('equipmentService', () => new EquipmentService());

    const equipments: Ref<IEquipment[]> = ref([]);

    const materialInventoryService = inject('materialInventoryService', () => new MaterialInventoryService());

    const materialInventories: Ref<IMaterialInventory[]> = ref([]);

    const fixedAssetService = inject('fixedAssetService', () => new FixedAssetService());

    const fixedAssets: Ref<IFixedAsset[]> = ref([]);

    const functionalLocationService = inject('functionalLocationService', () => new FunctionalLocationService());

    const functionalLocations: Ref<IFunctionalLocation[]> = ref([]);

    const warehouseService = inject('warehouseService', () => new WarehouseService());

    const warehouses: Ref<IWarehouse[]> = ref([]);
    const rfidTagTypeValues: Ref<string[]> = ref(Object.keys(RfidTagType));
    const rfidGoodsTypeValues: Ref<string[]> = ref(Object.keys(RfidGoodsType));
    const rfidTagStatusValues: Ref<string[]> = ref(Object.keys(RfidTagStatus));
    const rfidTrackingStatusValues: Ref<string[]> = ref(Object.keys(RfidTrackingStatus));
    const rfidEventTypeValues: Ref<string[]> = ref(Object.keys(RfidEventType));
    const isSaving = ref(false);
    const currentLanguage = inject('currentLanguage', () => computed(() => navigator.language ?? 'en'), true);

    const route = useRoute();
    const router = useRouter();

    const previousState = () => router.go(-1);

    const retrieveRfidTag = async rfidTagId => {
      try {
        const res = await rfidTagService().find(rfidTagId);
        res.registeredAt = new Date(res.registeredAt);
        res.lastSeenAt = new Date(res.lastSeenAt);
        res.createdDate = new Date(res.createdDate);
        res.lastModifiedDate = new Date(res.lastModifiedDate);
        rfidTag.value = res;
      } catch (error) {
        alertService.showHttpError(error.response);
      }
    };

    if (route.params?.rfidTagId) {
      retrieveRfidTag(route.params.rfidTagId);
    }

    const initRelationships = () => {
      equipmentService()
        .retrieve()
        .then(res => {
          equipments.value = res.data;
        });
      materialInventoryService()
        .retrieve()
        .then(res => {
          materialInventories.value = res.data;
        });
      fixedAssetService()
        .retrieve()
        .then(res => {
          fixedAssets.value = res.data;
        });
      functionalLocationService()
        .retrieve()
        .then(res => {
          functionalLocations.value = res.data;
        });
      warehouseService()
        .retrieve()
        .then(res => {
          warehouses.value = res.data;
        });
    };

    initRelationships();

    const { t: t$ } = useI18n();
    const validations = useValidation();
    const validationRules = {
      tagUid: {
        required: validations.required(t$('entity.validation.required').toString()),
      },
      tid: {},
      tagType: {
        required: validations.required(t$('entity.validation.required').toString()),
      },
      goodsType: {
        required: validations.required(t$('entity.validation.required').toString()),
      },
      goodsCode: {
        required: validations.required(t$('entity.validation.required').toString()),
      },
      goodsName: {
        required: validations.required(t$('entity.validation.required').toString()),
      },
      tagStatus: {
        required: validations.required(t$('entity.validation.required').toString()),
      },
      trackingStatus: {
        required: validations.required(t$('entity.validation.required').toString()),
      },
      registeredAt: {
        required: validations.required(t$('entity.validation.required').toString()),
      },
      lastSeenAt: {},
      lastSignalStrength: {},
      lastEventType: {},
      createdBy: {},
      createdDate: {},
      lastModifiedBy: {},
      lastModifiedDate: {},
      equipment: {},
      materialInventory: {},
      fixedAsset: {},
      lastKnownFunctionalLocation: {},
      lastKnownWarehouse: {},
    };
    const v$ = useVuelidate(validationRules, rfidTag as any);
    v$.value.$validate();

    return {
      rfidTagService,
      alertService,
      rfidTag,
      previousState,
      rfidTagTypeValues,
      rfidGoodsTypeValues,
      rfidTagStatusValues,
      rfidTrackingStatusValues,
      rfidEventTypeValues,
      isSaving,
      currentLanguage,
      equipments,
      materialInventories,
      fixedAssets,
      functionalLocations,
      warehouses,
      v$,
      ...useDateFormat({ entityRef: rfidTag }),
      t$,
    };
  },
  created(): void {},
  methods: {
    save(): void {
      this.isSaving = true;
      if (this.rfidTag.id) {
        this.rfidTagService()
          .update(this.rfidTag)
          .then(param => {
            this.isSaving = false;
            this.previousState();
            this.alertService.showInfo(this.t$('ocmmsApp.rfidTag.updated', { param: param.id }));
          })
          .catch(error => {
            this.isSaving = false;
            this.alertService.showHttpError(error.response);
          });
      } else {
        this.rfidTagService()
          .create(this.rfidTag)
          .then(param => {
            this.isSaving = false;
            this.previousState();
            this.alertService.showSuccess(this.t$('ocmmsApp.rfidTag.created', { param: param.id }).toString());
          })
          .catch(error => {
            this.isSaving = false;
            this.alertService.showHttpError(error.response);
          });
      }
    },
  },
});
