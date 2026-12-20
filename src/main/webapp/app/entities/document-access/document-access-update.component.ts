import { type Ref, computed, defineComponent, inject, ref } from 'vue';
import { useI18n } from 'vue-i18n';
import { useRoute, useRouter } from 'vue-router';

import { useVuelidate } from '@vuelidate/core';

import DocumentService from '@/entities/document/document.service';
import OrganizationMemberService from '@/entities/organization-member/organization-member.service';
import { useAlertService } from '@/shared/alert/alert.service';
import { useDateFormat, useValidation } from '@/shared/composables';
import { DocumentAccess, type IDocumentAccess } from '@/shared/model/document-access.model';
import { type IDocument } from '@/shared/model/document.model';
import { AccessPermission } from '@/shared/model/enumerations/access-permission.model';
import { type IOrganizationMember } from '@/shared/model/organization-member.model';

import DocumentAccessService from './document-access.service';

export default defineComponent({
  name: 'DocumentAccessUpdate',
  setup() {
    const documentAccessService = inject('documentAccessService', () => new DocumentAccessService());
    const alertService = inject('alertService', () => useAlertService(), true);

    const documentAccess: Ref<IDocumentAccess> = ref(new DocumentAccess());

    const documentService = inject('documentService', () => new DocumentService());

    const documents: Ref<IDocument[]> = ref([]);

    const organizationMemberService = inject('organizationMemberService', () => new OrganizationMemberService());

    const organizationMembers: Ref<IOrganizationMember[]> = ref([]);
    const accessPermissionValues: Ref<string[]> = ref(Object.keys(AccessPermission));
    const isSaving = ref(false);
    const currentLanguage = inject('currentLanguage', () => computed(() => navigator.language ?? 'en'), true);

    const route = useRoute();
    const router = useRouter();

    const previousState = () => router.go(-1);

    const retrieveDocumentAccess = async documentAccessId => {
      try {
        const res = await documentAccessService().find(documentAccessId);
        res.grantedAt = new Date(res.grantedAt);
        res.createdDate = new Date(res.createdDate);
        res.lastModifiedDate = new Date(res.lastModifiedDate);
        documentAccess.value = res;
      } catch (error) {
        alertService.showHttpError(error.response);
      }
    };

    if (route.params?.documentAccessId) {
      retrieveDocumentAccess(route.params.documentAccessId);
    }

    const initRelationships = () => {
      documentService()
        .retrieve()
        .then(res => {
          documents.value = res.data;
        });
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
      permission: {
        required: validations.required(t$('entity.validation.required').toString()),
      },
      grantedAt: {
        required: validations.required(t$('entity.validation.required').toString()),
      },
      createdBy: {},
      createdDate: {},
      lastModifiedBy: {},
      lastModifiedDate: {},
      document: {
        required: validations.required(t$('entity.validation.required').toString()),
      },
      member: {
        required: validations.required(t$('entity.validation.required').toString()),
      },
      grantedBy: {},
    };
    const v$ = useVuelidate(validationRules, documentAccess as any);
    v$.value.$validate();

    return {
      documentAccessService,
      alertService,
      documentAccess,
      previousState,
      accessPermissionValues,
      isSaving,
      currentLanguage,
      documents,
      organizationMembers,
      v$,
      ...useDateFormat({ entityRef: documentAccess }),
      t$,
    };
  },
  created(): void {},
  methods: {
    save(): void {
      this.isSaving = true;
      if (this.documentAccess.id) {
        this.documentAccessService()
          .update(this.documentAccess)
          .then(param => {
            this.isSaving = false;
            this.previousState();
            this.alertService.showInfo(this.t$('ocmmsApp.documentAccess.updated', { param: param.id }));
          })
          .catch(error => {
            this.isSaving = false;
            this.alertService.showHttpError(error.response);
          });
      } else {
        this.documentAccessService()
          .create(this.documentAccess)
          .then(param => {
            this.isSaving = false;
            this.previousState();
            this.alertService.showSuccess(this.t$('ocmmsApp.documentAccess.created', { param: param.id }).toString());
          })
          .catch(error => {
            this.isSaving = false;
            this.alertService.showHttpError(error.response);
          });
      }
    },
  },
});
