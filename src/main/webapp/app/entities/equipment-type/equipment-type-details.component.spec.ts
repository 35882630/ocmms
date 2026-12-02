import { afterEach, beforeEach, describe, expect, it, vi } from 'vitest';
import { type RouteLocation } from 'vue-router';

import { type MountingOptions, shallowMount } from '@vue/test-utils';

import AlertService from '@/shared/alert/alert.service';

import EquipmentTypeDetails from './equipment-type-details.vue';

type EquipmentTypeDetailsComponentType = InstanceType<typeof EquipmentTypeDetails>;

let route: Partial<RouteLocation>;
const routerGoMock = vi.fn();

vi.mock('vue-router', () => ({
  useRoute: () => route,
  useRouter: () => ({ go: routerGoMock }),
}));

const equipmentTypeSample = { id: 123 };

describe('Component Tests', () => {
  let alertService: AlertService;

  afterEach(() => {
    vi.resetAllMocks();
  });

  describe('EquipmentType Management Detail Component', () => {
    let equipmentTypeServiceStub: any;
    let mountOptions: MountingOptions<EquipmentTypeDetailsComponentType>['global'];

    beforeEach(() => {
      route = {};
      equipmentTypeServiceStub = {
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
          equipmentTypeService: () => equipmentTypeServiceStub,
        },
      };
    });

    describe('Navigate to details', () => {
      it('Should call load all on init', async () => {
        // GIVEN
        equipmentTypeServiceStub.find.mockResolvedValue(equipmentTypeSample);
        route = {
          params: {
            equipmentTypeId: `${123}`,
          },
        };
        const wrapper = shallowMount(EquipmentTypeDetails, { global: mountOptions });
        const comp = wrapper.vm;
        // WHEN
        await comp.$nextTick();

        // THEN
        expect(comp.equipmentType).toMatchObject(equipmentTypeSample);
      });
    });

    describe('Previous state', () => {
      it('Should go previous state', async () => {
        equipmentTypeServiceStub.find.mockResolvedValue(equipmentTypeSample);
        const wrapper = shallowMount(EquipmentTypeDetails, { global: mountOptions });
        const comp = wrapper.vm;
        await comp.$nextTick();

        comp.previousState();
        await comp.$nextTick();

        expect(routerGoMock).toHaveBeenCalledWith(-1);
      });
    });
  });
});
