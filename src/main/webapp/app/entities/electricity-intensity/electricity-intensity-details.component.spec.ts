import { afterEach, beforeEach, describe, expect, it, vi } from 'vitest';
import { type RouteLocation } from 'vue-router';

import { type MountingOptions, shallowMount } from '@vue/test-utils';

import AlertService from '@/shared/alert/alert.service';

import ElectricityIntensityDetails from './electricity-intensity-details.vue';

type ElectricityIntensityDetailsComponentType = InstanceType<typeof ElectricityIntensityDetails>;

let route: Partial<RouteLocation>;
const routerGoMock = vi.fn();

vi.mock('vue-router', () => ({
  useRoute: () => route,
  useRouter: () => ({ go: routerGoMock }),
}));

const electricityIntensitySample = { id: 123 };

describe('Component Tests', () => {
  let alertService: AlertService;

  afterEach(() => {
    vi.resetAllMocks();
  });

  describe('ElectricityIntensity Management Detail Component', () => {
    let electricityIntensityServiceStub: any;
    let mountOptions: MountingOptions<ElectricityIntensityDetailsComponentType>['global'];

    beforeEach(() => {
      route = {};
      electricityIntensityServiceStub = {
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
          electricityIntensityService: () => electricityIntensityServiceStub,
        },
      };
    });

    describe('Navigate to details', () => {
      it('Should call load all on init', async () => {
        // GIVEN
        electricityIntensityServiceStub.find.mockResolvedValue(electricityIntensitySample);
        route = {
          params: {
            electricityIntensityId: `${123}`,
          },
        };
        const wrapper = shallowMount(ElectricityIntensityDetails, { global: mountOptions });
        const comp = wrapper.vm;
        // WHEN
        await comp.$nextTick();

        // THEN
        expect(comp.electricityIntensity).toMatchObject(electricityIntensitySample);
      });
    });

    describe('Previous state', () => {
      it('Should go previous state', async () => {
        electricityIntensityServiceStub.find.mockResolvedValue(electricityIntensitySample);
        const wrapper = shallowMount(ElectricityIntensityDetails, { global: mountOptions });
        const comp = wrapper.vm;
        await comp.$nextTick();

        comp.previousState();
        await comp.$nextTick();

        expect(routerGoMock).toHaveBeenCalledWith(-1);
      });
    });
  });
});
