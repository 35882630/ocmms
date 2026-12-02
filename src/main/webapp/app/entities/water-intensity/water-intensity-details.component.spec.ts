import { afterEach, beforeEach, describe, expect, it, vi } from 'vitest';
import { type RouteLocation } from 'vue-router';

import { type MountingOptions, shallowMount } from '@vue/test-utils';

import AlertService from '@/shared/alert/alert.service';

import WaterIntensityDetails from './water-intensity-details.vue';

type WaterIntensityDetailsComponentType = InstanceType<typeof WaterIntensityDetails>;

let route: Partial<RouteLocation>;
const routerGoMock = vi.fn();

vi.mock('vue-router', () => ({
  useRoute: () => route,
  useRouter: () => ({ go: routerGoMock }),
}));

const waterIntensitySample = { id: 123 };

describe('Component Tests', () => {
  let alertService: AlertService;

  afterEach(() => {
    vi.resetAllMocks();
  });

  describe('WaterIntensity Management Detail Component', () => {
    let waterIntensityServiceStub: any;
    let mountOptions: MountingOptions<WaterIntensityDetailsComponentType>['global'];

    beforeEach(() => {
      route = {};
      waterIntensityServiceStub = {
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
          waterIntensityService: () => waterIntensityServiceStub,
        },
      };
    });

    describe('Navigate to details', () => {
      it('Should call load all on init', async () => {
        // GIVEN
        waterIntensityServiceStub.find.mockResolvedValue(waterIntensitySample);
        route = {
          params: {
            waterIntensityId: `${123}`,
          },
        };
        const wrapper = shallowMount(WaterIntensityDetails, { global: mountOptions });
        const comp = wrapper.vm;
        // WHEN
        await comp.$nextTick();

        // THEN
        expect(comp.waterIntensity).toMatchObject(waterIntensitySample);
      });
    });

    describe('Previous state', () => {
      it('Should go previous state', async () => {
        waterIntensityServiceStub.find.mockResolvedValue(waterIntensitySample);
        const wrapper = shallowMount(WaterIntensityDetails, { global: mountOptions });
        const comp = wrapper.vm;
        await comp.$nextTick();

        comp.previousState();
        await comp.$nextTick();

        expect(routerGoMock).toHaveBeenCalledWith(-1);
      });
    });
  });
});
