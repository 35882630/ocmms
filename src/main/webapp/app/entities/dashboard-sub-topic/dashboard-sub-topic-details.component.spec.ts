import { afterEach, beforeEach, describe, expect, it, vi } from 'vitest';
import { type RouteLocation } from 'vue-router';

import { type MountingOptions, shallowMount } from '@vue/test-utils';

import AlertService from '@/shared/alert/alert.service';

import DashboardSubTopicDetails from './dashboard-sub-topic-details.vue';

type DashboardSubTopicDetailsComponentType = InstanceType<typeof DashboardSubTopicDetails>;

let route: Partial<RouteLocation>;
const routerGoMock = vi.fn();

vi.mock('vue-router', () => ({
  useRoute: () => route,
  useRouter: () => ({ go: routerGoMock }),
}));

const dashboardSubTopicSample = { id: 123 };

describe('Component Tests', () => {
  let alertService: AlertService;

  afterEach(() => {
    vi.resetAllMocks();
  });

  describe('DashboardSubTopic Management Detail Component', () => {
    let dashboardSubTopicServiceStub: any;
    let mountOptions: MountingOptions<DashboardSubTopicDetailsComponentType>['global'];

    beforeEach(() => {
      route = {};
      dashboardSubTopicServiceStub = {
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
          dashboardSubTopicService: () => dashboardSubTopicServiceStub,
        },
      };
    });

    describe('Navigate to details', () => {
      it('Should call load all on init', async () => {
        // GIVEN
        dashboardSubTopicServiceStub.find.mockResolvedValue(dashboardSubTopicSample);
        route = {
          params: {
            dashboardSubTopicId: `${123}`,
          },
        };
        const wrapper = shallowMount(DashboardSubTopicDetails, { global: mountOptions });
        const comp = wrapper.vm;
        // WHEN
        await comp.$nextTick();

        // THEN
        expect(comp.dashboardSubTopic).toMatchObject(dashboardSubTopicSample);
      });
    });

    describe('Previous state', () => {
      it('Should go previous state', async () => {
        dashboardSubTopicServiceStub.find.mockResolvedValue(dashboardSubTopicSample);
        const wrapper = shallowMount(DashboardSubTopicDetails, { global: mountOptions });
        const comp = wrapper.vm;
        await comp.$nextTick();

        comp.previousState();
        await comp.$nextTick();

        expect(routerGoMock).toHaveBeenCalledWith(-1);
      });
    });
  });
});
