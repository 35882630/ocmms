import { type Ref, computed, defineComponent, inject, ref } from 'vue';
import { useI18n } from 'vue-i18n';
import { useRoute, useRouter } from 'vue-router';

import { useVuelidate } from '@vuelidate/core';

import OrganizationMemberService from '@/entities/organization-member/organization-member.service';
import WorkPermitService from '@/entities/work-permit/work-permit.service';
import { useAlertService } from '@/shared/alert/alert.service';
import { useDateFormat, useValidation } from '@/shared/composables';
import { Document, type IDocument } from '@/shared/model/document.model';
import { DocumentNodeType } from '@/shared/model/enumerations/document-node-type.model';
import { DocumentStatus } from '@/shared/model/enumerations/document-status.model';
import { type IOrganizationMember } from '@/shared/model/organization-member.model';
import { type IWorkPermit } from '@/shared/model/work-permit.model';

import DocumentService from './document.service';

export default defineComponent({
  name: 'DocumentUpdate',
  setup() {
    const documentService = inject('documentService', () => new DocumentService());
    const alertService = inject('alertService', () => useAlertService(), true);

    const document: Ref<IDocument> = ref(new Document());

    const documents: Ref<IDocument[]> = ref([]);

    const organizationMemberService = inject('organizationMemberService', () => new OrganizationMemberService());

    const organizationMembers: Ref<IOrganizationMember[]> = ref([]);

    const workPermitService = inject('workPermitService', () => new WorkPermitService());

    const workPermits: Ref<IWorkPermit[]> = ref([]);
    const documentStatusValues: Ref<string[]> = ref(Object.keys(DocumentStatus));
    const documentNodeTypeValues: Ref<string[]> = ref(Object.keys(DocumentNodeType));
    const isSaving = ref(false);
    const currentLanguage = inject('currentLanguage', () => computed(() => navigator.language ?? 'en'), true);

    const route = useRoute();
    const router = useRouter();

    const previousState = () => router.go(-1);

    const retrieveDocument = async documentId => {
      try {
        const res = await documentService().find(documentId);
        res.createdDate = new Date(res.createdDate);
        res.lastModifiedDate = new Date(res.lastModifiedDate);
        document.value = res;
      } catch (error) {
        alertService.showHttpError(error.response);
      }
    };

    if (route.params?.documentId) {
      retrieveDocument(route.params.documentId);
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
      workPermitService()
        .retrieve()
        .then(res => {
          workPermits.value = res.data;
        });
    };

    initRelationships();

    const { t: t$ } = useI18n();
    const validations = useValidation();
    const validationRules = {
      documentCode: {
        required: validations.required(t$('entity.validation.required').toString()),
      },
      title: {
        required: validations.required(t$('entity.validation.required').toString()),
      },
      description: {},
      category: {},
      status: {
        required: validations.required(t$('entity.validation.required').toString()),
      },
      nodeType: {
        required: validations.required(t$('entity.validation.required').toString()),
      },
      sortOrder: {
        required: validations.required(t$('entity.validation.required').toString()),
        integer: validations.integer(t$('entity.validation.number').toString()),
      },
      currentVersion: {
        required: validations.required(t$('entity.validation.required').toString()),
        integer: validations.integer(t$('entity.validation.number').toString()),
      },
      createdBy: {},
      createdDate: {},
      lastModifiedBy: {},
      lastModifiedDate: {},
      parent: {},
      owner: {
        required: validations.required(t$('entity.validation.required').toString()),
      },
      childrens: {},
      workPermits: {},
    };
    const v$ = useVuelidate(validationRules, document as any);
    v$.value.$validate();

    return {
      documentService,
      alertService,
      document,
      previousState,
      documentStatusValues,
      documentNodeTypeValues,
      isSaving,
      currentLanguage,
      documents,
      organizationMembers,
      workPermits,
      v$,
      ...useDateFormat({ entityRef: document }),
      t$,
    };
  },
  created(): void {
    this.document.workPermits = [];
  },
  methods: {
    save(): void {
      this.isSaving = true;
      if (this.document.id) {
        this.documentService()
          .update(this.document)
          .then(param => {
            this.isSaving = false;
            this.previousState();
            this.alertService.showInfo(this.t$('ocmmsApp.document.updated', { param: param.id }));
          })
          .catch(error => {
            this.isSaving = false;
            this.alertService.showHttpError(error.response);
          });
      } else {
        this.documentService()
          .create(this.document)
          .then(param => {
            this.isSaving = false;
            this.previousState();
            this.alertService.showSuccess(this.t$('ocmmsApp.document.created', { param: param.id }).toString());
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
