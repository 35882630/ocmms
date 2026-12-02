import { afterEach, beforeEach, describe, expect, it, vi } from 'vitest';
import { type RouteLocation } from 'vue-router';

import { type MountingOptions, shallowMount } from '@vue/test-utils';

import AlertService from '@/shared/alert/alert.service';

import PurchaseRequestCategoryDetails from './purchase-request-category-details.vue';

type PurchaseRequestCategoryDetailsComponentType = InstanceType<typeof PurchaseRequestCategoryDetails>;

let route: Partial<RouteLocation>;
const routerGoMock = vi.fn();

vi.mock('vue-router', () => ({
  useRoute: () => route,
  useRouter: () => ({ go: routerGoMock }),
}));

const purchaseRequestCategorySample = { id: 123 };

describe('Component Tests', () => {
  let alertService: AlertService;

  afterEach(() => {
    vi.resetAllMocks();
  });

  describe('PurchaseRequestCategory Management Detail Component', () => {
    let purchaseRequestCategoryServiceStub: any;
    let mountOptions: MountingOptions<PurchaseRequestCategoryDetailsComponentType>['global'];

    beforeEach(() => {
      route = {};
      purchaseRequestCategoryServiceStub = {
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
          purchaseRequestCategoryService: () => purchaseRequestCategoryServiceStub,
        },
      };
    });

    describe('Navigate to details', () => {
      it('Should call load all on init', async () => {
        // GIVEN
        purchaseRequestCategoryServiceStub.find.mockResolvedValue(purchaseRequestCategorySample);
        route = {
          params: {
            purchaseRequestCategoryId: `${123}`,
          },
        };
        const wrapper = shallowMount(PurchaseRequestCategoryDetails, { global: mountOptions });
        const comp = wrapper.vm;
        // WHEN
        await comp.$nextTick();

        // THEN
        expect(comp.purchaseRequestCategory).toMatchObject(purchaseRequestCategorySample);
      });
    });

    describe('Previous state', () => {
      it('Should go previous state', async () => {
        purchaseRequestCategoryServiceStub.find.mockResolvedValue(purchaseRequestCategorySample);
        const wrapper = shallowMount(PurchaseRequestCategoryDetails, { global: mountOptions });
        const comp = wrapper.vm;
        await comp.$nextTick();

        comp.previousState();
        await comp.$nextTick();

        expect(routerGoMock).toHaveBeenCalledWith(-1);
      });
    });
  });
});
