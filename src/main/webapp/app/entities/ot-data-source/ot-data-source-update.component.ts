import { type Ref, computed, defineComponent, inject, ref } from 'vue';
import { useI18n } from 'vue-i18n';
import { useRoute, useRouter } from 'vue-router';

import { useVuelidate } from '@vuelidate/core';

import OtDeviceService from '@/entities/ot-device/ot-device.service';
import { useAlertService } from '@/shared/alert/alert.service';
import { useDateFormat, useValidation } from '@/shared/composables';
import { type IOtDataSource, OtDataSource } from '@/shared/model/ot-data-source.model';
import { type IOtDevice } from '@/shared/model/ot-device.model';

import OtDataSourceService from './ot-data-source.service';

export default defineComponent({
  name: 'OtDataSourceUpdate',
  setup() {
    const otDataSourceService = inject('otDataSourceService', () => new OtDataSourceService());
    const alertService = inject('alertService', () => useAlertService(), true);

    const otDataSource: Ref<IOtDataSource> = ref(new OtDataSource());

    const otDeviceService = inject('otDeviceService', () => new OtDeviceService());

    const otDevices: Ref<IOtDevice[]> = ref([]);
    const isSaving = ref(false);
    const currentLanguage = inject('currentLanguage', () => computed(() => navigator.language ?? 'en'), true);

    const route = useRoute();
    const router = useRouter();

    const previousState = () => router.go(-1);

    const retrieveOtDataSource = async otDataSourceId => {
      try {
        const res = await otDataSourceService().find(otDataSourceId);
        res.createdDate = new Date(res.createdDate);
        res.lastModifiedDate = new Date(res.lastModifiedDate);
        otDataSource.value = res;
      } catch (error) {
        alertService.showHttpError(error.response);
      }
    };

    if (route.params?.otDataSourceId) {
      retrieveOtDataSource(route.params.otDataSourceId);
    }

    const initRelationships = () => {
      otDeviceService()
        .retrieve()
        .then(res => {
          otDevices.value = res.data;
        });
    };

    initRelationships();

    const { t: t$ } = useI18n();
    const validations = useValidation();
    const validationRules = {
      name: {},
      connectionString: {},
      description: {},
      createdBy: {},
      createdDate: {},
      lastModifiedBy: {},
      lastModifiedDate: {},
      otDevice: {},
    };
    const v$ = useVuelidate(validationRules, otDataSource as any);
    v$.value.$validate();

    return {
      otDataSourceService,
      alertService,
      otDataSource,
      previousState,
      isSaving,
      currentLanguage,
      otDevices,
      v$,
      ...useDateFormat({ entityRef: otDataSource }),
      t$,
    };
  },
  created(): void {},
  methods: {
    save(): void {
      this.isSaving = true;
      if (this.otDataSource.id) {
        this.otDataSourceService()
          .update(this.otDataSource)
          .then(param => {
            this.isSaving = false;
            this.previousState();
            this.alertService.showInfo(this.t$('ocmmsApp.otDataSource.updated', { param: param.id }));
          })
          .catch(error => {
            this.isSaving = false;
            this.alertService.showHttpError(error.response);
          });
      } else {
        this.otDataSourceService()
          .create(this.otDataSource)
          .then(param => {
            this.isSaving = false;
            this.previousState();
            this.alertService.showSuccess(this.t$('ocmmsApp.otDataSource.created', { param: param.id }).toString());
          })
          .catch(error => {
            this.isSaving = false;
            this.alertService.showHttpError(error.response);
          });
      }
    },
  },
});
