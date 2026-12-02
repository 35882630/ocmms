import { afterEach, beforeEach, describe, expect, it, vi } from 'vitest';
import { type RouteLocation } from 'vue-router';

import { type MountingOptions, shallowMount } from '@vue/test-utils';

import AlertService from '@/shared/alert/alert.service';

import SolarInverterDetails from './solar-inverter-details.vue';

type SolarInverterDetailsComponentType = InstanceType<typeof SolarInverterDetails>;

let route: Partial<RouteLocation>;
const routerGoMock = vi.fn();

vi.mock('vue-router', () => ({
  useRoute: () => route,
  useRouter: () => ({ go: routerGoMock }),
}));

const solarInverterSample = { id: 123 };

describe('Component Tests', () => {
  let alertService: AlertService;

  afterEach(() => {
    vi.resetAllMocks();
  });

  describe('SolarInverter Management Detail Component', () => {
    let solarInverterServiceStub: any;
    let mountOptions: MountingOptions<SolarInverterDetailsComponentType>['global'];

    beforeEach(() => {
      route = {};
      solarInverterServiceStub = {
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
          solarInverterService: () => solarInverterServiceStub,
        },
      };
    });

    describe('Navigate to details', () => {
      it('Should call load all on init', async () => {
        // GIVEN
        solarInverterServiceStub.find.mockResolvedValue(solarInverterSample);
        route = {
          params: {
            solarInverterId: `${123}`,
          },
        };
        const wrapper = shallowMount(SolarInverterDetails, { global: mountOptions });
        const comp = wrapper.vm;
        // WHEN
        await comp.$nextTick();

        // THEN
        expect(comp.solarInverter).toMatchObject(solarInverterSample);
      });
    });

    describe('Previous state', () => {
      it('Should go previous state', async () => {
        solarInverterServiceStub.find.mockResolvedValue(solarInverterSample);
        const wrapper = shallowMount(SolarInverterDetails, { global: mountOptions });
        const comp = wrapper.vm;
        await comp.$nextTick();

        comp.previousState();
        await comp.$nextTick();

        expect(routerGoMock).toHaveBeenCalledWith(-1);
      });
    });
  });
});
