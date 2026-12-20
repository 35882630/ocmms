import { afterEach, beforeEach, describe, expect, it, vi } from 'vitest';
import { type RouteLocation } from 'vue-router';

import { type MountingOptions, shallowMount } from '@vue/test-utils';

import AlertService from '@/shared/alert/alert.service';

import MaterialStockBalanceDetails from './material-stock-balance-details.vue';

type MaterialStockBalanceDetailsComponentType = InstanceType<typeof MaterialStockBalanceDetails>;

let route: Partial<RouteLocation>;
const routerGoMock = vi.fn();

vi.mock('vue-router', () => ({
  useRoute: () => route,
  useRouter: () => ({ go: routerGoMock }),
}));

const materialStockBalanceSample = { id: 123 };

describe('Component Tests', () => {
  let alertService: AlertService;

  afterEach(() => {
    vi.resetAllMocks();
  });

  describe('MaterialStockBalance Management Detail Component', () => {
    let materialStockBalanceServiceStub: any;
    let mountOptions: MountingOptions<MaterialStockBalanceDetailsComponentType>['global'];

    beforeEach(() => {
      route = {};
      materialStockBalanceServiceStub = {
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
          materialStockBalanceService: () => materialStockBalanceServiceStub,
        },
      };
    });

    describe('Navigate to details', () => {
      it('Should call load all on init', async () => {
        // GIVEN
        materialStockBalanceServiceStub.find.mockResolvedValue(materialStockBalanceSample);
        route = {
          params: {
            materialStockBalanceId: `${123}`,
          },
        };
        const wrapper = shallowMount(MaterialStockBalanceDetails, { global: mountOptions });
        const comp = wrapper.vm;
        // WHEN
        await comp.$nextTick();

        // THEN
        expect(comp.materialStockBalance).toMatchObject(materialStockBalanceSample);
      });
    });

    describe('Previous state', () => {
      it('Should go previous state', async () => {
        materialStockBalanceServiceStub.find.mockResolvedValue(materialStockBalanceSample);
        const wrapper = shallowMount(MaterialStockBalanceDetails, { global: mountOptions });
        const comp = wrapper.vm;
        await comp.$nextTick();

        comp.previousState();
        await comp.$nextTick();

        expect(routerGoMock).toHaveBeenCalledWith(-1);
      });
    });
  });
});
