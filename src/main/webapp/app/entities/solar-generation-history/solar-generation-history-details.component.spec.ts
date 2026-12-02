import { afterEach, beforeEach, describe, expect, it, vi } from 'vitest';
import { type RouteLocation } from 'vue-router';

import { type MountingOptions, shallowMount } from '@vue/test-utils';

import AlertService from '@/shared/alert/alert.service';

import SolarGenerationHistoryDetails from './solar-generation-history-details.vue';

type SolarGenerationHistoryDetailsComponentType = InstanceType<typeof SolarGenerationHistoryDetails>;

let route: Partial<RouteLocation>;
const routerGoMock = vi.fn();

vi.mock('vue-router', () => ({
  useRoute: () => route,
  useRouter: () => ({ go: routerGoMock }),
}));

const solarGenerationHistorySample = { id: 123 };

describe('Component Tests', () => {
  let alertService: AlertService;

  afterEach(() => {
    vi.resetAllMocks();
  });

  describe('SolarGenerationHistory Management Detail Component', () => {
    let solarGenerationHistoryServiceStub: any;
    let mountOptions: MountingOptions<SolarGenerationHistoryDetailsComponentType>['global'];

    beforeEach(() => {
      route = {};
      solarGenerationHistoryServiceStub = {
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
          solarGenerationHistoryService: () => solarGenerationHistoryServiceStub,
        },
      };
    });

    describe('Navigate to details', () => {
      it('Should call load all on init', async () => {
        // GIVEN
        solarGenerationHistoryServiceStub.find.mockResolvedValue(solarGenerationHistorySample);
        route = {
          params: {
            solarGenerationHistoryId: `${123}`,
          },
        };
        const wrapper = shallowMount(SolarGenerationHistoryDetails, { global: mountOptions });
        const comp = wrapper.vm;
        // WHEN
        await comp.$nextTick();

        // THEN
        expect(comp.solarGenerationHistory).toMatchObject(solarGenerationHistorySample);
      });
    });

    describe('Previous state', () => {
      it('Should go previous state', async () => {
        solarGenerationHistoryServiceStub.find.mockResolvedValue(solarGenerationHistorySample);
        const wrapper = shallowMount(SolarGenerationHistoryDetails, { global: mountOptions });
        const comp = wrapper.vm;
        await comp.$nextTick();

        comp.previousState();
        await comp.$nextTick();

        expect(routerGoMock).toHaveBeenCalledWith(-1);
      });
    });
  });
});
