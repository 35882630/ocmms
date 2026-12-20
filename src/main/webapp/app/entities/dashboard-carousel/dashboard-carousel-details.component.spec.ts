import { afterEach, beforeEach, describe, expect, it, vi } from 'vitest';
import { type RouteLocation } from 'vue-router';

import { type MountingOptions, shallowMount } from '@vue/test-utils';

import AlertService from '@/shared/alert/alert.service';

import DashboardCarouselDetails from './dashboard-carousel-details.vue';

type DashboardCarouselDetailsComponentType = InstanceType<typeof DashboardCarouselDetails>;

let route: Partial<RouteLocation>;
const routerGoMock = vi.fn();

vi.mock('vue-router', () => ({
  useRoute: () => route,
  useRouter: () => ({ go: routerGoMock }),
}));

const dashboardCarouselSample = { id: 123 };

describe('Component Tests', () => {
  let alertService: AlertService;

  afterEach(() => {
    vi.resetAllMocks();
  });

  describe('DashboardCarousel Management Detail Component', () => {
    let dashboardCarouselServiceStub: any;
    let mountOptions: MountingOptions<DashboardCarouselDetailsComponentType>['global'];

    beforeEach(() => {
      route = {};
      dashboardCarouselServiceStub = {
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
          dashboardCarouselService: () => dashboardCarouselServiceStub,
        },
      };
    });

    describe('Navigate to details', () => {
      it('Should call load all on init', async () => {
        // GIVEN
        dashboardCarouselServiceStub.find.mockResolvedValue(dashboardCarouselSample);
        route = {
          params: {
            dashboardCarouselId: `${123}`,
          },
        };
        const wrapper = shallowMount(DashboardCarouselDetails, { global: mountOptions });
        const comp = wrapper.vm;
        // WHEN
        await comp.$nextTick();

        // THEN
        expect(comp.dashboardCarousel).toMatchObject(dashboardCarouselSample);
      });
    });

    describe('Previous state', () => {
      it('Should go previous state', async () => {
        dashboardCarouselServiceStub.find.mockResolvedValue(dashboardCarouselSample);
        const wrapper = shallowMount(DashboardCarouselDetails, { global: mountOptions });
        const comp = wrapper.vm;
        await comp.$nextTick();

        comp.previousState();
        await comp.$nextTick();

        expect(routerGoMock).toHaveBeenCalledWith(-1);
      });
    });
  });
});
