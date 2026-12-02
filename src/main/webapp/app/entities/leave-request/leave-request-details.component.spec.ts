import { afterEach, beforeEach, describe, expect, it, vi } from 'vitest';
import { type RouteLocation } from 'vue-router';

import { type MountingOptions, shallowMount } from '@vue/test-utils';

import AlertService from '@/shared/alert/alert.service';

import LeaveRequestDetails from './leave-request-details.vue';

type LeaveRequestDetailsComponentType = InstanceType<typeof LeaveRequestDetails>;

let route: Partial<RouteLocation>;
const routerGoMock = vi.fn();

vi.mock('vue-router', () => ({
  useRoute: () => route,
  useRouter: () => ({ go: routerGoMock }),
}));

const leaveRequestSample = { id: 123 };

describe('Component Tests', () => {
  let alertService: AlertService;

  afterEach(() => {
    vi.resetAllMocks();
  });

  describe('LeaveRequest Management Detail Component', () => {
    let leaveRequestServiceStub: any;
    let mountOptions: MountingOptions<LeaveRequestDetailsComponentType>['global'];

    beforeEach(() => {
      route = {};
      leaveRequestServiceStub = {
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
          leaveRequestService: () => leaveRequestServiceStub,
        },
      };
    });

    describe('Navigate to details', () => {
      it('Should call load all on init', async () => {
        // GIVEN
        leaveRequestServiceStub.find.mockResolvedValue(leaveRequestSample);
        route = {
          params: {
            leaveRequestId: `${123}`,
          },
        };
        const wrapper = shallowMount(LeaveRequestDetails, { global: mountOptions });
        const comp = wrapper.vm;
        // WHEN
        await comp.$nextTick();

        // THEN
        expect(comp.leaveRequest).toMatchObject(leaveRequestSample);
      });
    });

    describe('Previous state', () => {
      it('Should go previous state', async () => {
        leaveRequestServiceStub.find.mockResolvedValue(leaveRequestSample);
        const wrapper = shallowMount(LeaveRequestDetails, { global: mountOptions });
        const comp = wrapper.vm;
        await comp.$nextTick();

        comp.previousState();
        await comp.$nextTick();

        expect(routerGoMock).toHaveBeenCalledWith(-1);
      });
    });
  });
});
