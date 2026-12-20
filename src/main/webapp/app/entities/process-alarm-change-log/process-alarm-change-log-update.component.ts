import { type Ref, computed, defineComponent, inject, ref } from 'vue';
import { useI18n } from 'vue-i18n';
import { useRoute, useRouter } from 'vue-router';

import { useVuelidate } from '@vuelidate/core';

import OrganizationMemberService from '@/entities/organization-member/organization-member.service';
import ProcessAlarmDefinitionService from '@/entities/process-alarm-definition/process-alarm-definition.service';
import { useAlertService } from '@/shared/alert/alert.service';
import { useDateFormat, useValidation } from '@/shared/composables';
import { type IOrganizationMember } from '@/shared/model/organization-member.model';
import { type IProcessAlarmChangeLog, ProcessAlarmChangeLog } from '@/shared/model/process-alarm-change-log.model';
import { type IProcessAlarmDefinition } from '@/shared/model/process-alarm-definition.model';

import ProcessAlarmChangeLogService from './process-alarm-change-log.service';

export default defineComponent({
  name: 'ProcessAlarmChangeLogUpdate',
  setup() {
    const processAlarmChangeLogService = inject('processAlarmChangeLogService', () => new ProcessAlarmChangeLogService());
    const alertService = inject('alertService', () => useAlertService(), true);

    const processAlarmChangeLog: Ref<IProcessAlarmChangeLog> = ref(new ProcessAlarmChangeLog());

    const organizationMemberService = inject('organizationMemberService', () => new OrganizationMemberService());

    const organizationMembers: Ref<IOrganizationMember[]> = ref([]);

    const processAlarmDefinitionService = inject('processAlarmDefinitionService', () => new ProcessAlarmDefinitionService());

    const processAlarmDefinitions: Ref<IProcessAlarmDefinition[]> = ref([]);
    const isSaving = ref(false);
    const currentLanguage = inject('currentLanguage', () => computed(() => navigator.language ?? 'en'), true);

    const route = useRoute();
    const router = useRouter();

    const previousState = () => router.go(-1);

    const retrieveProcessAlarmChangeLog = async processAlarmChangeLogId => {
      try {
        const res = await processAlarmChangeLogService().find(processAlarmChangeLogId);
        res.createdDate = new Date(res.createdDate);
        res.lastModifiedDate = new Date(res.lastModifiedDate);
        processAlarmChangeLog.value = res;
      } catch (error) {
        alertService.showHttpError(error.response);
      }
    };

    if (route.params?.processAlarmChangeLogId) {
      retrieveProcessAlarmChangeLog(route.params.processAlarmChangeLogId);
    }

    const initRelationships = () => {
      organizationMemberService()
        .retrieve()
        .then(res => {
          organizationMembers.value = res.data;
        });
      processAlarmDefinitionService()
        .retrieve()
        .then(res => {
          processAlarmDefinitions.value = res.data;
        });
    };

    initRelationships();

    const { t: t$ } = useI18n();
    const validations = useValidation();
    const validationRules = {
      changedAttribute: {},
      beforeValue: {},
      newValue: {},
      changeReason: {},
      changeDate: {},
      memo: {},
      createdBy: {},
      createdDate: {},
      lastModifiedBy: {},
      lastModifiedDate: {},
      releasedBy: {},
      reviewedBy: {},
      developedBy: {},
      processAlarmDefinition: {},
    };
    const v$ = useVuelidate(validationRules, processAlarmChangeLog as any);
    v$.value.$validate();

    return {
      processAlarmChangeLogService,
      alertService,
      processAlarmChangeLog,
      previousState,
      isSaving,
      currentLanguage,
      organizationMembers,
      processAlarmDefinitions,
      v$,
      ...useDateFormat({ entityRef: processAlarmChangeLog }),
      t$,
    };
  },
  created(): void {},
  methods: {
    save(): void {
      this.isSaving = true;
      if (this.processAlarmChangeLog.id) {
        this.processAlarmChangeLogService()
          .update(this.processAlarmChangeLog)
          .then(param => {
            this.isSaving = false;
            this.previousState();
            this.alertService.showInfo(this.t$('ocmmsApp.processAlarmChangeLog.updated', { param: param.id }));
          })
          .catch(error => {
            this.isSaving = false;
            this.alertService.showHttpError(error.response);
          });
      } else {
        this.processAlarmChangeLogService()
          .create(this.processAlarmChangeLog)
          .then(param => {
            this.isSaving = false;
            this.previousState();
            this.alertService.showSuccess(this.t$('ocmmsApp.processAlarmChangeLog.created', { param: param.id }).toString());
          })
          .catch(error => {
            this.isSaving = false;
            this.alertService.showHttpError(error.response);
          });
      }
    },
  },
});
