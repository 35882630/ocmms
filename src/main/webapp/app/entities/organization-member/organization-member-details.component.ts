import { type Ref, defineComponent, inject, ref } from 'vue';
import { useI18n } from 'vue-i18n';
import { useRoute, useRouter } from 'vue-router';

import { useAlertService } from '@/shared/alert/alert.service';
import { useDateFormat } from '@/shared/composables';
import { type IOrganizationMember } from '@/shared/model/organization-member.model';

import OrganizationMemberService from './organization-member.service';

export default defineComponent({
  name: 'OrganizationMemberDetails',
  setup() {
    const dateFormat = useDateFormat();
    const organizationMemberService = inject('organizationMemberService', () => new OrganizationMemberService());
    const alertService = inject('alertService', () => useAlertService(), true);

    const route = useRoute();
    const router = useRouter();

    const previousState = () => router.go(-1);
    const organizationMember: Ref<IOrganizationMember> = ref({});

    const retrieveOrganizationMember = async organizationMemberId => {
      try {
        const res = await organizationMemberService().find(organizationMemberId);
        organizationMember.value = res;
      } catch (error) {
        alertService.showHttpError(error.response);
      }
    };

    if (route.params?.organizationMemberId) {
      retrieveOrganizationMember(route.params.organizationMemberId);
    }

    return {
      ...dateFormat,
      organizationMember,

      previousState,
      t$: useI18n().t,
    };
  },
});
