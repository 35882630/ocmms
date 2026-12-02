import { afterEach, beforeEach, describe, expect, it, vi } from 'vitest';
import { type RouteLocation } from 'vue-router';

import { type MountingOptions, shallowMount } from '@vue/test-utils';

import AlertService from '@/shared/alert/alert.service';

import WarehouseDetails from './warehouse-details.vue';

type WarehouseDetailsComponentType = InstanceType<typeof WarehouseDetails>;

let route: Partial<RouteLocation>;
const routerGoMock = vi.fn();

vi.mock('vue-router', () => ({
  useRoute: () => route,
  useRouter: () => ({ go: routerGoMock }),
}));

const warehouseSample = { id: 123 };

describe('Component Tests', () => {
  let alertService: AlertService;

  afterEach(() => {
    vi.resetAllMocks();
  });

  describe('Warehouse Management Detail Component', () => {
    let warehouseServiceStub: any;
    let mountOptions: MountingOptions<WarehouseDetailsComponentType>['global'];

    beforeEach(() => {
      route = {};
      warehouseServiceStub = {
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
          warehouseService: () => warehouseServiceStub,
        },
      };
    });

    describe('Navigate to details', () => {
      it('Should call load all on init', async () => {
        // GIVEN
        warehouseServiceStub.find.mockResolvedValue(warehouseSample);
        route = {
          params: {
            warehouseId: `${123}`,
          },
        };
        const wrapper = shallowMount(WarehouseDetails, { global: mountOptions });
        const comp = wrapper.vm;
        // WHEN
        await comp.$nextTick();

        // THEN
        expect(comp.warehouse).toMatchObject(warehouseSample);
      });
    });

    describe('Previous state', () => {
      it('Should go previous state', async () => {
        warehouseServiceStub.find.mockResolvedValue(warehouseSample);
        const wrapper = shallowMount(WarehouseDetails, { global: mountOptions });
        const comp = wrapper.vm;
        await comp.$nextTick();

        comp.previousState();
        await comp.$nextTick();

        expect(routerGoMock).toHaveBeenCalledWith(-1);
      });
    });
  });
});
