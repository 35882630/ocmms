import { afterEach, beforeEach, describe, expect, it, vi } from 'vitest';
import { type RouteLocation } from 'vue-router';

import { type MountingOptions, shallowMount } from '@vue/test-utils';

import AlertService from '@/shared/alert/alert.service';

import SolarInverterRealtimeDataDetails from './solar-inverter-realtime-data-details.vue';

type SolarInverterRealtimeDataDetailsComponentType = InstanceType<typeof SolarInverterRealtimeDataDetails>;

let route: Partial<RouteLocation>;
const routerGoMock = vi.fn();

vi.mock('vue-router', () => ({
  useRoute: () => route,
  useRouter: () => ({ go: routerGoMock }),
}));

const solarInverterRealtimeDataSample = { id: 123 };

describe('Component Tests', () => {
  let alertService: AlertService;

  afterEach(() => {
    vi.resetAllMocks();
  });

  describe('SolarInverterRealtimeData Management Detail Component', () => {
    let solarInverterRealtimeDataServiceStub: any;
    let mountOptions: MountingOptions<SolarInverterRealtimeDataDetailsComponentType>['global'];

    beforeEach(() => {
      route = {};
      solarInverterRealtimeDataServiceStub = {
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
          solarInverterRealtimeDataService: () => solarInverterRealtimeDataServiceStub,
        },
      };
    });

    describe('Navigate to details', () => {
      it('Should call load all on init', async () => {
        // GIVEN
        solarInverterRealtimeDataServiceStub.find.mockResolvedValue(solarInverterRealtimeDataSample);
        route = {
          params: {
            solarInverterRealtimeDataId: `${123}`,
          },
        };
        const wrapper = shallowMount(SolarInverterRealtimeDataDetails, { global: mountOptions });
        const comp = wrapper.vm;
        // WHEN
        await comp.$nextTick();

        // THEN
        expect(comp.solarInverterRealtimeData).toMatchObject(solarInverterRealtimeDataSample);
      });
    });

    describe('Previous state', () => {
      it('Should go previous state', async () => {
        solarInverterRealtimeDataServiceStub.find.mockResolvedValue(solarInverterRealtimeDataSample);
        const wrapper = shallowMount(SolarInverterRealtimeDataDetails, { global: mountOptions });
        const comp = wrapper.vm;
        await comp.$nextTick();

        comp.previousState();
        await comp.$nextTick();

        expect(routerGoMock).toHaveBeenCalledWith(-1);
      });
    });
  });
});
