import { afterEach, beforeEach, describe, expect, it, vi } from 'vitest';
import { type RouteLocation } from 'vue-router';

import { type MountingOptions, shallowMount } from '@vue/test-utils';
import dayjs from 'dayjs';

import AlertService from '@/shared/alert/alert.service';
import { DATE_TIME_LONG_FORMAT } from '@/shared/composables/date-format';

import EquipmentUpdate from './equipment-update.vue';

type EquipmentUpdateComponentType = InstanceType<typeof EquipmentUpdate>;

let route: Partial<RouteLocation>;
const routerGoMock = vi.fn();

vi.mock('vue-router', () => ({
  useRoute: () => route,
  useRouter: () => ({ go: routerGoMock }),
}));

const equipmentSample = { id: 123 };

describe('Component Tests', () => {
  let mountOptions: MountingOptions<EquipmentUpdateComponentType>['global'];
  let alertService: AlertService;

  describe('Equipment Management Update Component', () => {
    let comp: EquipmentUpdateComponentType;
    let equipmentServiceStub: any;

    beforeEach(() => {
      route = {};
      equipmentServiceStub = {
        retrieve: vi.fn(),
        find: vi.fn(),
        update: vi.fn(),
        create: vi.fn(),
      };
      equipmentServiceStub.retrieve.mockResolvedValueOnce([]);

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
          equipmentService: () => equipmentServiceStub,
          organizationService: () => ({
            retrieve: vi.fn().mockResolvedValue({}),
          }),
          plantSectionService: () => ({
            retrieve: vi.fn().mockResolvedValue({}),
          }),
          equipmentCategoryService: () => ({
            retrieve: vi.fn().mockResolvedValue({}),
          }),
          equipmentTypeService: () => ({
            retrieve: vi.fn().mockResolvedValue({}),
          }),
          plantLocationService: () => ({
            retrieve: vi.fn().mockResolvedValue({}),
          }),
          unitOfMeasureService: () => ({
            retrieve: vi.fn().mockResolvedValue({}),
          }),
          procurementInformationService: () => ({
            retrieve: vi.fn().mockResolvedValue({}),
          }),
          ehssCriticalTypeService: () => ({
            retrieve: vi.fn().mockResolvedValue({}),
          }),
          regulatoryTypeService: () => ({
            retrieve: vi.fn().mockResolvedValue({}),
          }),
          equipmentStatusService: () => ({
            retrieve: vi.fn().mockResolvedValue({}),
          }),
          organizationMemberService: () => ({
            retrieve: vi.fn().mockResolvedValue({}),
          }),
          fixedAssetService: () => ({
            retrieve: vi.fn().mockResolvedValue({}),
          }),
          materialInventoryService: () => ({
            retrieve: vi.fn().mockResolvedValue({}),
          }),
          workTaskService: () => ({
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
        const wrapper = shallowMount(EquipmentUpdate, { global: mountOptions });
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
        const wrapper = shallowMount(EquipmentUpdate, { global: mountOptions });
        comp = wrapper.vm;
        comp.equipment = equipmentSample;
        equipmentServiceStub.update.mockResolvedValue(equipmentSample);

        // WHEN
        comp.save();
        await comp.$nextTick();

        // THEN
        expect(equipmentServiceStub.update).toHaveBeenCalledWith(equipmentSample);
        expect(comp.isSaving).toEqual(false);
      });

      it('Should call create service on save for new entity', async () => {
        // GIVEN
        const entity = {};
        equipmentServiceStub.create.mockResolvedValue(entity);
        const wrapper = shallowMount(EquipmentUpdate, { global: mountOptions });
        comp = wrapper.vm;
        comp.equipment = entity;

        // WHEN
        comp.save();
        await comp.$nextTick();

        // THEN
        expect(equipmentServiceStub.create).toHaveBeenCalledWith(entity);
        expect(comp.isSaving).toEqual(false);
      });
    });

    describe('Before route enter', () => {
      it('Should retrieve data', async () => {
        // GIVEN
        equipmentServiceStub.find.mockResolvedValue(equipmentSample);
        equipmentServiceStub.retrieve.mockResolvedValue([equipmentSample]);

        // WHEN
        route = {
          params: {
            equipmentId: `${equipmentSample.id}`,
          },
        };
        const wrapper = shallowMount(EquipmentUpdate, { global: mountOptions });
        comp = wrapper.vm;
        await comp.$nextTick();

        // THEN
        expect(comp.equipment).toMatchObject(equipmentSample);
      });
    });

    describe('Previous state', () => {
      it('Should go previous state', async () => {
        equipmentServiceStub.find.mockResolvedValue(equipmentSample);
        const wrapper = shallowMount(EquipmentUpdate, { global: mountOptions });
        comp = wrapper.vm;
        await comp.$nextTick();

        comp.previousState();
        await comp.$nextTick();

        expect(routerGoMock).toHaveBeenCalledWith(-1);
      });
    });
  });
});
