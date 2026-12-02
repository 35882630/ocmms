import { beforeEach, describe, expect, it, vi } from 'vitest';

import { type MountingOptions, shallowMount } from '@vue/test-utils';

import AlertService from '@/shared/alert/alert.service';

import EquipmentMaintenancePlan from './equipment-maintenance-plan.vue';

type EquipmentMaintenancePlanComponentType = InstanceType<typeof EquipmentMaintenancePlan>;

const bModalStub = {
  render: () => {},
  methods: {
    hide: () => {},
    show: () => {},
  },
};

describe('Component Tests', () => {
  let alertService: AlertService;

  describe('EquipmentMaintenancePlan Management Component', () => {
    let equipmentMaintenancePlanServiceStub: any;
    let mountOptions: MountingOptions<EquipmentMaintenancePlanComponentType>['global'];

    beforeEach(() => {
      equipmentMaintenancePlanServiceStub = {
        retrieve: vi.fn(),
        delete: vi.fn(),
      };
      equipmentMaintenancePlanServiceStub.retrieve.mockResolvedValue({ headers: {} });

      alertService = new AlertService({
        i18n: { t: vi.fn() } as any,
        toast: {
          create: vi.fn(),
        } as any,
      });

      mountOptions = {
        stubs: {
          bModal: bModalStub as any,
          'font-awesome-icon': true,
          'b-badge': true,
          'b-button': true,
          'router-link': true,
        },
        directives: {
          'b-modal': {},
        },
        provide: {
          alertService,
          equipmentMaintenancePlanService: () => equipmentMaintenancePlanServiceStub,
        },
      };
    });

    describe('Mount', () => {
      it('Should call load all on init', async () => {
        // GIVEN
        equipmentMaintenancePlanServiceStub.retrieve.mockResolvedValue({ headers: {}, data: [{ id: 123 }] });

        // WHEN
        const wrapper = shallowMount(EquipmentMaintenancePlan, { global: mountOptions });
        const comp = wrapper.vm;
        await comp.$nextTick();

        // THEN
        expect(equipmentMaintenancePlanServiceStub.retrieve).toHaveBeenCalledOnce();
        expect(comp.equipmentMaintenancePlans[0]).toEqual(expect.objectContaining({ id: 123 }));
      });
    });
    describe('Handles', () => {
      let comp: EquipmentMaintenancePlanComponentType;

      beforeEach(async () => {
        const wrapper = shallowMount(EquipmentMaintenancePlan, { global: mountOptions });
        comp = wrapper.vm;
        await comp.$nextTick();
        equipmentMaintenancePlanServiceStub.retrieve.mockReset();
        equipmentMaintenancePlanServiceStub.retrieve.mockResolvedValue({ headers: {}, data: [] });
      });

      it('Should call delete service on confirmDelete', async () => {
        // GIVEN
        equipmentMaintenancePlanServiceStub.delete.mockResolvedValue({});

        // WHEN
        comp.prepareRemove({ id: 123 });

        comp.removeEquipmentMaintenancePlan();
        await comp.$nextTick(); // clear components

        // THEN
        expect(equipmentMaintenancePlanServiceStub.delete).toHaveBeenCalled();

        // THEN
        await comp.$nextTick(); // handle component clear watch
        expect(equipmentMaintenancePlanServiceStub.retrieve).toHaveBeenCalledTimes(1);
      });
    });
  });
});
