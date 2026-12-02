import { afterEach, beforeEach, describe, expect, it, vi } from 'vitest';
import { type RouteLocation } from 'vue-router';

import { type MountingOptions, shallowMount } from '@vue/test-utils';

import AlertService from '@/shared/alert/alert.service';

import EquipmentMaintenancePlanDetails from './equipment-maintenance-plan-details.vue';

type EquipmentMaintenancePlanDetailsComponentType = InstanceType<typeof EquipmentMaintenancePlanDetails>;

let route: Partial<RouteLocation>;
const routerGoMock = vi.fn();

vi.mock('vue-router', () => ({
  useRoute: () => route,
  useRouter: () => ({ go: routerGoMock }),
}));

const equipmentMaintenancePlanSample = { id: 123 };

describe('Component Tests', () => {
  let alertService: AlertService;

  afterEach(() => {
    vi.resetAllMocks();
  });

  describe('EquipmentMaintenancePlan Management Detail Component', () => {
    let equipmentMaintenancePlanServiceStub: any;
    let mountOptions: MountingOptions<EquipmentMaintenancePlanDetailsComponentType>['global'];

    beforeEach(() => {
      route = {};
      equipmentMaintenancePlanServiceStub = {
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
          equipmentMaintenancePlanService: () => equipmentMaintenancePlanServiceStub,
        },
      };
    });

    describe('Navigate to details', () => {
      it('Should call load all on init', async () => {
        // GIVEN
        equipmentMaintenancePlanServiceStub.find.mockResolvedValue(equipmentMaintenancePlanSample);
        route = {
          params: {
            equipmentMaintenancePlanId: `${123}`,
          },
        };
        const wrapper = shallowMount(EquipmentMaintenancePlanDetails, { global: mountOptions });
        const comp = wrapper.vm;
        // WHEN
        await comp.$nextTick();

        // THEN
        expect(comp.equipmentMaintenancePlan).toMatchObject(equipmentMaintenancePlanSample);
      });
    });

    describe('Previous state', () => {
      it('Should go previous state', async () => {
        equipmentMaintenancePlanServiceStub.find.mockResolvedValue(equipmentMaintenancePlanSample);
        const wrapper = shallowMount(EquipmentMaintenancePlanDetails, { global: mountOptions });
        const comp = wrapper.vm;
        await comp.$nextTick();

        comp.previousState();
        await comp.$nextTick();

        expect(routerGoMock).toHaveBeenCalledWith(-1);
      });
    });
  });
});
