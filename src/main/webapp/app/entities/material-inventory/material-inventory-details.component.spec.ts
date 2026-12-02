import { afterEach, beforeEach, describe, expect, it, vi } from 'vitest';
import { type RouteLocation } from 'vue-router';

import { type MountingOptions, shallowMount } from '@vue/test-utils';

import AlertService from '@/shared/alert/alert.service';

import MaterialInventoryDetails from './material-inventory-details.vue';

type MaterialInventoryDetailsComponentType = InstanceType<typeof MaterialInventoryDetails>;

let route: Partial<RouteLocation>;
const routerGoMock = vi.fn();

vi.mock('vue-router', () => ({
  useRoute: () => route,
  useRouter: () => ({ go: routerGoMock }),
}));

const materialInventorySample = { id: 123 };

describe('Component Tests', () => {
  let alertService: AlertService;

  afterEach(() => {
    vi.resetAllMocks();
  });

  describe('MaterialInventory Management Detail Component', () => {
    let materialInventoryServiceStub: any;
    let mountOptions: MountingOptions<MaterialInventoryDetailsComponentType>['global'];

    beforeEach(() => {
      route = {};
      materialInventoryServiceStub = {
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
          materialInventoryService: () => materialInventoryServiceStub,
        },
      };
    });

    describe('Navigate to details', () => {
      it('Should call load all on init', async () => {
        // GIVEN
        materialInventoryServiceStub.find.mockResolvedValue(materialInventorySample);
        route = {
          params: {
            materialInventoryId: `${123}`,
          },
        };
        const wrapper = shallowMount(MaterialInventoryDetails, { global: mountOptions });
        const comp = wrapper.vm;
        // WHEN
        await comp.$nextTick();

        // THEN
        expect(comp.materialInventory).toMatchObject(materialInventorySample);
      });
    });

    describe('Previous state', () => {
      it('Should go previous state', async () => {
        materialInventoryServiceStub.find.mockResolvedValue(materialInventorySample);
        const wrapper = shallowMount(MaterialInventoryDetails, { global: mountOptions });
        const comp = wrapper.vm;
        await comp.$nextTick();

        comp.previousState();
        await comp.$nextTick();

        expect(routerGoMock).toHaveBeenCalledWith(-1);
      });
    });
  });
});
