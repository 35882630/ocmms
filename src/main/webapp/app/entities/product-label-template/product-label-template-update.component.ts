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
import { type IProductLabelTemplate, ProductLabelTemplate } from '@/shared/model/product-label-template.model';

import ProductLabelTemplateService from './product-label-template.service';

export default defineComponent({
  name: 'ProductLabelTemplateUpdate',
  setup() {
    const productLabelTemplateService = inject('productLabelTemplateService', () => new ProductLabelTemplateService());
    const alertService = inject('alertService', () => useAlertService(), true);

    const productLabelTemplate: Ref<IProductLabelTemplate> = ref(new ProductLabelTemplate());

    const organizationMemberService = inject('organizationMemberService', () => new OrganizationMemberService());

    const organizationMembers: Ref<IOrganizationMember[]> = ref([]);

    const organizationService = inject('organizationService', () => new OrganizationService());

    const organizations: Ref<IOrganization[]> = ref([]);
    const isSaving = ref(false);
    const currentLanguage = inject('currentLanguage', () => computed(() => navigator.language ?? 'en'), true);

    const route = useRoute();
    const router = useRouter();

    const previousState = () => router.go(-1);

    const retrieveProductLabelTemplate = async productLabelTemplateId => {
      try {
        const res = await productLabelTemplateService().find(productLabelTemplateId);
        res.createdDate = new Date(res.createdDate);
        res.lastModifiedDate = new Date(res.lastModifiedDate);
        productLabelTemplate.value = res;
      } catch (error) {
        alertService.showHttpError(error.response);
      }
    };

    if (route.params?.productLabelTemplateId) {
      retrieveProductLabelTemplate(route.params.productLabelTemplateId);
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
      labelTextFirstLine: {},
      labelTextSecondLine: {},
      labelBarcodeText: {},
      labelDesc: {},
      code: {},
      memo: {},
      createdBy: {},
      createdDate: {},
      lastModifiedBy: {},
      lastModifiedDate: {},
      developedBy: {},
      approvedBy: {},
      organization: {},
    };
    const v$ = useVuelidate(validationRules, productLabelTemplate as any);
    v$.value.$validate();

    return {
      productLabelTemplateService,
      alertService,
      productLabelTemplate,
      previousState,
      isSaving,
      currentLanguage,
      organizationMembers,
      organizations,
      v$,
      ...useDateFormat({ entityRef: productLabelTemplate }),
      t$,
    };
  },
  created(): void {},
  methods: {
    save(): void {
      this.isSaving = true;
      if (this.productLabelTemplate.id) {
        this.productLabelTemplateService()
          .update(this.productLabelTemplate)
          .then(param => {
            this.isSaving = false;
            this.previousState();
            this.alertService.showInfo(this.t$('ocmmsApp.productLabelTemplate.updated', { param: param.id }));
          })
          .catch(error => {
            this.isSaving = false;
            this.alertService.showHttpError(error.response);
          });
      } else {
        this.productLabelTemplateService()
          .create(this.productLabelTemplate)
          .then(param => {
            this.isSaving = false;
            this.previousState();
            this.alertService.showSuccess(this.t$('ocmmsApp.productLabelTemplate.created', { param: param.id }).toString());
          })
          .catch(error => {
            this.isSaving = false;
            this.alertService.showHttpError(error.response);
          });
      }
    },
  },
});
