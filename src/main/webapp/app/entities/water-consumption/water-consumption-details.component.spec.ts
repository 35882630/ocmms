import { afterEach, beforeEach, describe, expect, it, vi } from 'vitest';
import { type RouteLocation } from 'vue-router';

import { type MountingOptions, shallowMount } from '@vue/test-utils';

import AlertService from '@/shared/alert/alert.service';

import WaterConsumptionDetails from './water-consumption-details.vue';

type WaterConsumptionDetailsComponentType = InstanceType<typeof WaterConsumptionDetails>;

let route: Partial<RouteLocation>;
const routerGoMock = vi.fn();

vi.mock('vue-router', () => ({
  useRoute: () => route,
  useRouter: () => ({ go: routerGoMock }),
}));

const waterConsumptionSample = { id: 123 };

describe('Component Tests', () => {
  let alertService: AlertService;

  afterEach(() => {
    vi.resetAllMocks();
  });

  describe('WaterConsumption Management Detail Component', () => {
    let waterConsumptionServiceStub: any;
    let mountOptions: MountingOptions<WaterConsumptionDetailsComponentType>['global'];

    beforeEach(() => {
      route = {};
      waterConsumptionServiceStub = {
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
          waterConsumptionService: () => waterConsumptionServiceStub,
        },
      };
    });

    describe('Navigate to details', () => {
      it('Should call load all on init', async () => {
        // GIVEN
        waterConsumptionServiceStub.find.mockResolvedValue(waterConsumptionSample);
        route = {
          params: {
            waterConsumptionId: `${123}`,
          },
        };
        const wrapper = shallowMount(WaterConsumptionDetails, { global: mountOptions });
        const comp = wrapper.vm;
        // WHEN
        await comp.$nextTick();

        // THEN
        expect(comp.waterConsumption).toMatchObject(waterConsumptionSample);
      });
    });

    describe('Previous state', () => {
      it('Should go previous state', async () => {
        waterConsumptionServiceStub.find.mockResolvedValue(waterConsumptionSample);
        const wrapper = shallowMount(WaterConsumptionDetails, { global: mountOptions });
        const comp = wrapper.vm;
        await comp.$nextTick();

        comp.previousState();
        await comp.$nextTick();

        expect(routerGoMock).toHaveBeenCalledWith(-1);
      });
    });
  });
});
