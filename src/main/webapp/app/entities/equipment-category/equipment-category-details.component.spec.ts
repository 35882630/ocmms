import { afterEach, beforeEach, describe, expect, it, vi } from 'vitest';
import { type RouteLocation } from 'vue-router';

import { type MountingOptions, shallowMount } from '@vue/test-utils';

import AlertService from '@/shared/alert/alert.service';

import EquipmentCategoryDetails from './equipment-category-details.vue';

type EquipmentCategoryDetailsComponentType = InstanceType<typeof EquipmentCategoryDetails>;

let route: Partial<RouteLocation>;
const routerGoMock = vi.fn();

vi.mock('vue-router', () => ({
  useRoute: () => route,
  useRouter: () => ({ go: routerGoMock }),
}));

const equipmentCategorySample = { id: 123 };

describe('Component Tests', () => {
  let alertService: AlertService;

  afterEach(() => {
    vi.resetAllMocks();
  });

  describe('EquipmentCategory Management Detail Component', () => {
    let equipmentCategoryServiceStub: any;
    let mountOptions: MountingOptions<EquipmentCategoryDetailsComponentType>['global'];

    beforeEach(() => {
      route = {};
      equipmentCategoryServiceStub = {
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
          equipmentCategoryService: () => equipmentCategoryServiceStub,
        },
      };
    });

    describe('Navigate to details', () => {
      it('Should call load all on init', async () => {
        // GIVEN
        equipmentCategoryServiceStub.find.mockResolvedValue(equipmentCategorySample);
        route = {
          params: {
            equipmentCategoryId: `${123}`,
          },
        };
        const wrapper = shallowMount(EquipmentCategoryDetails, { global: mountOptions });
        const comp = wrapper.vm;
        // WHEN
        await comp.$nextTick();

        // THEN
        expect(comp.equipmentCategory).toMatchObject(equipmentCategorySample);
      });
    });

    describe('Previous state', () => {
      it('Should go previous state', async () => {
        equipmentCategoryServiceStub.find.mockResolvedValue(equipmentCategorySample);
        const wrapper = shallowMount(EquipmentCategoryDetails, { global: mountOptions });
        const comp = wrapper.vm;
        await comp.$nextTick();

        comp.previousState();
        await comp.$nextTick();

        expect(routerGoMock).toHaveBeenCalledWith(-1);
      });
    });
  });
});
