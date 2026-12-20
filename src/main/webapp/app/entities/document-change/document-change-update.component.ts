import { type Ref, computed, defineComponent, inject, ref } from 'vue';
import { useI18n } from 'vue-i18n';
import { useRoute, useRouter } from 'vue-router';

import { useVuelidate } from '@vuelidate/core';

import DocumentService from '@/entities/document/document.service';
import DocumentVersionService from '@/entities/document-version/document-version.service';
import OrganizationMemberService from '@/entities/organization-member/organization-member.service';
import { useAlertService } from '@/shared/alert/alert.service';
import { useDateFormat, useValidation } from '@/shared/composables';
import useDataUtils from '@/shared/data/data-utils.service';
import { DocumentChange, type IDocumentChange } from '@/shared/model/document-change.model';
import { type IDocumentVersion } from '@/shared/model/document-version.model';
import { type IDocument } from '@/shared/model/document.model';
import { DocumentChangeType } from '@/shared/model/enumerations/document-change-type.model';
import { type IOrganizationMember } from '@/shared/model/organization-member.model';

import DocumentChangeService from './document-change.service';

export default defineComponent({
  name: 'DocumentChangeUpdate',
  setup() {
    const documentChangeService = inject('documentChangeService', () => new DocumentChangeService());
    const alertService = inject('alertService', () => useAlertService(), true);

    const documentChange: Ref<IDocumentChange> = ref(new DocumentChange());

    const documentService = inject('documentService', () => new DocumentService());

    const documents: Ref<IDocument[]> = ref([]);

    const documentVersionService = inject('documentVersionService', () => new DocumentVersionService());

    const documentVersions: Ref<IDocumentVersion[]> = ref([]);

    const organizationMemberService = inject('organizationMemberService', () => new OrganizationMemberService());

    const organizationMembers: Ref<IOrganizationMember[]> = ref([]);
    const documentChangeTypeValues: Ref<string[]> = ref(Object.keys(DocumentChangeType));
    const isSaving = ref(false);
    const currentLanguage = inject('currentLanguage', () => computed(() => navigator.language ?? 'en'), true);

    const route = useRoute();
    const router = useRouter();

    const previousState = () => router.go(-1);

    const retrieveDocumentChange = async documentChangeId => {
      try {
        const res = await documentChangeService().find(documentChangeId);
        res.changedAt = new Date(res.changedAt);
        res.createdDate = new Date(res.createdDate);
        res.lastModifiedDate = new Date(res.lastModifiedDate);
        documentChange.value = res;
      } catch (error) {
        alertService.showHttpError(error.response);
      }
    };

    if (route.params?.documentChangeId) {
      retrieveDocumentChange(route.params.documentChangeId);
    }

    const initRelationships = () => {
      documentService()
        .retrieve()
        .then(res => {
          documents.value = res.data;
        });
      documentVersionService()
        .retrieve()
        .then(res => {
          documentVersions.value = res.data;
        });
      organizationMemberService()
        .retrieve()
        .then(res => {
          organizationMembers.value = res.data;
        });
    };

    initRelationships();

    const dataUtils = useDataUtils();

    const { t: t$ } = useI18n();
    const validations = useValidation();
    const validationRules = {
      changeType: {
        required: validations.required(t$('entity.validation.required').toString()),
      },
      changedAt: {
        required: validations.required(t$('entity.validation.required').toString()),
      },
      summary: {
        required: validations.required(t$('entity.validation.required').toString()),
      },
      changedFields: {},
      previousTitle: {},
      currentTitle: {},
      previousParentCode: {},
      currentParentCode: {},
      previousVersionNumber: {},
      currentVersionNumber: {},
      previousContentHash: {},
      currentContentHash: {},
      beforeMetadata: {},
      afterMetadata: {},
      createdBy: {},
      createdDate: {},
      lastModifiedBy: {},
      lastModifiedDate: {},
      document: {
        required: validations.required(t$('entity.validation.required').toString()),
      },
      documentVersion: {},
      changedBy: {
        required: validations.required(t$('entity.validation.required').toString()),
      },
    };
    const v$ = useVuelidate(validationRules, documentChange as any);
    v$.value.$validate();

    return {
      documentChangeService,
      alertService,
      documentChange,
      previousState,
      documentChangeTypeValues,
      isSaving,
      currentLanguage,
      documents,
      documentVersions,
      organizationMembers,
      ...dataUtils,
      v$,
      ...useDateFormat({ entityRef: documentChange }),
      t$,
    };
  },
  created(): void {},
  methods: {
    save(): void {
      this.isSaving = true;
      if (this.documentChange.id) {
        this.documentChangeService()
          .update(this.documentChange)
          .then(param => {
            this.isSaving = false;
            this.previousState();
            this.alertService.showInfo(this.t$('ocmmsApp.documentChange.updated', { param: param.id }));
          })
          .catch(error => {
            this.isSaving = false;
            this.alertService.showHttpError(error.response);
          });
      } else {
        this.documentChangeService()
          .create(this.documentChange)
          .then(param => {
            this.isSaving = false;
            this.previousState();
            this.alertService.showSuccess(this.t$('ocmmsApp.documentChange.created', { param: param.id }).toString());
          })
          .catch(error => {
            this.isSaving = false;
            this.alertService.showHttpError(error.response);
          });
      }
    },
  },
});
