import { type Ref, computed, defineComponent, inject, ref } from 'vue';
import { useI18n } from 'vue-i18n';
import { useRoute, useRouter } from 'vue-router';

import { useVuelidate } from '@vuelidate/core';

import MaintenanceStandardService from '@/entities/maintenance-standard/maintenance-standard.service';
import { useAlertService } from '@/shared/alert/alert.service';
import { useDateFormat, useValidation } from '@/shared/composables';
import useDataUtils from '@/shared/data/data-utils.service';
import { type IMaintenanceStandardItem, MaintenanceStandardItem } from '@/shared/model/maintenance-standard-item.model';
import { type IMaintenanceStandard } from '@/shared/model/maintenance-standard.model';

import MaintenanceStandardItemService from './maintenance-standard-item.service';

export default defineComponent({
  name: 'MaintenanceStandardItemUpdate',
  setup() {
    const maintenanceStandardItemService = inject('maintenanceStandardItemService', () => new MaintenanceStandardItemService());
    const alertService = inject('alertService', () => useAlertService(), true);

    const maintenanceStandardItem: Ref<IMaintenanceStandardItem> = ref(new MaintenanceStandardItem());

    const maintenanceStandardService = inject('maintenanceStandardService', () => new MaintenanceStandardService());

    const maintenanceStandards: Ref<IMaintenanceStandard[]> = ref([]);
    const isSaving = ref(false);
    const currentLanguage = inject('currentLanguage', () => computed(() => navigator.language ?? 'en'), true);

    const route = useRoute();
    const router = useRouter();

    const previousState = () => router.go(-1);

    const retrieveMaintenanceStandardItem = async maintenanceStandardItemId => {
      try {
        const res = await maintenanceStandardItemService().find(maintenanceStandardItemId);
        res.createdDate = new Date(res.createdDate);
        res.lastModifiedDate = new Date(res.lastModifiedDate);
        maintenanceStandardItem.value = res;
      } catch (error) {
        alertService.showHttpError(error.response);
      }
    };

    if (route.params?.maintenanceStandardItemId) {
      retrieveMaintenanceStandardItem(route.params.maintenanceStandardItemId);
    }

    const initRelationships = () => {
      maintenanceStandardService()
        .retrieve()
        .then(res => {
          maintenanceStandards.value = res.data;
        });
    };

    initRelationships();

    const dataUtils = useDataUtils();

    const { t: t$ } = useI18n();
    const validations = useValidation();
    const validationRules = {
      itemCode: {
        required: validations.required(t$('entity.validation.required').toString()),
      },
      sequenceNumber: {
        required: validations.required(t$('entity.validation.required').toString()),
        integer: validations.integer(t$('entity.validation.number').toString()),
      },
      action: {
        required: validations.required(t$('entity.validation.required').toString()),
      },
      acceptanceCriteria: {},
      mandatory: {
        required: validations.required(t$('entity.validation.required').toString()),
      },
      estimatedDurationHours: {},
      createdBy: {},
      createdDate: {},
      lastModifiedBy: {},
      lastModifiedDate: {},
      standard: {
        required: validations.required(t$('entity.validation.required').toString()),
      },
    };
    const v$ = useVuelidate(validationRules, maintenanceStandardItem as any);
    v$.value.$validate();

    return {
      maintenanceStandardItemService,
      alertService,
      maintenanceStandardItem,
      previousState,
      isSaving,
      currentLanguage,
      maintenanceStandards,
      ...dataUtils,
      v$,
      ...useDateFormat({ entityRef: maintenanceStandardItem }),
      t$,
    };
  },
  created(): void {},
  methods: {
    save(): void {
      this.isSaving = true;
      if (this.maintenanceStandardItem.id) {
        this.maintenanceStandardItemService()
          .update(this.maintenanceStandardItem)
          .then(param => {
            this.isSaving = false;
            this.previousState();
            this.alertService.showInfo(this.t$('ocmmsApp.maintenanceStandardItem.updated', { param: param.id }));
          })
          .catch(error => {
            this.isSaving = false;
            this.alertService.showHttpError(error.response);
          });
      } else {
        this.maintenanceStandardItemService()
          .create(this.maintenanceStandardItem)
          .then(param => {
            this.isSaving = false;
            this.previousState();
            this.alertService.showSuccess(this.t$('ocmmsApp.maintenanceStandardItem.created', { param: param.id }).toString());
          })
          .catch(error => {
            this.isSaving = false;
            this.alertService.showHttpError(error.response);
          });
      }
    },
  },
});
