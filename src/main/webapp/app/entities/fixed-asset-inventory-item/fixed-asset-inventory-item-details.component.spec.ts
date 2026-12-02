import { afterEach, beforeEach, describe, expect, it, vi } from 'vitest';
import { type RouteLocation } from 'vue-router';

import { type MountingOptions, shallowMount } from '@vue/test-utils';

import AlertService from '@/shared/alert/alert.service';

import FixedAssetInventoryItemDetails from './fixed-asset-inventory-item-details.vue';

type FixedAssetInventoryItemDetailsComponentType = InstanceType<typeof FixedAssetInventoryItemDetails>;

let route: Partial<RouteLocation>;
const routerGoMock = vi.fn();

vi.mock('vue-router', () => ({
  useRoute: () => route,
  useRouter: () => ({ go: routerGoMock }),
}));

const fixedAssetInventoryItemSample = { id: 123 };

describe('Component Tests', () => {
  let alertService: AlertService;

  afterEach(() => {
    vi.resetAllMocks();
  });

  describe('FixedAssetInventoryItem Management Detail Component', () => {
    let fixedAssetInventoryItemServiceStub: any;
    let mountOptions: MountingOptions<FixedAssetInventoryItemDetailsComponentType>['global'];

    beforeEach(() => {
      route = {};
      fixedAssetInventoryItemServiceStub = {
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
          fixedAssetInventoryItemService: () => fixedAssetInventoryItemServiceStub,
        },
      };
    });

    describe('Navigate to details', () => {
      it('Should call load all on init', async () => {
        // GIVEN
        fixedAssetInventoryItemServiceStub.find.mockResolvedValue(fixedAssetInventoryItemSample);
        route = {
          params: {
            fixedAssetInventoryItemId: `${123}`,
          },
        };
        const wrapper = shallowMount(FixedAssetInventoryItemDetails, { global: mountOptions });
        const comp = wrapper.vm;
        // WHEN
        await comp.$nextTick();

        // THEN
        expect(comp.fixedAssetInventoryItem).toMatchObject(fixedAssetInventoryItemSample);
      });
    });

    describe('Previous state', () => {
      it('Should go previous state', async () => {
        fixedAssetInventoryItemServiceStub.find.mockResolvedValue(fixedAssetInventoryItemSample);
        const wrapper = shallowMount(FixedAssetInventoryItemDetails, { global: mountOptions });
        const comp = wrapper.vm;
        await comp.$nextTick();

        comp.previousState();
        await comp.$nextTick();

        expect(routerGoMock).toHaveBeenCalledWith(-1);
      });
    });
  });
});
