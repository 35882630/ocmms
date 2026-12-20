import { afterEach, beforeEach, describe, expect, it, vi } from 'vitest';
import { type RouteLocation } from 'vue-router';

import { type MountingOptions, shallowMount } from '@vue/test-utils';

import AlertService from '@/shared/alert/alert.service';

import MaterialStockReconciliationDetails from './material-stock-reconciliation-details.vue';

type MaterialStockReconciliationDetailsComponentType = InstanceType<typeof MaterialStockReconciliationDetails>;

let route: Partial<RouteLocation>;
const routerGoMock = vi.fn();

vi.mock('vue-router', () => ({
  useRoute: () => route,
  useRouter: () => ({ go: routerGoMock }),
}));

const materialStockReconciliationSample = { id: 123 };

describe('Component Tests', () => {
  let alertService: AlertService;

  afterEach(() => {
    vi.resetAllMocks();
  });

  describe('MaterialStockReconciliation Management Detail Component', () => {
    let materialStockReconciliationServiceStub: any;
    let mountOptions: MountingOptions<MaterialStockReconciliationDetailsComponentType>['global'];

    beforeEach(() => {
      route = {};
      materialStockReconciliationServiceStub = {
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
          materialStockReconciliationService: () => materialStockReconciliationServiceStub,
        },
      };
    });

    describe('Navigate to details', () => {
      it('Should call load all on init', async () => {
        // GIVEN
        materialStockReconciliationServiceStub.find.mockResolvedValue(materialStockReconciliationSample);
        route = {
          params: {
            materialStockReconciliationId: `${123}`,
          },
        };
        const wrapper = shallowMount(MaterialStockReconciliationDetails, { global: mountOptions });
        const comp = wrapper.vm;
        // WHEN
        await comp.$nextTick();

        // THEN
        expect(comp.materialStockReconciliation).toMatchObject(materialStockReconciliationSample);
      });
    });

    describe('Previous state', () => {
      it('Should go previous state', async () => {
        materialStockReconciliationServiceStub.find.mockResolvedValue(materialStockReconciliationSample);
        const wrapper = shallowMount(MaterialStockReconciliationDetails, { global: mountOptions });
        const comp = wrapper.vm;
        await comp.$nextTick();

        comp.previousState();
        await comp.$nextTick();

        expect(routerGoMock).toHaveBeenCalledWith(-1);
      });
    });
  });
});
