import { afterEach, beforeEach, describe, expect, it, vi } from 'vitest';
import { type RouteLocation } from 'vue-router';

import { type MountingOptions, shallowMount } from '@vue/test-utils';

import AlertService from '@/shared/alert/alert.service';

import ProductGradeDetails from './product-grade-details.vue';

type ProductGradeDetailsComponentType = InstanceType<typeof ProductGradeDetails>;

let route: Partial<RouteLocation>;
const routerGoMock = vi.fn();

vi.mock('vue-router', () => ({
  useRoute: () => route,
  useRouter: () => ({ go: routerGoMock }),
}));

const productGradeSample = { id: 123 };

describe('Component Tests', () => {
  let alertService: AlertService;

  afterEach(() => {
    vi.resetAllMocks();
  });

  describe('ProductGrade Management Detail Component', () => {
    let productGradeServiceStub: any;
    let mountOptions: MountingOptions<ProductGradeDetailsComponentType>['global'];

    beforeEach(() => {
      route = {};
      productGradeServiceStub = {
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
          productGradeService: () => productGradeServiceStub,
        },
      };
    });

    describe('Navigate to details', () => {
      it('Should call load all on init', async () => {
        // GIVEN
        productGradeServiceStub.find.mockResolvedValue(productGradeSample);
        route = {
          params: {
            productGradeId: `${123}`,
          },
        };
        const wrapper = shallowMount(ProductGradeDetails, { global: mountOptions });
        const comp = wrapper.vm;
        // WHEN
        await comp.$nextTick();

        // THEN
        expect(comp.productGrade).toMatchObject(productGradeSample);
      });
    });

    describe('Previous state', () => {
      it('Should go previous state', async () => {
        productGradeServiceStub.find.mockResolvedValue(productGradeSample);
        const wrapper = shallowMount(ProductGradeDetails, { global: mountOptions });
        const comp = wrapper.vm;
        await comp.$nextTick();

        comp.previousState();
        await comp.$nextTick();

        expect(routerGoMock).toHaveBeenCalledWith(-1);
      });
    });
  });
});
