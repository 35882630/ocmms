import { afterEach, beforeEach, describe, expect, it, vi } from 'vitest';
import { type RouteLocation } from 'vue-router';

import { type MountingOptions, shallowMount } from '@vue/test-utils';

import AlertService from '@/shared/alert/alert.service';

import ProductLabelTemplateDetails from './product-label-template-details.vue';

type ProductLabelTemplateDetailsComponentType = InstanceType<typeof ProductLabelTemplateDetails>;

let route: Partial<RouteLocation>;
const routerGoMock = vi.fn();

vi.mock('vue-router', () => ({
  useRoute: () => route,
  useRouter: () => ({ go: routerGoMock }),
}));

const productLabelTemplateSample = { id: 123 };

describe('Component Tests', () => {
  let alertService: AlertService;

  afterEach(() => {
    vi.resetAllMocks();
  });

  describe('ProductLabelTemplate Management Detail Component', () => {
    let productLabelTemplateServiceStub: any;
    let mountOptions: MountingOptions<ProductLabelTemplateDetailsComponentType>['global'];

    beforeEach(() => {
      route = {};
      productLabelTemplateServiceStub = {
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
          productLabelTemplateService: () => productLabelTemplateServiceStub,
        },
      };
    });

    describe('Navigate to details', () => {
      it('Should call load all on init', async () => {
        // GIVEN
        productLabelTemplateServiceStub.find.mockResolvedValue(productLabelTemplateSample);
        route = {
          params: {
            productLabelTemplateId: `${123}`,
          },
        };
        const wrapper = shallowMount(ProductLabelTemplateDetails, { global: mountOptions });
        const comp = wrapper.vm;
        // WHEN
        await comp.$nextTick();

        // THEN
        expect(comp.productLabelTemplate).toMatchObject(productLabelTemplateSample);
      });
    });

    describe('Previous state', () => {
      it('Should go previous state', async () => {
        productLabelTemplateServiceStub.find.mockResolvedValue(productLabelTemplateSample);
        const wrapper = shallowMount(ProductLabelTemplateDetails, { global: mountOptions });
        const comp = wrapper.vm;
        await comp.$nextTick();

        comp.previousState();
        await comp.$nextTick();

        expect(routerGoMock).toHaveBeenCalledWith(-1);
      });
    });
  });
});
