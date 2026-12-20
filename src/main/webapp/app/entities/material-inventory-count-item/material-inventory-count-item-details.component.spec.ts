import { afterEach, beforeEach, describe, expect, it, vi } from 'vitest';
import { type RouteLocation } from 'vue-router';

import { type MountingOptions, shallowMount } from '@vue/test-utils';

import AlertService from '@/shared/alert/alert.service';

import MaterialInventoryCountItemDetails from './material-inventory-count-item-details.vue';

type MaterialInventoryCountItemDetailsComponentType = InstanceType<typeof MaterialInventoryCountItemDetails>;

let route: Partial<RouteLocation>;
const routerGoMock = vi.fn();

vi.mock('vue-router', () => ({
  useRoute: () => route,
  useRouter: () => ({ go: routerGoMock }),
}));

const materialInventoryCountItemSample = { id: 123 };

describe('Component Tests', () => {
  let alertService: AlertService;

  afterEach(() => {
    vi.resetAllMocks();
  });

  describe('MaterialInventoryCountItem Management Detail Component', () => {
    let materialInventoryCountItemServiceStub: any;
    let mountOptions: MountingOptions<MaterialInventoryCountItemDetailsComponentType>['global'];

    beforeEach(() => {
      route = {};
      materialInventoryCountItemServiceStub = {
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
          materialInventoryCountItemService: () => materialInventoryCountItemServiceStub,
        },
      };
    });

    describe('Navigate to details', () => {
      it('Should call load all on init', async () => {
        // GIVEN
        materialInventoryCountItemServiceStub.find.mockResolvedValue(materialInventoryCountItemSample);
        route = {
          params: {
            materialInventoryCountItemId: `${123}`,
          },
        };
        const wrapper = shallowMount(MaterialInventoryCountItemDetails, { global: mountOptions });
        const comp = wrapper.vm;
        // WHEN
        await comp.$nextTick();

        // THEN
        expect(comp.materialInventoryCountItem).toMatchObject(materialInventoryCountItemSample);
      });
    });

    describe('Previous state', () => {
      it('Should go previous state', async () => {
        materialInventoryCountItemServiceStub.find.mockResolvedValue(materialInventoryCountItemSample);
        const wrapper = shallowMount(MaterialInventoryCountItemDetails, { global: mountOptions });
        const comp = wrapper.vm;
        await comp.$nextTick();

        comp.previousState();
        await comp.$nextTick();

        expect(routerGoMock).toHaveBeenCalledWith(-1);
      });
    });
  });
});
