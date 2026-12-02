import { afterEach, beforeEach, describe, expect, it, vi } from 'vitest';
import { type RouteLocation } from 'vue-router';

import { type MountingOptions, shallowMount } from '@vue/test-utils';

import AlertService from '@/shared/alert/alert.service';

import EquipmentDetails from './equipment-details.vue';

type EquipmentDetailsComponentType = InstanceType<typeof EquipmentDetails>;

let route: Partial<RouteLocation>;
const routerGoMock = vi.fn();

vi.mock('vue-router', () => ({
  useRoute: () => route,
  useRouter: () => ({ go: routerGoMock }),
}));

const equipmentSample = { id: 123 };

describe('Component Tests', () => {
  let alertService: AlertService;

  afterEach(() => {
    vi.resetAllMocks();
  });

  describe('Equipment Management Detail Component', () => {
    let equipmentServiceStub: any;
    let mountOptions: MountingOptions<EquipmentDetailsComponentType>['global'];

    beforeEach(() => {
      route = {};
      equipmentServiceStub = {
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
          equipmentService: () => equipmentServiceStub,
        },
      };
    });

    describe('Navigate to details', () => {
      it('Should call load all on init', async () => {
        // GIVEN
        equipmentServiceStub.find.mockResolvedValue(equipmentSample);
        route = {
          params: {
            equipmentId: `${123}`,
          },
        };
        const wrapper = shallowMount(EquipmentDetails, { global: mountOptions });
        const comp = wrapper.vm;
        // WHEN
        await comp.$nextTick();

        // THEN
        expect(comp.equipment).toMatchObject(equipmentSample);
      });
    });

    describe('Previous state', () => {
      it('Should go previous state', async () => {
        equipmentServiceStub.find.mockResolvedValue(equipmentSample);
        const wrapper = shallowMount(EquipmentDetails, { global: mountOptions });
        const comp = wrapper.vm;
        await comp.$nextTick();

        comp.previousState();
        await comp.$nextTick();

        expect(routerGoMock).toHaveBeenCalledWith(-1);
      });
    });
  });
});
