import { afterEach, beforeEach, describe, expect, it, vi } from 'vitest';
import { type RouteLocation } from 'vue-router';

import { type MountingOptions, shallowMount } from '@vue/test-utils';

import AlertService from '@/shared/alert/alert.service';

import PurchaseRequestPriorityDetails from './purchase-request-priority-details.vue';

type PurchaseRequestPriorityDetailsComponentType = InstanceType<typeof PurchaseRequestPriorityDetails>;

let route: Partial<RouteLocation>;
const routerGoMock = vi.fn();

vi.mock('vue-router', () => ({
  useRoute: () => route,
  useRouter: () => ({ go: routerGoMock }),
}));

const purchaseRequestPrioritySample = { id: 123 };

describe('Component Tests', () => {
  let alertService: AlertService;

  afterEach(() => {
    vi.resetAllMocks();
  });

  describe('PurchaseRequestPriority Management Detail Component', () => {
    let purchaseRequestPriorityServiceStub: any;
    let mountOptions: MountingOptions<PurchaseRequestPriorityDetailsComponentType>['global'];

    beforeEach(() => {
      route = {};
      purchaseRequestPriorityServiceStub = {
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
          purchaseRequestPriorityService: () => purchaseRequestPriorityServiceStub,
        },
      };
    });

    describe('Navigate to details', () => {
      it('Should call load all on init', async () => {
        // GIVEN
        purchaseRequestPriorityServiceStub.find.mockResolvedValue(purchaseRequestPrioritySample);
        route = {
          params: {
            purchaseRequestPriorityId: `${123}`,
          },
        };
        const wrapper = shallowMount(PurchaseRequestPriorityDetails, { global: mountOptions });
        const comp = wrapper.vm;
        // WHEN
        await comp.$nextTick();

        // THEN
        expect(comp.purchaseRequestPriority).toMatchObject(purchaseRequestPrioritySample);
      });
    });

    describe('Previous state', () => {
      it('Should go previous state', async () => {
        purchaseRequestPriorityServiceStub.find.mockResolvedValue(purchaseRequestPrioritySample);
        const wrapper = shallowMount(PurchaseRequestPriorityDetails, { global: mountOptions });
        const comp = wrapper.vm;
        await comp.$nextTick();

        comp.previousState();
        await comp.$nextTick();

        expect(routerGoMock).toHaveBeenCalledWith(-1);
      });
    });
  });
});
