import { type Ref, computed, defineComponent, inject, ref } from 'vue';
import { useI18n } from 'vue-i18n';
import { useRoute, useRouter } from 'vue-router';

import { useVuelidate } from '@vuelidate/core';

import { useAlertService } from '@/shared/alert/alert.service';
import { useDateFormat, useValidation } from '@/shared/composables';
import { type IMaterialStockDocument, MaterialStockDocument } from '@/shared/model/material-stock-document.model';

import MaterialStockDocumentService from './material-stock-document.service';

export default defineComponent({
  name: 'MaterialStockDocumentUpdate',
  setup() {
    const materialStockDocumentService = inject('materialStockDocumentService', () => new MaterialStockDocumentService());
    const alertService = inject('alertService', () => useAlertService(), true);

    const materialStockDocument: Ref<IMaterialStockDocument> = ref(new MaterialStockDocument());

    const materialStockDocuments: Ref<IMaterialStockDocument[]> = ref([]);
    const isSaving = ref(false);
    const currentLanguage = inject('currentLanguage', () => computed(() => navigator.language ?? 'en'), true);

    const route = useRoute();
    const router = useRouter();

    const previousState = () => router.go(-1);

    const retrieveMaterialStockDocument = async materialStockDocumentId => {
      try {
        const res = await materialStockDocumentService().find(materialStockDocumentId);
        res.createdDate = new Date(res.createdDate);
        res.lastModifiedDate = new Date(res.lastModifiedDate);
        materialStockDocument.value = res;
      } catch (error) {
        alertService.showHttpError(error.response);
      }
    };

    if (route.params?.materialStockDocumentId) {
      retrieveMaterialStockDocument(route.params.materialStockDocumentId);
    }

    const initRelationships = () => {
      materialStockDocumentService()
        .retrieve()
        .then(res => {
          materialStockDocuments.value = res.data;
        });
    };

    initRelationships();

    const { t: t$ } = useI18n();
    const validations = useValidation();
    const validationRules = {
      kind: {
        required: validations.required(t$('entity.validation.required').toString()),
      },
      status: {
        required: validations.required(t$('entity.validation.required').toString()),
      },
      createdBy: {},
      createdDate: {},
      lastModifiedBy: {},
      lastModifiedDate: {},
      originalDocument: {},
      materialStockDocument: {},
    };
    const v$ = useVuelidate(validationRules, materialStockDocument as any);
    v$.value.$validate();

    return {
      materialStockDocumentService,
      alertService,
      materialStockDocument,
      previousState,
      isSaving,
      currentLanguage,
      materialStockDocuments,
      v$,
      ...useDateFormat({ entityRef: materialStockDocument }),
      t$,
    };
  },
  created(): void {},
  methods: {
    save(): void {
      this.isSaving = true;
      if (this.materialStockDocument.id) {
        this.materialStockDocumentService()
          .update(this.materialStockDocument)
          .then(param => {
            this.isSaving = false;
            this.previousState();
            this.alertService.showInfo(this.t$('ocmmsApp.materialStockDocument.updated', { param: param.id }));
          })
          .catch(error => {
            this.isSaving = false;
            this.alertService.showHttpError(error.response);
          });
      } else {
        this.materialStockDocumentService()
          .create(this.materialStockDocument)
          .then(param => {
            this.isSaving = false;
            this.previousState();
            this.alertService.showSuccess(this.t$('ocmmsApp.materialStockDocument.created', { param: param.id }).toString());
          })
          .catch(error => {
            this.isSaving = false;
            this.alertService.showHttpError(error.response);
          });
      }
    },
  },
});
