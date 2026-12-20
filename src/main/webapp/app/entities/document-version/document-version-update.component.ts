import { type Ref, computed, defineComponent, inject, ref } from 'vue';
import { useI18n } from 'vue-i18n';
import { useRoute, useRouter } from 'vue-router';

import { useVuelidate } from '@vuelidate/core';

import DocumentService from '@/entities/document/document.service';
import OrganizationMemberService from '@/entities/organization-member/organization-member.service';
import { useAlertService } from '@/shared/alert/alert.service';
import { useDateFormat, useValidation } from '@/shared/composables';
import { DocumentVersion, type IDocumentVersion } from '@/shared/model/document-version.model';
import { type IDocument } from '@/shared/model/document.model';
import { DocumentVersionChangeType } from '@/shared/model/enumerations/document-version-change-type.model';
import { type IOrganizationMember } from '@/shared/model/organization-member.model';

import DocumentVersionService from './document-version.service';

export default defineComponent({
  name: 'DocumentVersionUpdate',
  setup() {
    const documentVersionService = inject('documentVersionService', () => new DocumentVersionService());
    const alertService = inject('alertService', () => useAlertService(), true);

    const documentVersion: Ref<IDocumentVersion> = ref(new DocumentVersion());

    const documentService = inject('documentService', () => new DocumentService());

    const documents: Ref<IDocument[]> = ref([]);

    const organizationMemberService = inject('organizationMemberService', () => new OrganizationMemberService());

    const organizationMembers: Ref<IOrganizationMember[]> = ref([]);
    const documentVersionChangeTypeValues: Ref<string[]> = ref(Object.keys(DocumentVersionChangeType));
    const isSaving = ref(false);
    const currentLanguage = inject('currentLanguage', () => computed(() => navigator.language ?? 'en'), true);

    const route = useRoute();
    const router = useRouter();

    const previousState = () => router.go(-1);

    const retrieveDocumentVersion = async documentVersionId => {
      try {
        const res = await documentVersionService().find(documentVersionId);
        res.createdAt = new Date(res.createdAt);
        res.createdDate = new Date(res.createdDate);
        res.lastModifiedDate = new Date(res.lastModifiedDate);
        documentVersion.value = res;
      } catch (error) {
        alertService.showHttpError(error.response);
      }
    };

    if (route.params?.documentVersionId) {
      retrieveDocumentVersion(route.params.documentVersionId);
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
      versionNumber: {
        required: validations.required(t$('entity.validation.required').toString()),
        integer: validations.integer(t$('entity.validation.number').toString()),
      },
      versionLabel: {},
      changeType: {
        required: validations.required(t$('entity.validation.required').toString()),
      },
      previousVersionNumber: {},
      originalFileName: {
        required: validations.required(t$('entity.validation.required').toString()),
      },
      storageKey: {
        required: validations.required(t$('entity.validation.required').toString()),
      },
      contentType: {
        required: validations.required(t$('entity.validation.required').toString()),
      },
      sizeBytes: {
        required: validations.required(t$('entity.validation.required').toString()),
        integer: validations.integer(t$('entity.validation.number').toString()),
      },
      sha256: {
        required: validations.required(t$('entity.validation.required').toString()),
      },
      changeSummary: {},
      createdAt: {
        required: validations.required(t$('entity.validation.required').toString()),
      },
      createdBy: {},
      createdDate: {},
      lastModifiedBy: {},
      lastModifiedDate: {},
      document: {
        required: validations.required(t$('entity.validation.required').toString()),
      },
      uploadedBy: {
        required: validations.required(t$('entity.validation.required').toString()),
      },
    };
    const v$ = useVuelidate(validationRules, documentVersion as any);
    v$.value.$validate();

    return {
      documentVersionService,
      alertService,
      documentVersion,
      previousState,
      documentVersionChangeTypeValues,
      isSaving,
      currentLanguage,
      documents,
      organizationMembers,
      v$,
      ...useDateFormat({ entityRef: documentVersion }),
      t$,
    };
  },
  created(): void {},
  methods: {
    save(): void {
      this.isSaving = true;
      if (this.documentVersion.id) {
        this.documentVersionService()
          .update(this.documentVersion)
          .then(param => {
            this.isSaving = false;
            this.previousState();
            this.alertService.showInfo(this.t$('ocmmsApp.documentVersion.updated', { param: param.id }));
          })
          .catch(error => {
            this.isSaving = false;
            this.alertService.showHttpError(error.response);
          });
      } else {
        this.documentVersionService()
          .create(this.documentVersion)
          .then(param => {
            this.isSaving = false;
            this.previousState();
            this.alertService.showSuccess(this.t$('ocmmsApp.documentVersion.created', { param: param.id }).toString());
          })
          .catch(error => {
            this.isSaving = false;
            this.alertService.showHttpError(error.response);
          });
      }
    },
  },
});
