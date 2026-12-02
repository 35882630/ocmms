import { afterEach, beforeEach, describe, expect, it, vi } from 'vitest';
import { type RouteLocation } from 'vue-router';

import { type MountingOptions, shallowMount } from '@vue/test-utils';

import AlertService from '@/shared/alert/alert.service';

import ProductionRecordDetails from './production-record-details.vue';

type ProductionRecordDetailsComponentType = InstanceType<typeof ProductionRecordDetails>;

let route: Partial<RouteLocation>;
const routerGoMock = vi.fn();

vi.mock('vue-router', () => ({
  useRoute: () => route,
  useRouter: () => ({ go: routerGoMock }),
}));

const productionRecordSample = { id: 123 };

describe('Component Tests', () => {
  let alertService: AlertService;

  afterEach(() => {
    vi.resetAllMocks();
  });

  describe('ProductionRecord Management Detail Component', () => {
    let productionRecordServiceStub: any;
    let mountOptions: MountingOptions<ProductionRecordDetailsComponentType>['global'];

    beforeEach(() => {
      route = {};
      productionRecordServiceStub = {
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
          productionRecordService: () => productionRecordServiceStub,
        },
      };
    });

    describe('Navigate to details', () => {
      it('Should call load all on init', async () => {
        // GIVEN
        productionRecordServiceStub.find.mockResolvedValue(productionRecordSample);
        route = {
          params: {
            productionRecordId: `${123}`,
          },
        };
        const wrapper = shallowMount(ProductionRecordDetails, { global: mountOptions });
        const comp = wrapper.vm;
        // WHEN
        await comp.$nextTick();

        // THEN
        expect(comp.productionRecord).toMatchObject(productionRecordSample);
      });
    });

    describe('Previous state', () => {
      it('Should go previous state', async () => {
        productionRecordServiceStub.find.mockResolvedValue(productionRecordSample);
        const wrapper = shallowMount(ProductionRecordDetails, { global: mountOptions });
        const comp = wrapper.vm;
        await comp.$nextTick();

        comp.previousState();
        await comp.$nextTick();

        expect(routerGoMock).toHaveBeenCalledWith(-1);
      });
    });
  });
});
