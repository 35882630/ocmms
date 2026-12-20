import { type Ref, computed, defineComponent, inject, ref } from 'vue';
import { useI18n } from 'vue-i18n';
import { useRoute, useRouter } from 'vue-router';

import { useVuelidate } from '@vuelidate/core';

import LotoGeneralInformationService from '@/entities/loto-general-information/loto-general-information.service';
import LotoHazardousPointService from '@/entities/loto-hazardous-point/loto-hazardous-point.service';
import OrganizationMemberService from '@/entities/organization-member/organization-member.service';
import { useAlertService } from '@/shared/alert/alert.service';
import { useDateFormat, useValidation } from '@/shared/composables';
import { LotoStatus } from '@/shared/model/enumerations/loto-status.model';
import { type ILotoGeneralInformation } from '@/shared/model/loto-general-information.model';
import { type ILotoHazardousPoint } from '@/shared/model/loto-hazardous-point.model';
import { type ILotoLabelInformation, LotoLabelInformation } from '@/shared/model/loto-label-information.model';
import { type IOrganizationMember } from '@/shared/model/organization-member.model';

import LotoLabelInformationService from './loto-label-information.service';

export default defineComponent({
  name: 'LotoLabelInformationUpdate',
  setup() {
    const lotoLabelInformationService = inject('lotoLabelInformationService', () => new LotoLabelInformationService());
    const alertService = inject('alertService', () => useAlertService(), true);

    const lotoLabelInformation: Ref<ILotoLabelInformation> = ref(new LotoLabelInformation());

    const organizationMemberService = inject('organizationMemberService', () => new OrganizationMemberService());

    const organizationMembers: Ref<IOrganizationMember[]> = ref([]);

    const lotoGeneralInformationService = inject('lotoGeneralInformationService', () => new LotoGeneralInformationService());

    const lotoGeneralInformations: Ref<ILotoGeneralInformation[]> = ref([]);

    const lotoHazardousPointService = inject('lotoHazardousPointService', () => new LotoHazardousPointService());

    const lotoHazardousPoints: Ref<ILotoHazardousPoint[]> = ref([]);
    const lotoStatusValues: Ref<string[]> = ref(Object.keys(LotoStatus));
    const isSaving = ref(false);
    const currentLanguage = inject('currentLanguage', () => computed(() => navigator.language ?? 'en'), true);

    const route = useRoute();
    const router = useRouter();

    const previousState = () => router.go(-1);

    const retrieveLotoLabelInformation = async lotoLabelInformationId => {
      try {
        const res = await lotoLabelInformationService().find(lotoLabelInformationId);
        res.developedDate = new Date(res.developedDate);
        res.reviewedDate = new Date(res.reviewedDate);
        res.releasedDate = new Date(res.releasedDate);
        res.createdDate = new Date(res.createdDate);
        res.lastModifiedDate = new Date(res.lastModifiedDate);
        lotoLabelInformation.value = res;
      } catch (error) {
        alertService.showHttpError(error.response);
      }
    };

    if (route.params?.lotoLabelInformationId) {
      retrieveLotoLabelInformation(route.params.lotoLabelInformationId);
    }

    const initRelationships = () => {
      organizationMemberService()
        .retrieve()
        .then(res => {
          organizationMembers.value = res.data;
        });
      lotoGeneralInformationService()
        .retrieve()
        .then(res => {
          lotoGeneralInformations.value = res.data;
        });
      lotoHazardousPointService()
        .retrieve()
        .then(res => {
          lotoHazardousPoints.value = res.data;
        });
    };

    initRelationships();

    const { t: t$ } = useI18n();
    const validations = useValidation();
    const validationRules = {
      barContent: {},
      lotoTag: {},
      nextReviewDate: {},
      note: {},
      deviceDescription: {},
      location: {},
      memo: {},
      status: {},
      developedDate: {},
      reviewedDate: {},
      processComment: {},
      releasedDate: {},
      version: {},
      createdBy: {},
      createdDate: {},
      lastModifiedBy: {},
      lastModifiedDate: {},
      developedBy: {},
      reviewedBy: {},
      releasedBy: {},
      lotoGeneralInformation: {},
      lotoHazardousPoints: {},
    };
    const v$ = useVuelidate(validationRules, lotoLabelInformation as any);
    v$.value.$validate();

    return {
      lotoLabelInformationService,
      alertService,
      lotoLabelInformation,
      previousState,
      lotoStatusValues,
      isSaving,
      currentLanguage,
      organizationMembers,
      lotoGeneralInformations,
      lotoHazardousPoints,
      v$,
      ...useDateFormat({ entityRef: lotoLabelInformation }),
      t$,
    };
  },
  created(): void {
    this.lotoLabelInformation.lotoHazardousPoints = [];
  },
  methods: {
    save(): void {
      this.isSaving = true;
      if (this.lotoLabelInformation.id) {
        this.lotoLabelInformationService()
          .update(this.lotoLabelInformation)
          .then(param => {
            this.isSaving = false;
            this.previousState();
            this.alertService.showInfo(this.t$('ocmmsApp.lotoLabelInformation.updated', { param: param.id }));
          })
          .catch(error => {
            this.isSaving = false;
            this.alertService.showHttpError(error.response);
          });
      } else {
        this.lotoLabelInformationService()
          .create(this.lotoLabelInformation)
          .then(param => {
            this.isSaving = false;
            this.previousState();
            this.alertService.showSuccess(this.t$('ocmmsApp.lotoLabelInformation.created', { param: param.id }).toString());
          })
          .catch(error => {
            this.isSaving = false;
            this.alertService.showHttpError(error.response);
          });
      }
    },

    getSelected(selectedVals, option, pkField = 'id'): any {
      if (selectedVals) {
        return selectedVals.find(value => option[pkField] === value[pkField]) ?? option;
      }
      return option;
    },
  },
});
