import { afterEach, beforeEach, describe, expect, it, vi } from 'vitest';
import { type RouteLocation } from 'vue-router';

import { type MountingOptions, shallowMount } from '@vue/test-utils';

import AlertService from '@/shared/alert/alert.service';

import DashboardPeriodTypeDetails from './dashboard-period-type-details.vue';

type DashboardPeriodTypeDetailsComponentType = InstanceType<typeof DashboardPeriodTypeDetails>;

let route: Partial<RouteLocation>;
const routerGoMock = vi.fn();

vi.mock('vue-router', () => ({
  useRoute: () => route,
  useRouter: () => ({ go: routerGoMock }),
}));

const dashboardPeriodTypeSample = { id: 123 };

describe('Component Tests', () => {
  let alertService: AlertService;

  afterEach(() => {
    vi.resetAllMocks();
  });

  describe('DashboardPeriodType Management Detail Component', () => {
    let dashboardPeriodTypeServiceStub: any;
    let mountOptions: MountingOptions<DashboardPeriodTypeDetailsComponentType>['global'];

    beforeEach(() => {
      route = {};
      dashboardPeriodTypeServiceStub = {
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
          dashboardPeriodTypeService: () => dashboardPeriodTypeServiceStub,
        },
      };
    });

    describe('Navigate to details', () => {
      it('Should call load all on init', async () => {
        // GIVEN
        dashboardPeriodTypeServiceStub.find.mockResolvedValue(dashboardPeriodTypeSample);
        route = {
          params: {
            dashboardPeriodTypeId: `${123}`,
          },
        };
        const wrapper = shallowMount(DashboardPeriodTypeDetails, { global: mountOptions });
        const comp = wrapper.vm;
        // WHEN
        await comp.$nextTick();

        // THEN
        expect(comp.dashboardPeriodType).toMatchObject(dashboardPeriodTypeSample);
      });
    });

    describe('Previous state', () => {
      it('Should go previous state', async () => {
        dashboardPeriodTypeServiceStub.find.mockResolvedValue(dashboardPeriodTypeSample);
        const wrapper = shallowMount(DashboardPeriodTypeDetails, { global: mountOptions });
        const comp = wrapper.vm;
        await comp.$nextTick();

        comp.previousState();
        await comp.$nextTick();

        expect(routerGoMock).toHaveBeenCalledWith(-1);
      });
    });
  });
});
