import { type Ref, defineComponent, inject, ref } from 'vue';
import { useI18n } from 'vue-i18n';
import { useRoute, useRouter } from 'vue-router';

import { useAlertService } from '@/shared/alert/alert.service';
import { useDateFormat } from '@/shared/composables';
import { type IAccessMember } from '@/shared/model/access-member.model';

import AccessMemberService from './access-member.service';

export default defineComponent({
  name: 'AccessMemberDetails',
  setup() {
    const dateFormat = useDateFormat();
    const accessMemberService = inject('accessMemberService', () => new AccessMemberService());
    const alertService = inject('alertService', () => useAlertService(), true);

    const route = useRoute();
    const router = useRouter();

    const previousState = () => router.go(-1);
    const accessMember: Ref<IAccessMember> = ref({});

    const retrieveAccessMember = async accessMemberId => {
      try {
        const res = await accessMemberService().find(accessMemberId);
        accessMember.value = res;
      } catch (error) {
        alertService.showHttpError(error.response);
      }
    };

    if (route.params?.accessMemberId) {
      retrieveAccessMember(route.params.accessMemberId);
    }

    return {
      ...dateFormat,
      accessMember,

      previousState,
      t$: useI18n().t,
    };
  },
});
