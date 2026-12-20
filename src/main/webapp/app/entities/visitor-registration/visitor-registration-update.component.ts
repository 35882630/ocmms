import { type Ref, computed, defineComponent, inject, ref } from 'vue';
import { useI18n } from 'vue-i18n';
import { useRoute, useRouter } from 'vue-router';

import { useVuelidate } from '@vuelidate/core';

import AccessMemberService from '@/entities/access-member/access-member.service';
import { useAlertService } from '@/shared/alert/alert.service';
import { useDateFormat, useValidation } from '@/shared/composables';
import { type IAccessMember } from '@/shared/model/access-member.model';
import { type IVisitorRegistration, VisitorRegistration } from '@/shared/model/visitor-registration.model';

import VisitorRegistrationService from './visitor-registration.service';

export default defineComponent({
  name: 'VisitorRegistrationUpdate',
  setup() {
    const visitorRegistrationService = inject('visitorRegistrationService', () => new VisitorRegistrationService());
    const alertService = inject('alertService', () => useAlertService(), true);

    const visitorRegistration: Ref<IVisitorRegistration> = ref(new VisitorRegistration());

    const accessMemberService = inject('accessMemberService', () => new AccessMemberService());

    const accessMembers: Ref<IAccessMember[]> = ref([]);
    const isSaving = ref(false);
    const currentLanguage = inject('currentLanguage', () => computed(() => navigator.language ?? 'en'), true);

    const route = useRoute();
    const router = useRouter();

    const previousState = () => router.go(-1);

    const retrieveVisitorRegistration = async visitorRegistrationId => {
      try {
        const res = await visitorRegistrationService().find(visitorRegistrationId);
        res.createdDate = new Date(res.createdDate);
        res.lastModifiedDate = new Date(res.lastModifiedDate);
        visitorRegistration.value = res;
      } catch (error) {
        alertService.showHttpError(error.response);
      }
    };

    if (route.params?.visitorRegistrationId) {
      retrieveVisitorRegistration(route.params.visitorRegistrationId);
    }

    const initRelationships = () => {
      accessMemberService()
        .retrieve()
        .then(res => {
          accessMembers.value = res.data;
        });
    };

    initRelationships();

    const { t: t$ } = useI18n();
    const validations = useValidation();
    const validationRules = {
      visitorPhone: {},
      visitorName: {},
      purpose: {},
      createdBy: {},
      createdDate: {},
      lastModifiedBy: {},
      lastModifiedDate: {},
      baggeNumber: {},
      host: {},
    };
    const v$ = useVuelidate(validationRules, visitorRegistration as any);
    v$.value.$validate();

    return {
      visitorRegistrationService,
      alertService,
      visitorRegistration,
      previousState,
      isSaving,
      currentLanguage,
      accessMembers,
      v$,
      ...useDateFormat({ entityRef: visitorRegistration }),
      t$,
    };
  },
  created(): void {},
  methods: {
    save(): void {
      this.isSaving = true;
      if (this.visitorRegistration.id) {
        this.visitorRegistrationService()
          .update(this.visitorRegistration)
          .then(param => {
            this.isSaving = false;
            this.previousState();
            this.alertService.showInfo(this.t$('ocmmsApp.visitorRegistration.updated', { param: param.id }));
          })
          .catch(error => {
            this.isSaving = false;
            this.alertService.showHttpError(error.response);
          });
      } else {
        this.visitorRegistrationService()
          .create(this.visitorRegistration)
          .then(param => {
            this.isSaving = false;
            this.previousState();
            this.alertService.showSuccess(this.t$('ocmmsApp.visitorRegistration.created', { param: param.id }).toString());
          })
          .catch(error => {
            this.isSaving = false;
            this.alertService.showHttpError(error.response);
          });
      }
    },
  },
});
