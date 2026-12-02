import { type Ref, defineComponent, inject, ref } from 'vue';
import { useI18n } from 'vue-i18n';
import { useRoute, useRouter } from 'vue-router';

import { useAlertService } from '@/shared/alert/alert.service';
import { type IOrganization } from '@/shared/model/organization.model';

import OrganizationService from './organization.service';

export default defineComponent({
  name: 'OrganizationDetails',
  setup() {
    const organizationService = inject('organizationService', () => new OrganizationService());
    const alertService = inject('alertService', () => useAlertService(), true);

    const route = useRoute();
    const router = useRouter();

    const previousState = () => router.go(-1);
    const organization: Ref<IOrganization> = ref({});

    const retrieveOrganization = async organizationId => {
      try {
        const res = await organizationService().find(organizationId);
        organization.value = res;
      } catch (error) {
        alertService.showHttpError(error.response);
      }
    };

    if (route.params?.organizationId) {
      retrieveOrganization(route.params.organizationId);
    }

    return {
      organization,

      previousState,
      t$: useI18n().t,
    };
  },
});
