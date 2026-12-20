import { afterEach, beforeEach, describe, expect, it, vi } from 'vitest';
import { type RouteLocation } from 'vue-router';

import { type MountingOptions, shallowMount } from '@vue/test-utils';

import AlertService from '@/shared/alert/alert.service';

import MaterialStockLineDetails from './material-stock-line-details.vue';

type MaterialStockLineDetailsComponentType = InstanceType<typeof MaterialStockLineDetails>;

let route: Partial<RouteLocation>;
const routerGoMock = vi.fn();

vi.mock('vue-router', () => ({
  useRoute: () => route,
  useRouter: () => ({ go: routerGoMock }),
}));

const materialStockLineSample = { id: 123 };

describe('Component Tests', () => {
  let alertService: AlertService;

  afterEach(() => {
    vi.resetAllMocks();
  });

  describe('MaterialStockLine Management Detail Component', () => {
    let materialStockLineServiceStub: any;
    let mountOptions: MountingOptions<MaterialStockLineDetailsComponentType>['global'];

    beforeEach(() => {
      route = {};
      materialStockLineServiceStub = {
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
          materialStockLineService: () => materialStockLineServiceStub,
        },
      };
    });

    describe('Navigate to details', () => {
      it('Should call load all on init', async () => {
        // GIVEN
        materialStockLineServiceStub.find.mockResolvedValue(materialStockLineSample);
        route = {
          params: {
            materialStockLineId: `${123}`,
          },
        };
        const wrapper = shallowMount(MaterialStockLineDetails, { global: mountOptions });
        const comp = wrapper.vm;
        // WHEN
        await comp.$nextTick();

        // THEN
        expect(comp.materialStockLine).toMatchObject(materialStockLineSample);
      });
    });

    describe('Previous state', () => {
      it('Should go previous state', async () => {
        materialStockLineServiceStub.find.mockResolvedValue(materialStockLineSample);
        const wrapper = shallowMount(MaterialStockLineDetails, { global: mountOptions });
        const comp = wrapper.vm;
        await comp.$nextTick();

        comp.previousState();
        await comp.$nextTick();

        expect(routerGoMock).toHaveBeenCalledWith(-1);
      });
    });
  });
});
