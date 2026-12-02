import { afterEach, beforeEach, describe, expect, it, vi } from 'vitest';
import { type RouteLocation } from 'vue-router';

import { type MountingOptions, shallowMount } from '@vue/test-utils';

import AlertService from '@/shared/alert/alert.service';

import OrganizationMemberDetails from './organization-member-details.vue';

type OrganizationMemberDetailsComponentType = InstanceType<typeof OrganizationMemberDetails>;

let route: Partial<RouteLocation>;
const routerGoMock = vi.fn();

vi.mock('vue-router', () => ({
  useRoute: () => route,
  useRouter: () => ({ go: routerGoMock }),
}));

const organizationMemberSample = { id: 123 };

describe('Component Tests', () => {
  let alertService: AlertService;

  afterEach(() => {
    vi.resetAllMocks();
  });

  describe('OrganizationMember Management Detail Component', () => {
    let organizationMemberServiceStub: any;
    let mountOptions: MountingOptions<OrganizationMemberDetailsComponentType>['global'];

    beforeEach(() => {
      route = {};
      organizationMemberServiceStub = {
        find: vi.fn(),
      };

      alertService = new AlertService({
        i18n: { t: vi.fn() } as any,
        toast: {
          create: vi.fn(),
        } as any,
      });

      mountOptions = {
        stubs: {
          'font-awesome-icon': true,
          'router-link': true,
        },
        provide: {
          alertService,
          organizationMemberService: () => organizationMemberServiceStub,
        },
      };
    });

    describe('Navigate to details', () => {
      it('Should call load all on init', async () => {
        // GIVEN
        organizationMemberServiceStub.find.mockResolvedValue(organizationMemberSample);
        route = {
          params: {
            organizationMemberId: `${123}`,
          },
        };
        const wrapper = shallowMount(OrganizationMemberDetails, { global: mountOptions });
        const comp = wrapper.vm;
        // WHEN
        await comp.$nextTick();

        // THEN
        expect(comp.organizationMember).toMatchObject(organizationMemberSample);
      });
    });

    describe('Previous state', () => {
      it('Should go previous state', async () => {
        organizationMemberServiceStub.find.mockResolvedValue(organizationMemberSample);
        const wrapper = shallowMount(OrganizationMemberDetails, { global: mountOptions });
        const comp = wrapper.vm;
        await comp.$nextTick();

        comp.previousState();
        await comp.$nextTick();

        expect(routerGoMock).toHaveBeenCalledWith(-1);
      });
    });
  });
});
