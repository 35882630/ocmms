import { afterEach, beforeEach, describe, expect, it, vi } from 'vitest';
import { type RouteLocation } from 'vue-router';

import { type MountingOptions, shallowMount } from '@vue/test-utils';

import AlertService from '@/shared/alert/alert.service';

import EquipmentStatusDetails from './equipment-status-details.vue';

type EquipmentStatusDetailsComponentType = InstanceType<typeof EquipmentStatusDetails>;

let route: Partial<RouteLocation>;
const routerGoMock = vi.fn();

vi.mock('vue-router', () => ({
  useRoute: () => route,
  useRouter: () => ({ go: routerGoMock }),
}));

const equipmentStatusSample = { id: 123 };

describe('Component Tests', () => {
  let alertService: AlertService;

  afterEach(() => {
    vi.resetAllMocks();
  });

  describe('EquipmentStatus Management Detail Component', () => {
    let equipmentStatusServiceStub: any;
    let mountOptions: MountingOptions<EquipmentStatusDetailsComponentType>['global'];

    beforeEach(() => {
      route = {};
      equipmentStatusServiceStub = {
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
          equipmentStatusService: () => equipmentStatusServiceStub,
        },
      };
    });

    describe('Navigate to details', () => {
      it('Should call load all on init', async () => {
        // GIVEN
        equipmentStatusServiceStub.find.mockResolvedValue(equipmentStatusSample);
        route = {
          params: {
            equipmentStatusId: `${123}`,
          },
        };
        const wrapper = shallowMount(EquipmentStatusDetails, { global: mountOptions });
        const comp = wrapper.vm;
        // WHEN
        await comp.$nextTick();

        // THEN
        expect(comp.equipmentStatus).toMatchObject(equipmentStatusSample);
      });
    });

    describe('Previous state', () => {
      it('Should go previous state', async () => {
        equipmentStatusServiceStub.find.mockResolvedValue(equipmentStatusSample);
        const wrapper = shallowMount(EquipmentStatusDetails, { global: mountOptions });
        const comp = wrapper.vm;
        await comp.$nextTick();

        comp.previousState();
        await comp.$nextTick();

        expect(routerGoMock).toHaveBeenCalledWith(-1);
      });
    });
  });
});
