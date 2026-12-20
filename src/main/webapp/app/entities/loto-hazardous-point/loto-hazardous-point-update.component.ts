import { type Ref, computed, defineComponent, inject, ref } from 'vue';
import { useI18n } from 'vue-i18n';
import { useRoute, useRouter } from 'vue-router';

import { useVuelidate } from '@vuelidate/core';

import LotoLabelInformationService from '@/entities/loto-label-information/loto-label-information.service';
import LotoPotentialHazardousService from '@/entities/loto-potential-hazardous/loto-potential-hazardous.service';
import OrganizationMemberService from '@/entities/organization-member/organization-member.service';
import { useAlertService } from '@/shared/alert/alert.service';
import { useDateFormat, useValidation } from '@/shared/composables';
import { LotoStatus } from '@/shared/model/enumerations/loto-status.model';
import { type ILotoHazardousPoint, LotoHazardousPoint } from '@/shared/model/loto-hazardous-point.model';
import { type ILotoLabelInformation } from '@/shared/model/loto-label-information.model';
import { type ILotoPotentialHazardous } from '@/shared/model/loto-potential-hazardous.model';
import { type IOrganizationMember } from '@/shared/model/organization-member.model';

import LotoHazardousPointService from './loto-hazardous-point.service';

export default defineComponent({
  name: 'LotoHazardousPointUpdate',
  setup() {
    const lotoHazardousPointService = inject('lotoHazardousPointService', () => new LotoHazardousPointService());
    const alertService = inject('alertService', () => useAlertService(), true);

    const lotoHazardousPoint: Ref<ILotoHazardousPoint> = ref(new LotoHazardousPoint());

    const lotoPotentialHazardousService = inject('lotoPotentialHazardousService', () => new LotoPotentialHazardousService());

    const lotoPotentialHazardouses: Ref<ILotoPotentialHazardous[]> = ref([]);

    const organizationMemberService = inject('organizationMemberService', () => new OrganizationMemberService());

    const organizationMembers: Ref<IOrganizationMember[]> = ref([]);

    const lotoLabelInformationService = inject('lotoLabelInformationService', () => new LotoLabelInformationService());

    const lotoLabelInformations: Ref<ILotoLabelInformation[]> = ref([]);
    const lotoStatusValues: Ref<string[]> = ref(Object.keys(LotoStatus));
    const isSaving = ref(false);
    const currentLanguage = inject('currentLanguage', () => computed(() => navigator.language ?? 'en'), true);

    const route = useRoute();
    const router = useRouter();

    const previousState = () => router.go(-1);

    const retrieveLotoHazardousPoint = async lotoHazardousPointId => {
      try {
        const res = await lotoHazardousPointService().find(lotoHazardousPointId);
        res.createdDate = new Date(res.createdDate);
        res.lastModifiedDate = new Date(res.lastModifiedDate);
        lotoHazardousPoint.value = res;
      } catch (error) {
        alertService.showHttpError(error.response);
      }
    };

    if (route.params?.lotoHazardousPointId) {
      retrieveLotoHazardousPoint(route.params.lotoHazardousPointId);
    }

    const initRelationships = () => {
      lotoPotentialHazardousService()
        .retrieve()
        .then(res => {
          lotoPotentialHazardouses.value = res.data;
        });
      organizationMemberService()
        .retrieve()
        .then(res => {
          organizationMembers.value = res.data;
        });
      lotoLabelInformationService()
        .retrieve()
        .then(res => {
          lotoLabelInformations.value = res.data;
        });
    };

    initRelationships();

    const { t: t$ } = useI18n();
    const validations = useValidation();
    const validationRules = {
      location: {},
      method: {},
      note: {},
      pointTag: {},
      verification: {},
      energyDimension: {},
      energyRelease: {},
      status: {},
      version: {},
      createdBy: {},
      createdDate: {},
      lastModifiedBy: {},
      lastModifiedDate: {},
      lotoPotentialHazardous: {},
      developedBy: {},
      reviewedBy: {},
      releasedBy: {},
      lotoLabelInformations: {},
    };
    const v$ = useVuelidate(validationRules, lotoHazardousPoint as any);
    v$.value.$validate();

    return {
      lotoHazardousPointService,
      alertService,
      lotoHazardousPoint,
      previousState,
      lotoStatusValues,
      isSaving,
      currentLanguage,
      lotoPotentialHazardouses,
      organizationMembers,
      lotoLabelInformations,
      v$,
      ...useDateFormat({ entityRef: lotoHazardousPoint }),
      t$,
    };
  },
  created(): void {
    this.lotoHazardousPoint.lotoLabelInformations = [];
  },
  methods: {
    save(): void {
      this.isSaving = true;
      if (this.lotoHazardousPoint.id) {
        this.lotoHazardousPointService()
          .update(this.lotoHazardousPoint)
          .then(param => {
            this.isSaving = false;
            this.previousState();
            this.alertService.showInfo(this.t$('ocmmsApp.lotoHazardousPoint.updated', { param: param.id }));
          })
          .catch(error => {
            this.isSaving = false;
            this.alertService.showHttpError(error.response);
          });
      } else {
        this.lotoHazardousPointService()
          .create(this.lotoHazardousPoint)
          .then(param => {
            this.isSaving = false;
            this.previousState();
            this.alertService.showSuccess(this.t$('ocmmsApp.lotoHazardousPoint.created', { param: param.id }).toString());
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
