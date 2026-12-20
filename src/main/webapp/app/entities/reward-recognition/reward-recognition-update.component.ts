import { type Ref, computed, defineComponent, inject, ref } from 'vue';
import { useI18n } from 'vue-i18n';
import { useRoute, useRouter } from 'vue-router';

import { useVuelidate } from '@vuelidate/core';

import OrganizationService from '@/entities/organization/organization.service';
import OrganizationMemberService from '@/entities/organization-member/organization-member.service';
import { useAlertService } from '@/shared/alert/alert.service';
import { useDateFormat, useValidation } from '@/shared/composables';
import { type IOrganizationMember } from '@/shared/model/organization-member.model';
import { type IOrganization } from '@/shared/model/organization.model';
import { type IRewardRecognition, RewardRecognition } from '@/shared/model/reward-recognition.model';

import RewardRecognitionService from './reward-recognition.service';

export default defineComponent({
  name: 'RewardRecognitionUpdate',
  setup() {
    const rewardRecognitionService = inject('rewardRecognitionService', () => new RewardRecognitionService());
    const alertService = inject('alertService', () => useAlertService(), true);

    const rewardRecognition: Ref<IRewardRecognition> = ref(new RewardRecognition());

    const organizationMemberService = inject('organizationMemberService', () => new OrganizationMemberService());

    const organizationMembers: Ref<IOrganizationMember[]> = ref([]);

    const organizationService = inject('organizationService', () => new OrganizationService());

    const organizations: Ref<IOrganization[]> = ref([]);
    const isSaving = ref(false);
    const currentLanguage = inject('currentLanguage', () => computed(() => navigator.language ?? 'en'), true);

    const route = useRoute();
    const router = useRouter();

    const previousState = () => router.go(-1);

    const retrieveRewardRecognition = async rewardRecognitionId => {
      try {
        const res = await rewardRecognitionService().find(rewardRecognitionId);
        res.createdDate = new Date(res.createdDate);
        res.lastModifiedDate = new Date(res.lastModifiedDate);
        rewardRecognition.value = res;
      } catch (error) {
        alertService.showHttpError(error.response);
      }
    };

    if (route.params?.rewardRecognitionId) {
      retrieveRewardRecognition(route.params.rewardRecognitionId);
    }

    const initRelationships = () => {
      organizationMemberService()
        .retrieve()
        .then(res => {
          organizationMembers.value = res.data;
        });
      organizationService()
        .retrieve()
        .then(res => {
          organizations.value = res.data;
        });
    };

    initRelationships();

    const { t: t$ } = useI18n();
    const validations = useValidation();
    const validationRules = {
      description: {},
      department: {},
      avatar: {},
      enabled: {},
      memo: {},
      createdBy: {},
      createdDate: {},
      lastModifiedBy: {},
      lastModifiedDate: {},
      member: {},
      release: {},
    };
    const v$ = useVuelidate(validationRules, rewardRecognition as any);
    v$.value.$validate();

    return {
      rewardRecognitionService,
      alertService,
      rewardRecognition,
      previousState,
      isSaving,
      currentLanguage,
      organizationMembers,
      organizations,
      v$,
      ...useDateFormat({ entityRef: rewardRecognition }),
      t$,
    };
  },
  created(): void {},
  methods: {
    save(): void {
      this.isSaving = true;
      if (this.rewardRecognition.id) {
        this.rewardRecognitionService()
          .update(this.rewardRecognition)
          .then(param => {
            this.isSaving = false;
            this.previousState();
            this.alertService.showInfo(this.t$('ocmmsApp.rewardRecognition.updated', { param: param.id }));
          })
          .catch(error => {
            this.isSaving = false;
            this.alertService.showHttpError(error.response);
          });
      } else {
        this.rewardRecognitionService()
          .create(this.rewardRecognition)
          .then(param => {
            this.isSaving = false;
            this.previousState();
            this.alertService.showSuccess(this.t$('ocmmsApp.rewardRecognition.created', { param: param.id }).toString());
          })
          .catch(error => {
            this.isSaving = false;
            this.alertService.showHttpError(error.response);
          });
      }
    },
  },
});
