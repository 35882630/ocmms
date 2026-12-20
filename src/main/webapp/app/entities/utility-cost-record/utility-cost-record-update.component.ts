import { type Ref, computed, defineComponent, inject, ref } from 'vue';
import { useI18n } from 'vue-i18n';
import { useRoute, useRouter } from 'vue-router';

import { useVuelidate } from '@vuelidate/core';

import CurrencyService from '@/entities/currency/currency.service';
import UtilityMeterService from '@/entities/utility-meter/utility-meter.service';
import { useAlertService } from '@/shared/alert/alert.service';
import { useDateFormat, useValidation } from '@/shared/composables';
import { type ICurrency } from '@/shared/model/currency.model';
import { UtilityCostType } from '@/shared/model/enumerations/utility-cost-type.model';
import { UtilityType } from '@/shared/model/enumerations/utility-type.model';
import { type IUtilityCostRecord, UtilityCostRecord } from '@/shared/model/utility-cost-record.model';
import { type IUtilityMeter } from '@/shared/model/utility-meter.model';

import UtilityCostRecordService from './utility-cost-record.service';

export default defineComponent({
  name: 'UtilityCostRecordUpdate',
  setup() {
    const utilityCostRecordService = inject('utilityCostRecordService', () => new UtilityCostRecordService());
    const alertService = inject('alertService', () => useAlertService(), true);

    const utilityCostRecord: Ref<IUtilityCostRecord> = ref(new UtilityCostRecord());

    const utilityMeterService = inject('utilityMeterService', () => new UtilityMeterService());

    const utilityMeters: Ref<IUtilityMeter[]> = ref([]);

    const currencyService = inject('currencyService', () => new CurrencyService());

    const currencies: Ref<ICurrency[]> = ref([]);
    const utilityTypeValues: Ref<string[]> = ref(Object.keys(UtilityType));
    const utilityCostTypeValues: Ref<string[]> = ref(Object.keys(UtilityCostType));
    const isSaving = ref(false);
    const currentLanguage = inject('currentLanguage', () => computed(() => navigator.language ?? 'en'), true);

    const route = useRoute();
    const router = useRouter();

    const previousState = () => router.go(-1);

    const retrieveUtilityCostRecord = async utilityCostRecordId => {
      try {
        const res = await utilityCostRecordService().find(utilityCostRecordId);
        res.periodStart = new Date(res.periodStart);
        res.periodEnd = new Date(res.periodEnd);
        res.recordedAt = new Date(res.recordedAt);
        res.createdDate = new Date(res.createdDate);
        res.lastModifiedDate = new Date(res.lastModifiedDate);
        utilityCostRecord.value = res;
      } catch (error) {
        alertService.showHttpError(error.response);
      }
    };

    if (route.params?.utilityCostRecordId) {
      retrieveUtilityCostRecord(route.params.utilityCostRecordId);
    }

    const initRelationships = () => {
      utilityMeterService()
        .retrieve()
        .then(res => {
          utilityMeters.value = res.data;
        });
      currencyService()
        .retrieve()
        .then(res => {
          currencies.value = res.data;
        });
    };

    initRelationships();

    const { t: t$ } = useI18n();
    const validations = useValidation();
    const validationRules = {
      costRecordCode: {
        required: validations.required(t$('entity.validation.required').toString()),
      },
      utilityType: {
        required: validations.required(t$('entity.validation.required').toString()),
      },
      costType: {
        required: validations.required(t$('entity.validation.required').toString()),
      },
      periodStart: {
        required: validations.required(t$('entity.validation.required').toString()),
      },
      periodEnd: {
        required: validations.required(t$('entity.validation.required').toString()),
      },
      usageQuantity: {},
      unitPrice: {},
      fixedCharge: {},
      taxAmount: {},
      totalAmount: {
        required: validations.required(t$('entity.validation.required').toString()),
      },
      invoiceNumber: {},
      recordedAt: {
        required: validations.required(t$('entity.validation.required').toString()),
      },
      memo: {},
      createdBy: {},
      createdDate: {},
      lastModifiedBy: {},
      lastModifiedDate: {},
      meter: {
        required: validations.required(t$('entity.validation.required').toString()),
      },
      currency: {
        required: validations.required(t$('entity.validation.required').toString()),
      },
    };
    const v$ = useVuelidate(validationRules, utilityCostRecord as any);
    v$.value.$validate();

    return {
      utilityCostRecordService,
      alertService,
      utilityCostRecord,
      previousState,
      utilityTypeValues,
      utilityCostTypeValues,
      isSaving,
      currentLanguage,
      utilityMeters,
      currencies,
      v$,
      ...useDateFormat({ entityRef: utilityCostRecord }),
      t$,
    };
  },
  created(): void {},
  methods: {
    save(): void {
      this.isSaving = true;
      if (this.utilityCostRecord.id) {
        this.utilityCostRecordService()
          .update(this.utilityCostRecord)
          .then(param => {
            this.isSaving = false;
            this.previousState();
            this.alertService.showInfo(this.t$('ocmmsApp.utilityCostRecord.updated', { param: param.id }));
          })
          .catch(error => {
            this.isSaving = false;
            this.alertService.showHttpError(error.response);
          });
      } else {
        this.utilityCostRecordService()
          .create(this.utilityCostRecord)
          .then(param => {
            this.isSaving = false;
            this.previousState();
            this.alertService.showSuccess(this.t$('ocmmsApp.utilityCostRecord.created', { param: param.id }).toString());
          })
          .catch(error => {
            this.isSaving = false;
            this.alertService.showHttpError(error.response);
          });
      }
    },
  },
});
