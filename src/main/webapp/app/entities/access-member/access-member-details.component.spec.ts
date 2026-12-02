import { afterEach, beforeEach, describe, expect, it, vi } from 'vitest';
import { type RouteLocation } from 'vue-router';

import { type MountingOptions, shallowMount } from '@vue/test-utils';

import AlertService from '@/shared/alert/alert.service';

import AccessMemberDetails from './access-member-details.vue';

type AccessMemberDetailsComponentType = InstanceType<typeof AccessMemberDetails>;

let route: Partial<RouteLocation>;
const routerGoMock = vi.fn();

vi.mock('vue-router', () => ({
  useRoute: () => route,
  useRouter: () => ({ go: routerGoMock }),
}));

const accessMemberSample = { id: 123 };

describe('Component Tests', () => {
  let alertService: AlertService;

  afterEach(() => {
    vi.resetAllMocks();
  });

  describe('AccessMember Management Detail Component', () => {
    let accessMemberServiceStub: any;
    let mountOptions: MountingOptions<AccessMemberDetailsComponentType>['global'];

    beforeEach(() => {
      route = {};
      accessMemberServiceStub = {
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
          accessMemberService: () => accessMemberServiceStub,
        },
      };
    });

    describe('Navigate to details', () => {
      it('Should call load all on init', async () => {
        // GIVEN
        accessMemberServiceStub.find.mockResolvedValue(accessMemberSample);
        route = {
          params: {
            accessMemberId: `${123}`,
          },
        };
        const wrapper = shallowMount(AccessMemberDetails, { global: mountOptions });
        const comp = wrapper.vm;
        // WHEN
        await comp.$nextTick();

        // THEN
        expect(comp.accessMember).toMatchObject(accessMemberSample);
      });
    });

    describe('Previous state', () => {
      it('Should go previous state', async () => {
        accessMemberServiceStub.find.mockResolvedValue(accessMemberSample);
        const wrapper = shallowMount(AccessMemberDetails, { global: mountOptions });
        const comp = wrapper.vm;
        await comp.$nextTick();

        comp.previousState();
        await comp.$nextTick();

        expect(routerGoMock).toHaveBeenCalledWith(-1);
      });
    });
  });
});
