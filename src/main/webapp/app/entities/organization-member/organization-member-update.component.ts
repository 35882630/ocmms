import { type Ref, computed, defineComponent, inject, ref } from 'vue';
import { useI18n } from 'vue-i18n';
import { useRoute, useRouter } from 'vue-router';

import { useVuelidate } from '@vuelidate/core';

import OrganizationService from '@/entities/organization/organization.service';
import UserService from '@/entities/user/user.service';
import { useAlertService } from '@/shared/alert/alert.service';
import { useDateFormat, useValidation } from '@/shared/composables';
import { MemberType } from '@/shared/model/enumerations/member-type.model';
import { type IOrganizationMember, OrganizationMember } from '@/shared/model/organization-member.model';
import { type IOrganization } from '@/shared/model/organization.model';

import OrganizationMemberService from './organization-member.service';

export default defineComponent({
  name: 'OrganizationMemberUpdate',
  setup() {
    const organizationMemberService = inject('organizationMemberService', () => new OrganizationMemberService());
    const alertService = inject('alertService', () => useAlertService(), true);

    const organizationMember: Ref<IOrganizationMember> = ref(new OrganizationMember());
    const userService = inject('userService', () => new UserService());
    const users: Ref<Array<any>> = ref([]);

    const organizationService = inject('organizationService', () => new OrganizationService());

    const organizations: Ref<IOrganization[]> = ref([]);
    const memberTypeValues: Ref<string[]> = ref(Object.keys(MemberType));
    const isSaving = ref(false);
    const currentLanguage = inject('currentLanguage', () => computed(() => navigator.language ?? 'en'), true);

    const route = useRoute();
    const router = useRouter();

    const previousState = () => router.go(-1);

    const retrieveOrganizationMember = async organizationMemberId => {
      try {
        const res = await organizationMemberService().find(organizationMemberId);
        res.enrollmentDate = new Date(res.enrollmentDate);
        res.resignationDate = new Date(res.resignationDate);
        res.createdDate = new Date(res.createdDate);
        res.lastModifiedDate = new Date(res.lastModifiedDate);
        organizationMember.value = res;
      } catch (error) {
        alertService.showHttpError(error.response);
      }
    };

    if (route.params?.organizationMemberId) {
      retrieveOrganizationMember(route.params.organizationMemberId);
    }

    const initRelationships = () => {
      userService()
        .retrieve()
        .then(res => {
          users.value = res.data;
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
      personId: {},
      department: {},
      fullName: {},
      phone: {},
      enrollmentDate: {},
      resignationDate: {},
      memo: {},
      memberType: {},
      createdBy: {},
      createdDate: {},
      lastModifiedBy: {},
      lastModifiedDate: {},
      user: {},
      organization: {},
    };
    const v$ = useVuelidate(validationRules, organizationMember as any);
    v$.value.$validate();

    return {
      organizationMemberService,
      alertService,
      organizationMember,
      previousState,
      memberTypeValues,
      isSaving,
      currentLanguage,
      users,
      organizations,
      v$,
      ...useDateFormat({ entityRef: organizationMember }),
      t$,
    };
  },
  created(): void {},
  methods: {
    save(): void {
      this.isSaving = true;
      if (this.organizationMember.id) {
        this.organizationMemberService()
          .update(this.organizationMember)
          .then(param => {
            this.isSaving = false;
            this.previousState();
            this.alertService.showInfo(this.t$('ocmmsApp.organizationMember.updated', { param: param.id }));
          })
          .catch(error => {
            this.isSaving = false;
            this.alertService.showHttpError(error.response);
          });
      } else {
        this.organizationMemberService()
          .create(this.organizationMember)
          .then(param => {
            this.isSaving = false;
            this.previousState();
            this.alertService.showSuccess(this.t$('ocmmsApp.organizationMember.created', { param: param.id }).toString());
          })
          .catch(error => {
            this.isSaving = false;
            this.alertService.showHttpError(error.response);
          });
      }
    },
  },
});
