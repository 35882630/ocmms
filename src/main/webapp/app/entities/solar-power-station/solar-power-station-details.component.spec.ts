import { afterEach, beforeEach, describe, expect, it, vi } from 'vitest';
import { type RouteLocation } from 'vue-router';

import { type MountingOptions, shallowMount } from '@vue/test-utils';

import AlertService from '@/shared/alert/alert.service';

import SolarPowerStationDetails from './solar-power-station-details.vue';

type SolarPowerStationDetailsComponentType = InstanceType<typeof SolarPowerStationDetails>;

let route: Partial<RouteLocation>;
const routerGoMock = vi.fn();

vi.mock('vue-router', () => ({
  useRoute: () => route,
  useRouter: () => ({ go: routerGoMock }),
}));

const solarPowerStationSample = { id: 123 };

describe('Component Tests', () => {
  let alertService: AlertService;

  afterEach(() => {
    vi.resetAllMocks();
  });

  describe('SolarPowerStation Management Detail Component', () => {
    let solarPowerStationServiceStub: any;
    let mountOptions: MountingOptions<SolarPowerStationDetailsComponentType>['global'];

    beforeEach(() => {
      route = {};
      solarPowerStationServiceStub = {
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
          solarPowerStationService: () => solarPowerStationServiceStub,
        },
      };
    });

    describe('Navigate to details', () => {
      it('Should call load all on init', async () => {
        // GIVEN
        solarPowerStationServiceStub.find.mockResolvedValue(solarPowerStationSample);
        route = {
          params: {
            solarPowerStationId: `${123}`,
          },
        };
        const wrapper = shallowMount(SolarPowerStationDetails, { global: mountOptions });
        const comp = wrapper.vm;
        // WHEN
        await comp.$nextTick();

        // THEN
        expect(comp.solarPowerStation).toMatchObject(solarPowerStationSample);
      });
    });

    describe('Previous state', () => {
      it('Should go previous state', async () => {
        solarPowerStationServiceStub.find.mockResolvedValue(solarPowerStationSample);
        const wrapper = shallowMount(SolarPowerStationDetails, { global: mountOptions });
        const comp = wrapper.vm;
        await comp.$nextTick();

        comp.previousState();
        await comp.$nextTick();

        expect(routerGoMock).toHaveBeenCalledWith(-1);
      });
    });
  });
});
