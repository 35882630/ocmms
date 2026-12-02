import { afterEach, beforeEach, describe, expect, it, vi } from 'vitest';
import { type RouteLocation } from 'vue-router';

import { type MountingOptions, shallowMount } from '@vue/test-utils';

import AlertService from '@/shared/alert/alert.service';

import ProductionShiftScheduleDetails from './production-shift-schedule-details.vue';

type ProductionShiftScheduleDetailsComponentType = InstanceType<typeof ProductionShiftScheduleDetails>;

let route: Partial<RouteLocation>;
const routerGoMock = vi.fn();

vi.mock('vue-router', () => ({
  useRoute: () => route,
  useRouter: () => ({ go: routerGoMock }),
}));

const productionShiftScheduleSample = { id: 123 };

describe('Component Tests', () => {
  let alertService: AlertService;

  afterEach(() => {
    vi.resetAllMocks();
  });

  describe('ProductionShiftSchedule Management Detail Component', () => {
    let productionShiftScheduleServiceStub: any;
    let mountOptions: MountingOptions<ProductionShiftScheduleDetailsComponentType>['global'];

    beforeEach(() => {
      route = {};
      productionShiftScheduleServiceStub = {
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
          productionShiftScheduleService: () => productionShiftScheduleServiceStub,
        },
      };
    });

    describe('Navigate to details', () => {
      it('Should call load all on init', async () => {
        // GIVEN
        productionShiftScheduleServiceStub.find.mockResolvedValue(productionShiftScheduleSample);
        route = {
          params: {
            productionShiftScheduleId: `${123}`,
          },
        };
        const wrapper = shallowMount(ProductionShiftScheduleDetails, { global: mountOptions });
        const comp = wrapper.vm;
        // WHEN
        await comp.$nextTick();

        // THEN
        expect(comp.productionShiftSchedule).toMatchObject(productionShiftScheduleSample);
      });
    });

    describe('Previous state', () => {
      it('Should go previous state', async () => {
        productionShiftScheduleServiceStub.find.mockResolvedValue(productionShiftScheduleSample);
        const wrapper = shallowMount(ProductionShiftScheduleDetails, { global: mountOptions });
        const comp = wrapper.vm;
        await comp.$nextTick();

        comp.previousState();
        await comp.$nextTick();

        expect(routerGoMock).toHaveBeenCalledWith(-1);
      });
    });
  });
});
