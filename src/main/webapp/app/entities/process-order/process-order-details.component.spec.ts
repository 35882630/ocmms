import { afterEach, beforeEach, describe, expect, it, vi } from 'vitest';
import { type RouteLocation } from 'vue-router';

import { type MountingOptions, shallowMount } from '@vue/test-utils';

import AlertService from '@/shared/alert/alert.service';

import ProcessOrderDetails from './process-order-details.vue';

type ProcessOrderDetailsComponentType = InstanceType<typeof ProcessOrderDetails>;

let route: Partial<RouteLocation>;
const routerGoMock = vi.fn();

vi.mock('vue-router', () => ({
  useRoute: () => route,
  useRouter: () => ({ go: routerGoMock }),
}));

const processOrderSample = { id: 123 };

describe('Component Tests', () => {
  let alertService: AlertService;

  afterEach(() => {
    vi.resetAllMocks();
  });

  describe('ProcessOrder Management Detail Component', () => {
    let processOrderServiceStub: any;
    let mountOptions: MountingOptions<ProcessOrderDetailsComponentType>['global'];

    beforeEach(() => {
      route = {};
      processOrderServiceStub = {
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
          processOrderService: () => processOrderServiceStub,
        },
      };
    });

    describe('Navigate to details', () => {
      it('Should call load all on init', async () => {
        // GIVEN
        processOrderServiceStub.find.mockResolvedValue(processOrderSample);
        route = {
          params: {
            processOrderId: `${123}`,
          },
        };
        const wrapper = shallowMount(ProcessOrderDetails, { global: mountOptions });
        const comp = wrapper.vm;
        // WHEN
        await comp.$nextTick();

        // THEN
        expect(comp.processOrder).toMatchObject(processOrderSample);
      });
    });

    describe('Previous state', () => {
      it('Should go previous state', async () => {
        processOrderServiceStub.find.mockResolvedValue(processOrderSample);
        const wrapper = shallowMount(ProcessOrderDetails, { global: mountOptions });
        const comp = wrapper.vm;
        await comp.$nextTick();

        comp.previousState();
        await comp.$nextTick();

        expect(routerGoMock).toHaveBeenCalledWith(-1);
      });
    });
  });
});
