import { type Ref, computed, defineComponent, inject, ref } from 'vue';
import { useI18n } from 'vue-i18n';
import { useRoute, useRouter } from 'vue-router';

import { useVuelidate } from '@vuelidate/core';

import { useAlertService } from '@/shared/alert/alert.service';
import { useDateFormat, useValidation } from '@/shared/composables';
import { OrganizationLevel } from '@/shared/model/enumerations/organization-level.model';
import { OrganizationType } from '@/shared/model/enumerations/organization-type.model';
import { type IOrganization, Organization } from '@/shared/model/organization.model';

import OrganizationService from './organization.service';

export default defineComponent({
  name: 'OrganizationUpdate',
  setup() {
    const organizationService = inject('organizationService', () => new OrganizationService());
    const alertService = inject('alertService', () => useAlertService(), true);

    const organization: Ref<IOrganization> = ref(new Organization());

    const organizations: Ref<IOrganization[]> = ref([]);
    const organizationLevelValues: Ref<string[]> = ref(Object.keys(OrganizationLevel));
    const organizationTypeValues: Ref<string[]> = ref(Object.keys(OrganizationType));
    const isSaving = ref(false);
    const currentLanguage = inject('currentLanguage', () => computed(() => navigator.language ?? 'en'), true);

    const route = useRoute();
    const router = useRouter();

    const previousState = () => router.go(-1);

    const retrieveOrganization = async organizationId => {
      try {
        const res = await organizationService().find(organizationId);
        res.createdDate = new Date(res.createdDate);
        res.lastModifiedDate = new Date(res.lastModifiedDate);
        organization.value = res;
      } catch (error) {
        alertService.showHttpError(error.response);
      }
    };

    if (route.params?.organizationId) {
      retrieveOrganization(route.params.organizationId);
    }

    const initRelationships = () => {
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
      code: {
        required: validations.required(t$('entity.validation.required').toString()),
      },
      orgName: {},
      address: {},
      phone: {},
      mail: {},
      isSubOrg: {},
      disabled: {},
      organizationLevel: {},
      organizationType: {},
      root: {},
      createdBy: {},
      createdDate: {},
      lastModifiedBy: {},
      lastModifiedDate: {},
      parentOrganization: {},
      childOrganizationses: {},
    };
    const v$ = useVuelidate(validationRules, organization as any);
    v$.value.$validate();

    return {
      organizationService,
      alertService,
      organization,
      previousState,
      organizationLevelValues,
      organizationTypeValues,
      isSaving,
      currentLanguage,
      organizations,
      v$,
      ...useDateFormat({ entityRef: organization }),
      t$,
    };
  },
  created(): void {},
  methods: {
    save(): void {
      this.isSaving = true;
      if (this.organization.id) {
        this.organizationService()
          .update(this.organization)
          .then(param => {
            this.isSaving = false;
            this.previousState();
            this.alertService.showInfo(this.t$('ocmmsApp.organization.updated', { param: param.id }));
          })
          .catch(error => {
            this.isSaving = false;
            this.alertService.showHttpError(error.response);
          });
      } else {
        this.organizationService()
          .create(this.organization)
          .then(param => {
            this.isSaving = false;
            this.previousState();
            this.alertService.showSuccess(this.t$('ocmmsApp.organization.created', { param: param.id }).toString());
          })
          .catch(error => {
            this.isSaving = false;
            this.alertService.showHttpError(error.response);
          });
      }
    },
  },
});
