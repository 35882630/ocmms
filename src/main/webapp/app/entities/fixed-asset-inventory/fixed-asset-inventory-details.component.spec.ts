import { afterEach, beforeEach, describe, expect, it, vi } from 'vitest';
import { type RouteLocation } from 'vue-router';

import { type MountingOptions, shallowMount } from '@vue/test-utils';

import AlertService from '@/shared/alert/alert.service';

import FixedAssetInventoryDetails from './fixed-asset-inventory-details.vue';

type FixedAssetInventoryDetailsComponentType = InstanceType<typeof FixedAssetInventoryDetails>;

let route: Partial<RouteLocation>;
const routerGoMock = vi.fn();

vi.mock('vue-router', () => ({
  useRoute: () => route,
  useRouter: () => ({ go: routerGoMock }),
}));

const fixedAssetInventorySample = { id: 123 };

describe('Component Tests', () => {
  let alertService: AlertService;

  afterEach(() => {
    vi.resetAllMocks();
  });

  describe('FixedAssetInventory Management Detail Component', () => {
    let fixedAssetInventoryServiceStub: any;
    let mountOptions: MountingOptions<FixedAssetInventoryDetailsComponentType>['global'];

    beforeEach(() => {
      route = {};
      fixedAssetInventoryServiceStub = {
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
          fixedAssetInventoryService: () => fixedAssetInventoryServiceStub,
        },
      };
    });

    describe('Navigate to details', () => {
      it('Should call load all on init', async () => {
        // GIVEN
        fixedAssetInventoryServiceStub.find.mockResolvedValue(fixedAssetInventorySample);
        route = {
          params: {
            fixedAssetInventoryId: `${123}`,
          },
        };
        const wrapper = shallowMount(FixedAssetInventoryDetails, { global: mountOptions });
        const comp = wrapper.vm;
        // WHEN
        await comp.$nextTick();

        // THEN
        expect(comp.fixedAssetInventory).toMatchObject(fixedAssetInventorySample);
      });
    });

    describe('Previous state', () => {
      it('Should go previous state', async () => {
        fixedAssetInventoryServiceStub.find.mockResolvedValue(fixedAssetInventorySample);
        const wrapper = shallowMount(FixedAssetInventoryDetails, { global: mountOptions });
        const comp = wrapper.vm;
        await comp.$nextTick();

        comp.previousState();
        await comp.$nextTick();

        expect(routerGoMock).toHaveBeenCalledWith(-1);
      });
    });
  });
});
