import { afterEach, beforeEach, describe, expect, it, vi } from 'vitest';
import { type RouteLocation } from 'vue-router';

import { type MountingOptions, shallowMount } from '@vue/test-utils';

import AlertService from '@/shared/alert/alert.service';

import StockLocationDetails from './stock-location-details.vue';

type StockLocationDetailsComponentType = InstanceType<typeof StockLocationDetails>;

let route: Partial<RouteLocation>;
const routerGoMock = vi.fn();

vi.mock('vue-router', () => ({
  useRoute: () => route,
  useRouter: () => ({ go: routerGoMock }),
}));

const stockLocationSample = { id: 123 };

describe('Component Tests', () => {
  let alertService: AlertService;

  afterEach(() => {
    vi.resetAllMocks();
  });

  describe('StockLocation Management Detail Component', () => {
    let stockLocationServiceStub: any;
    let mountOptions: MountingOptions<StockLocationDetailsComponentType>['global'];

    beforeEach(() => {
      route = {};
      stockLocationServiceStub = {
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
          stockLocationService: () => stockLocationServiceStub,
        },
      };
    });

    describe('Navigate to details', () => {
      it('Should call load all on init', async () => {
        // GIVEN
        stockLocationServiceStub.find.mockResolvedValue(stockLocationSample);
        route = {
          params: {
            stockLocationId: `${123}`,
          },
        };
        const wrapper = shallowMount(StockLocationDetails, { global: mountOptions });
        const comp = wrapper.vm;
        // WHEN
        await comp.$nextTick();

        // THEN
        expect(comp.stockLocation).toMatchObject(stockLocationSample);
      });
    });

    describe('Previous state', () => {
      it('Should go previous state', async () => {
        stockLocationServiceStub.find.mockResolvedValue(stockLocationSample);
        const wrapper = shallowMount(StockLocationDetails, { global: mountOptions });
        const comp = wrapper.vm;
        await comp.$nextTick();

        comp.previousState();
        await comp.$nextTick();

        expect(routerGoMock).toHaveBeenCalledWith(-1);
      });
    });
  });
});
