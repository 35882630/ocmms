import { afterEach, beforeEach, describe, expect, it, vi } from 'vitest';
import { type RouteLocation } from 'vue-router';

import { type MountingOptions, shallowMount } from '@vue/test-utils';

import AlertService from '@/shared/alert/alert.service';

import ProductItemDetails from './product-item-details.vue';

type ProductItemDetailsComponentType = InstanceType<typeof ProductItemDetails>;

let route: Partial<RouteLocation>;
const routerGoMock = vi.fn();

vi.mock('vue-router', () => ({
  useRoute: () => route,
  useRouter: () => ({ go: routerGoMock }),
}));

const productItemSample = { id: 123 };

describe('Component Tests', () => {
  let alertService: AlertService;

  afterEach(() => {
    vi.resetAllMocks();
  });

  describe('ProductItem Management Detail Component', () => {
    let productItemServiceStub: any;
    let mountOptions: MountingOptions<ProductItemDetailsComponentType>['global'];

    beforeEach(() => {
      route = {};
      productItemServiceStub = {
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
          productItemService: () => productItemServiceStub,
        },
      };
    });

    describe('Navigate to details', () => {
      it('Should call load all on init', async () => {
        // GIVEN
        productItemServiceStub.find.mockResolvedValue(productItemSample);
        route = {
          params: {
            productItemId: `${123}`,
          },
        };
        const wrapper = shallowMount(ProductItemDetails, { global: mountOptions });
        const comp = wrapper.vm;
        // WHEN
        await comp.$nextTick();

        // THEN
        expect(comp.productItem).toMatchObject(productItemSample);
      });
    });

    describe('Previous state', () => {
      it('Should go previous state', async () => {
        productItemServiceStub.find.mockResolvedValue(productItemSample);
        const wrapper = shallowMount(ProductItemDetails, { global: mountOptions });
        const comp = wrapper.vm;
        await comp.$nextTick();

        comp.previousState();
        await comp.$nextTick();

        expect(routerGoMock).toHaveBeenCalledWith(-1);
      });
    });
  });
});
