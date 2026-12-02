import { afterEach, beforeEach, describe, expect, it, vi } from 'vitest';
import { type RouteLocation } from 'vue-router';

import { type MountingOptions, shallowMount } from '@vue/test-utils';

import AlertService from '@/shared/alert/alert.service';

import MaterialCategoryDetails from './material-category-details.vue';

type MaterialCategoryDetailsComponentType = InstanceType<typeof MaterialCategoryDetails>;

let route: Partial<RouteLocation>;
const routerGoMock = vi.fn();

vi.mock('vue-router', () => ({
  useRoute: () => route,
  useRouter: () => ({ go: routerGoMock }),
}));

const materialCategorySample = { id: 123 };

describe('Component Tests', () => {
  let alertService: AlertService;

  afterEach(() => {
    vi.resetAllMocks();
  });

  describe('MaterialCategory Management Detail Component', () => {
    let materialCategoryServiceStub: any;
    let mountOptions: MountingOptions<MaterialCategoryDetailsComponentType>['global'];

    beforeEach(() => {
      route = {};
      materialCategoryServiceStub = {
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
          materialCategoryService: () => materialCategoryServiceStub,
        },
      };
    });

    describe('Navigate to details', () => {
      it('Should call load all on init', async () => {
        // GIVEN
        materialCategoryServiceStub.find.mockResolvedValue(materialCategorySample);
        route = {
          params: {
            materialCategoryId: `${123}`,
          },
        };
        const wrapper = shallowMount(MaterialCategoryDetails, { global: mountOptions });
        const comp = wrapper.vm;
        // WHEN
        await comp.$nextTick();

        // THEN
        expect(comp.materialCategory).toMatchObject(materialCategorySample);
      });
    });

    describe('Previous state', () => {
      it('Should go previous state', async () => {
        materialCategoryServiceStub.find.mockResolvedValue(materialCategorySample);
        const wrapper = shallowMount(MaterialCategoryDetails, { global: mountOptions });
        const comp = wrapper.vm;
        await comp.$nextTick();

        comp.previousState();
        await comp.$nextTick();

        expect(routerGoMock).toHaveBeenCalledWith(-1);
      });
    });
  });
});
