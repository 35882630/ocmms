import { afterEach, beforeEach, describe, expect, it, vi } from 'vitest';
import { type RouteLocation } from 'vue-router';

import { type MountingOptions, shallowMount } from '@vue/test-utils';

import AlertService from '@/shared/alert/alert.service';

import SpecialEquipmentDetails from './special-equipment-details.vue';

type SpecialEquipmentDetailsComponentType = InstanceType<typeof SpecialEquipmentDetails>;

let route: Partial<RouteLocation>;
const routerGoMock = vi.fn();

vi.mock('vue-router', () => ({
  useRoute: () => route,
  useRouter: () => ({ go: routerGoMock }),
}));

const specialEquipmentSample = { id: 123 };

describe('Component Tests', () => {
  let alertService: AlertService;

  afterEach(() => {
    vi.resetAllMocks();
  });

  describe('SpecialEquipment Management Detail Component', () => {
    let specialEquipmentServiceStub: any;
    let mountOptions: MountingOptions<SpecialEquipmentDetailsComponentType>['global'];

    beforeEach(() => {
      route = {};
      specialEquipmentServiceStub = {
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
          specialEquipmentService: () => specialEquipmentServiceStub,
        },
      };
    });

    describe('Navigate to details', () => {
      it('Should call load all on init', async () => {
        // GIVEN
        specialEquipmentServiceStub.find.mockResolvedValue(specialEquipmentSample);
        route = {
          params: {
            specialEquipmentId: `${123}`,
          },
        };
        const wrapper = shallowMount(SpecialEquipmentDetails, { global: mountOptions });
        const comp = wrapper.vm;
        // WHEN
        await comp.$nextTick();

        // THEN
        expect(comp.specialEquipment).toMatchObject(specialEquipmentSample);
      });
    });

    describe('Previous state', () => {
      it('Should go previous state', async () => {
        specialEquipmentServiceStub.find.mockResolvedValue(specialEquipmentSample);
        const wrapper = shallowMount(SpecialEquipmentDetails, { global: mountOptions });
        const comp = wrapper.vm;
        await comp.$nextTick();

        comp.previousState();
        await comp.$nextTick();

        expect(routerGoMock).toHaveBeenCalledWith(-1);
      });
    });
  });
});
