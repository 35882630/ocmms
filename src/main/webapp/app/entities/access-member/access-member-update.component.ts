import { type Ref, computed, defineComponent, inject, ref } from 'vue';
import { useI18n } from 'vue-i18n';
import { useRoute, useRouter } from 'vue-router';

import { useVuelidate } from '@vuelidate/core';

import { useAlertService } from '@/shared/alert/alert.service';
import { useDateFormat, useValidation } from '@/shared/composables';
import { AccessMember, type IAccessMember } from '@/shared/model/access-member.model';

import AccessMemberService from './access-member.service';

export default defineComponent({
  name: 'AccessMemberUpdate',
  setup() {
    const accessMemberService = inject('accessMemberService', () => new AccessMemberService());
    const alertService = inject('alertService', () => useAlertService(), true);

    const accessMember: Ref<IAccessMember> = ref(new AccessMember());
    const isSaving = ref(false);
    const currentLanguage = inject('currentLanguage', () => computed(() => navigator.language ?? 'en'), true);

    const route = useRoute();
    const router = useRouter();

    const previousState = () => router.go(-1);

    const retrieveAccessMember = async accessMemberId => {
      try {
        const res = await accessMemberService().find(accessMemberId);
        res.lastEventTime = new Date(res.lastEventTime);
        res.createdDate = new Date(res.createdDate);
        res.lastModifiedDate = new Date(res.lastModifiedDate);
        accessMember.value = res;
      } catch (error) {
        alertService.showHttpError(error.response);
      }
    };

    if (route.params?.accessMemberId) {
      retrieveAccessMember(route.params.accessMemberId);
    }

    const initRelationships = () => {};

    initRelationships();

    const { t: t$ } = useI18n();
    const validations = useValidation();
    const validationRules = {
      orgIndexCode: {},
      orgName: {},
      personId: {},
      personName: {},
      inAndOutType: {},
      lastEventTime: {},
      createdBy: {},
      createdDate: {},
      lastModifiedBy: {},
      lastModifiedDate: {},
      isHost: {},
      visitorRegistrations: {},
    };
    const v$ = useVuelidate(validationRules, accessMember as any);
    v$.value.$validate();

    return {
      accessMemberService,
      alertService,
      accessMember,
      previousState,
      isSaving,
      currentLanguage,
      v$,
      ...useDateFormat({ entityRef: accessMember }),
      t$,
    };
  },
  created(): void {},
  methods: {
    save(): void {
      this.isSaving = true;
      if (this.accessMember.id) {
        this.accessMemberService()
          .update(this.accessMember)
          .then(param => {
            this.isSaving = false;
            this.previousState();
            this.alertService.showInfo(this.t$('ocmmsApp.accessMember.updated', { param: param.id }));
          })
          .catch(error => {
            this.isSaving = false;
            this.alertService.showHttpError(error.response);
          });
      } else {
        this.accessMemberService()
          .create(this.accessMember)
          .then(param => {
            this.isSaving = false;
            this.previousState();
            this.alertService.showSuccess(this.t$('ocmmsApp.accessMember.created', { param: param.id }).toString());
          })
          .catch(error => {
            this.isSaving = false;
            this.alertService.showHttpError(error.response);
          });
      }
    },
  },
});
