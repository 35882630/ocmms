import { afterEach, beforeEach, describe, expect, it, vi } from 'vitest';
import { type RouteLocation } from 'vue-router';

import { type MountingOptions, shallowMount } from '@vue/test-utils';

import AlertService from '@/shared/alert/alert.service';

import SolarDcArrayRealtimeDataDetails from './solar-dc-array-realtime-data-details.vue';

type SolarDcArrayRealtimeDataDetailsComponentType = InstanceType<typeof SolarDcArrayRealtimeDataDetails>;

let route: Partial<RouteLocation>;
const routerGoMock = vi.fn();

vi.mock('vue-router', () => ({
  useRoute: () => route,
  useRouter: () => ({ go: routerGoMock }),
}));

const solarDcArrayRealtimeDataSample = { id: 123 };

describe('Component Tests', () => {
  let alertService: AlertService;

  afterEach(() => {
    vi.resetAllMocks();
  });

  describe('SolarDcArrayRealtimeData Management Detail Component', () => {
    let solarDcArrayRealtimeDataServiceStub: any;
    let mountOptions: MountingOptions<SolarDcArrayRealtimeDataDetailsComponentType>['global'];

    beforeEach(() => {
      route = {};
      solarDcArrayRealtimeDataServiceStub = {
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
          solarDcArrayRealtimeDataService: () => solarDcArrayRealtimeDataServiceStub,
        },
      };
    });

    describe('Navigate to details', () => {
      it('Should call load all on init', async () => {
        // GIVEN
        solarDcArrayRealtimeDataServiceStub.find.mockResolvedValue(solarDcArrayRealtimeDataSample);
        route = {
          params: {
            solarDcArrayRealtimeDataId: `${123}`,
          },
        };
        const wrapper = shallowMount(SolarDcArrayRealtimeDataDetails, { global: mountOptions });
        const comp = wrapper.vm;
        // WHEN
        await comp.$nextTick();

        // THEN
        expect(comp.solarDcArrayRealtimeData).toMatchObject(solarDcArrayRealtimeDataSample);
      });
    });

    describe('Previous state', () => {
      it('Should go previous state', async () => {
        solarDcArrayRealtimeDataServiceStub.find.mockResolvedValue(solarDcArrayRealtimeDataSample);
        const wrapper = shallowMount(SolarDcArrayRealtimeDataDetails, { global: mountOptions });
        const comp = wrapper.vm;
        await comp.$nextTick();

        comp.previousState();
        await comp.$nextTick();

        expect(routerGoMock).toHaveBeenCalledWith(-1);
      });
    });
  });
});
