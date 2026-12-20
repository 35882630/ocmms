import { type Ref, computed, defineComponent, inject, ref } from 'vue';
import { useI18n } from 'vue-i18n';
import { useRoute, useRouter } from 'vue-router';

import { useVuelidate } from '@vuelidate/core';

import OrganizationMemberService from '@/entities/organization-member/organization-member.service';
import { useAlertService } from '@/shared/alert/alert.service';
import { useDateFormat, useValidation } from '@/shared/composables';
import { MessageType } from '@/shared/model/enumerations/message-type.model';
import { type IOrganizationMember } from '@/shared/model/organization-member.model';
import { type IShortMessage, ShortMessage } from '@/shared/model/short-message.model';

import ShortMessageService from './short-message.service';

export default defineComponent({
  name: 'ShortMessageUpdate',
  setup() {
    const shortMessageService = inject('shortMessageService', () => new ShortMessageService());
    const alertService = inject('alertService', () => useAlertService(), true);

    const shortMessage: Ref<IShortMessage> = ref(new ShortMessage());

    const organizationMemberService = inject('organizationMemberService', () => new OrganizationMemberService());

    const organizationMembers: Ref<IOrganizationMember[]> = ref([]);
    const messageTypeValues: Ref<string[]> = ref(Object.keys(MessageType));
    const isSaving = ref(false);
    const currentLanguage = inject('currentLanguage', () => computed(() => navigator.language ?? 'en'), true);

    const route = useRoute();
    const router = useRouter();

    const previousState = () => router.go(-1);

    const retrieveShortMessage = async shortMessageId => {
      try {
        const res = await shortMessageService().find(shortMessageId);
        res.startDay = new Date(res.startDay);
        res.endDate = new Date(res.endDate);
        res.createdDate = new Date(res.createdDate);
        res.lastModifiedDate = new Date(res.lastModifiedDate);
        shortMessage.value = res;
      } catch (error) {
        alertService.showHttpError(error.response);
      }
    };

    if (route.params?.shortMessageId) {
      retrieveShortMessage(route.params.shortMessageId);
    }

    const initRelationships = () => {
      organizationMemberService()
        .retrieve()
        .then(res => {
          organizationMembers.value = res.data;
        });
    };

    initRelationships();

    const { t: t$ } = useI18n();
    const validations = useValidation();
    const validationRules = {
      message: {},
      messageType: {},
      enabled: {},
      startDay: {},
      endDate: {},
      memo: {},
      createdBy: {},
      createdDate: {},
      lastModifiedBy: {},
      lastModifiedDate: {},
      submitter: {},
      approver: {},
    };
    const v$ = useVuelidate(validationRules, shortMessage as any);
    v$.value.$validate();

    return {
      shortMessageService,
      alertService,
      shortMessage,
      previousState,
      messageTypeValues,
      isSaving,
      currentLanguage,
      organizationMembers,
      v$,
      ...useDateFormat({ entityRef: shortMessage }),
      t$,
    };
  },
  created(): void {},
  methods: {
    save(): void {
      this.isSaving = true;
      if (this.shortMessage.id) {
        this.shortMessageService()
          .update(this.shortMessage)
          .then(param => {
            this.isSaving = false;
            this.previousState();
            this.alertService.showInfo(this.t$('ocmmsApp.shortMessage.updated', { param: param.id }));
          })
          .catch(error => {
            this.isSaving = false;
            this.alertService.showHttpError(error.response);
          });
      } else {
        this.shortMessageService()
          .create(this.shortMessage)
          .then(param => {
            this.isSaving = false;
            this.previousState();
            this.alertService.showSuccess(this.t$('ocmmsApp.shortMessage.created', { param: param.id }).toString());
          })
          .catch(error => {
            this.isSaving = false;
            this.alertService.showHttpError(error.response);
          });
      }
    },
  },
});
