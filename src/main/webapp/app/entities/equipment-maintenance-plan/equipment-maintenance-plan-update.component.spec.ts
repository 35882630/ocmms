import { afterEach, beforeEach, describe, expect, it, vi } from 'vitest';
import { type RouteLocation } from 'vue-router';

import { type MountingOptions, shallowMount } from '@vue/test-utils';
import dayjs from 'dayjs';

import AlertService from '@/shared/alert/alert.service';
import { DATE_TIME_LONG_FORMAT } from '@/shared/composables/date-format';

import EquipmentMaintenancePlanUpdate from './equipment-maintenance-plan-update.vue';

type EquipmentMaintenancePlanUpdateComponentType = InstanceType<typeof EquipmentMaintenancePlanUpdate>;

let route: Partial<RouteLocation>;
const routerGoMock = vi.fn();

vi.mock('vue-router', () => ({
  useRoute: () => route,
  useRouter: () => ({ go: routerGoMock }),
}));

const equipmentMaintenancePlanSample = { id: 123 };

describe('Component Tests', () => {
  let mountOptions: MountingOptions<EquipmentMaintenancePlanUpdateComponentType>['global'];
  let alertService: AlertService;

  describe('EquipmentMaintenancePlan Management Update Component', () => {
    let comp: EquipmentMaintenancePlanUpdateComponentType;
    let equipmentMaintenancePlanServiceStub: any;

    beforeEach(() => {
      route = {};
      equipmentMaintenancePlanServiceStub = {
        retrieve: vi.fn(),
        find: vi.fn(),
        update: vi.fn(),
        create: vi.fn(),
      };
      equipmentMaintenancePlanServiceStub.retrieve.mockResolvedValueOnce([]);

      alertService = new AlertService({
        i18n: { t: vi.fn() } as any,
        toast: {
          create: vi.fn(),
        } as any,
      });

      mountOptions = {
        stubs: {
          'font-awesome-icon': true,
          'b-input-group': true,
          'b-input-group-prepend': true,
          'b-form-datepicker': true,
          'b-form-input': true,
        },
        provide: {
          alertService,
          equipmentMaintenancePlanService: () => equipmentMaintenancePlanServiceStub,
          equipmentService: () => ({
            retrieve: vi.fn().mockResolvedValue({}),
          }),
          inspectionStandardService: () => ({
            retrieve: vi.fn().mockResolvedValue({}),
          }),
          maintenanceStandardService: () => ({
            retrieve: vi.fn().mockResolvedValue({}),
          }),
          maintenanceConditionRuleService: () => ({
            retrieve: vi.fn().mockResolvedValue({}),
          }),
          overhaulStandardService: () => ({
            retrieve: vi.fn().mockResolvedValue({}),
          }),
          organizationMemberService: () => ({
            retrieve: vi.fn().mockResolvedValue({}),
          }),
        },
      };
    });

    afterEach(() => {
      vi.resetAllMocks();
    });

    describe('load', () => {
      beforeEach(() => {
        const wrapper = shallowMount(EquipmentMaintenancePlanUpdate, { global: mountOptions });
        comp = wrapper.vm;
      });
      it('Should convert date from string', () => {
        // GIVEN
        const date = new Date('2019-10-15T11:42:02Z');

        // WHEN
        const convertedDate = comp.convertDateTimeFromServer(date);

        // THEN
        expect(convertedDate).toEqual(dayjs(date).format(DATE_TIME_LONG_FORMAT));
      });

      it('Should not convert date if date is not present', () => {
        expect(comp.convertDateTimeFromServer(null)).toBeNull();
      });
    });

    describe('save', () => {
      it('Should call update service on save for existing entity', async () => {
        // GIVEN
        const wrapper = shallowMount(EquipmentMaintenancePlanUpdate, { global: mountOptions });
        comp = wrapper.vm;
        comp.equipmentMaintenancePlan = equipmentMaintenancePlanSample;
        equipmentMaintenancePlanServiceStub.update.mockResolvedValue(equipmentMaintenancePlanSample);

        // WHEN
        comp.save();
        await comp.$nextTick();

        // THEN
        expect(equipmentMaintenancePlanServiceStub.update).toHaveBeenCalledWith(equipmentMaintenancePlanSample);
        expect(comp.isSaving).toEqual(false);
      });

      it('Should call create service on save for new entity', async () => {
        // GIVEN
        const entity = {};
        equipmentMaintenancePlanServiceStub.create.mockResolvedValue(entity);
        const wrapper = shallowMount(EquipmentMaintenancePlanUpdate, { global: mountOptions });
        comp = wrapper.vm;
        comp.equipmentMaintenancePlan = entity;

        // WHEN
        comp.save();
        await comp.$nextTick();

        // THEN
        expect(equipmentMaintenancePlanServiceStub.create).toHaveBeenCalledWith(entity);
        expect(comp.isSaving).toEqual(false);
      });
    });

    describe('Before route enter', () => {
      it('Should retrieve data', async () => {
        // GIVEN
        equipmentMaintenancePlanServiceStub.find.mockResolvedValue(equipmentMaintenancePlanSample);
        equipmentMaintenancePlanServiceStub.retrieve.mockResolvedValue([equipmentMaintenancePlanSample]);

        // WHEN
        route = {
          params: {
            equipmentMaintenancePlanId: `${equipmentMaintenancePlanSample.id}`,
          },
        };
        const wrapper = shallowMount(EquipmentMaintenancePlanUpdate, { global: mountOptions });
        comp = wrapper.vm;
        await comp.$nextTick();

        // THEN
        expect(comp.equipmentMaintenancePlan).toMatchObject(equipmentMaintenancePlanSample);
      });
    });

    describe('Previous state', () => {
      it('Should go previous state', async () => {
        equipmentMaintenancePlanServiceStub.find.mockResolvedValue(equipmentMaintenancePlanSample);
        const wrapper = shallowMount(EquipmentMaintenancePlanUpdate, { global: mountOptions });
        comp = wrapper.vm;
        await comp.$nextTick();

        comp.previousState();
        await comp.$nextTick();

        expect(routerGoMock).toHaveBeenCalledWith(-1);
      });
    });
  });
});
