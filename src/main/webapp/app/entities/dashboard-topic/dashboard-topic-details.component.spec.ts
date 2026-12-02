import { afterEach, beforeEach, describe, expect, it, vi } from 'vitest';
import { type RouteLocation } from 'vue-router';

import { type MountingOptions, shallowMount } from '@vue/test-utils';

import AlertService from '@/shared/alert/alert.service';

import DashboardTopicDetails from './dashboard-topic-details.vue';

type DashboardTopicDetailsComponentType = InstanceType<typeof DashboardTopicDetails>;

let route: Partial<RouteLocation>;
const routerGoMock = vi.fn();

vi.mock('vue-router', () => ({
  useRoute: () => route,
  useRouter: () => ({ go: routerGoMock }),
}));

const dashboardTopicSample = { id: 123 };

describe('Component Tests', () => {
  let alertService: AlertService;

  afterEach(() => {
    vi.resetAllMocks();
  });

  describe('DashboardTopic Management Detail Component', () => {
    let dashboardTopicServiceStub: any;
    let mountOptions: MountingOptions<DashboardTopicDetailsComponentType>['global'];

    beforeEach(() => {
      route = {};
      dashboardTopicServiceStub = {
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
          dashboardTopicService: () => dashboardTopicServiceStub,
        },
      };
    });

    describe('Navigate to details', () => {
      it('Should call load all on init', async () => {
        // GIVEN
        dashboardTopicServiceStub.find.mockResolvedValue(dashboardTopicSample);
        route = {
          params: {
            dashboardTopicId: `${123}`,
          },
        };
        const wrapper = shallowMount(DashboardTopicDetails, { global: mountOptions });
        const comp = wrapper.vm;
        // WHEN
        await comp.$nextTick();

        // THEN
        expect(comp.dashboardTopic).toMatchObject(dashboardTopicSample);
      });
    });

    describe('Previous state', () => {
      it('Should go previous state', async () => {
        dashboardTopicServiceStub.find.mockResolvedValue(dashboardTopicSample);
        const wrapper = shallowMount(DashboardTopicDetails, { global: mountOptions });
        const comp = wrapper.vm;
        await comp.$nextTick();

        comp.previousState();
        await comp.$nextTick();

        expect(routerGoMock).toHaveBeenCalledWith(-1);
      });
    });
  });
});
