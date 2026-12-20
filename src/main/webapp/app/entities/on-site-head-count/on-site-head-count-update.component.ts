import { type Ref, computed, defineComponent, inject, ref } from 'vue';
import { useI18n } from 'vue-i18n';
import { useRoute, useRouter } from 'vue-router';

import { useVuelidate } from '@vuelidate/core';

import { useAlertService } from '@/shared/alert/alert.service';
import { useDateFormat, useValidation } from '@/shared/composables';
import { PersonType } from '@/shared/model/enumerations/person-type.model';
import { type IOnSiteHeadCount, OnSiteHeadCount } from '@/shared/model/on-site-head-count.model';

import OnSiteHeadCountService from './on-site-head-count.service';

export default defineComponent({
  name: 'OnSiteHeadCountUpdate',
  setup() {
    const onSiteHeadCountService = inject('onSiteHeadCountService', () => new OnSiteHeadCountService());
    const alertService = inject('alertService', () => useAlertService(), true);

    const onSiteHeadCount: Ref<IOnSiteHeadCount> = ref(new OnSiteHeadCount());
    const personTypeValues: Ref<string[]> = ref(Object.keys(PersonType));
    const isSaving = ref(false);
    const currentLanguage = inject('currentLanguage', () => computed(() => navigator.language ?? 'en'), true);

    const route = useRoute();
    const router = useRouter();

    const previousState = () => router.go(-1);

    const retrieveOnSiteHeadCount = async onSiteHeadCountId => {
      try {
        const res = await onSiteHeadCountService().find(onSiteHeadCountId);
        res.createdDate = new Date(res.createdDate);
        res.lastModifiedDate = new Date(res.lastModifiedDate);
        onSiteHeadCount.value = res;
      } catch (error) {
        alertService.showHttpError(error.response);
      }
    };

    if (route.params?.onSiteHeadCountId) {
      retrieveOnSiteHeadCount(route.params.onSiteHeadCountId);
    }

    const { t: t$ } = useI18n();
    const validations = useValidation();
    const validationRules = {
      orgIndexCode: {},
      orgGroupName: {},
      orgName: {},
      personType: {
        required: validations.required(t$('entity.validation.required').toString()),
      },
      orgCount: {},
      memo: {},
      createdBy: {},
      createdDate: {},
      lastModifiedBy: {},
      lastModifiedDate: {},
    };
    const v$ = useVuelidate(validationRules, onSiteHeadCount as any);
    v$.value.$validate();

    return {
      onSiteHeadCountService,
      alertService,
      onSiteHeadCount,
      previousState,
      personTypeValues,
      isSaving,
      currentLanguage,
      v$,
      ...useDateFormat({ entityRef: onSiteHeadCount }),
      t$,
    };
  },
  created(): void {},
  methods: {
    save(): void {
      this.isSaving = true;
      if (this.onSiteHeadCount.id) {
        this.onSiteHeadCountService()
          .update(this.onSiteHeadCount)
          .then(param => {
            this.isSaving = false;
            this.previousState();
            this.alertService.showInfo(this.t$('ocmmsApp.onSiteHeadCount.updated', { param: param.id }));
          })
          .catch(error => {
            this.isSaving = false;
            this.alertService.showHttpError(error.response);
          });
      } else {
        this.onSiteHeadCountService()
          .create(this.onSiteHeadCount)
          .then(param => {
            this.isSaving = false;
            this.previousState();
            this.alertService.showSuccess(this.t$('ocmmsApp.onSiteHeadCount.created', { param: param.id }).toString());
          })
          .catch(error => {
            this.isSaving = false;
            this.alertService.showHttpError(error.response);
          });
      }
    },
  },
});
