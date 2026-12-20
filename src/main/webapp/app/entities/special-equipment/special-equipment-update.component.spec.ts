import { afterEach, beforeEach, describe, expect, it, vi } from 'vitest';
import { type RouteLocation } from 'vue-router';

import { type MountingOptions, shallowMount } from '@vue/test-utils';
import dayjs from 'dayjs';

import AlertService from '@/shared/alert/alert.service';
import { DATE_TIME_LONG_FORMAT } from '@/shared/composables/date-format';

import SpecialEquipmentUpdate from './special-equipment-update.vue';

type SpecialEquipmentUpdateComponentType = InstanceType<typeof SpecialEquipmentUpdate>;

let route: Partial<RouteLocation>;
const routerGoMock = vi.fn();

vi.mock('vue-router', () => ({
  useRoute: () => route,
  useRouter: () => ({ go: routerGoMock }),
}));

const specialEquipmentSample = { id: 123 };

describe('Component Tests', () => {
  let mountOptions: MountingOptions<SpecialEquipmentUpdateComponentType>['global'];
  let alertService: AlertService;

  describe('SpecialEquipment Management Update Component', () => {
    let comp: SpecialEquipmentUpdateComponentType;
    let specialEquipmentServiceStub: any;

    beforeEach(() => {
      route = {};
      specialEquipmentServiceStub = {
        retrieve: vi.fn(),
        find: vi.fn(),
        update: vi.fn(),
        create: vi.fn(),
      };
      specialEquipmentServiceStub.retrieve.mockResolvedValueOnce([]);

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
          specialEquipmentService: () => specialEquipmentServiceStub,
        },
      };
    });

    afterEach(() => {
      vi.resetAllMocks();
    });

    describe('load', () => {
      beforeEach(() => {
        const wrapper = shallowMount(SpecialEquipmentUpdate, { global: mountOptions });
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
        const wrapper = shallowMount(SpecialEquipmentUpdate, { global: mountOptions });
        comp = wrapper.vm;
        comp.specialEquipment = specialEquipmentSample;
        specialEquipmentServiceStub.update.mockResolvedValue(specialEquipmentSample);

        // WHEN
        comp.save();
        await comp.$nextTick();

        // THEN
        expect(specialEquipmentServiceStub.update).toHaveBeenCalledWith(specialEquipmentSample);
        expect(comp.isSaving).toEqual(false);
      });

      it('Should call create service on save for new entity', async () => {
        // GIVEN
        const entity = {};
        specialEquipmentServiceStub.create.mockResolvedValue(entity);
        const wrapper = shallowMount(SpecialEquipmentUpdate, { global: mountOptions });
        comp = wrapper.vm;
        comp.specialEquipment = entity;

        // WHEN
        comp.save();
        await comp.$nextTick();

        // THEN
        expect(specialEquipmentServiceStub.create).toHaveBeenCalledWith(entity);
        expect(comp.isSaving).toEqual(false);
      });
    });

    describe('Before route enter', () => {
      it('Should retrieve data', async () => {
        // GIVEN
        specialEquipmentServiceStub.find.mockResolvedValue(specialEquipmentSample);
        specialEquipmentServiceStub.retrieve.mockResolvedValue([specialEquipmentSample]);

        // WHEN
        route = {
          params: {
            specialEquipmentId: `${specialEquipmentSample.id}`,
          },
        };
        const wrapper = shallowMount(SpecialEquipmentUpdate, { global: mountOptions });
        comp = wrapper.vm;
        await comp.$nextTick();

        // THEN
        expect(comp.specialEquipment).toMatchObject(specialEquipmentSample);
      });
    });

    describe('Previous state', () => {
      it('Should go previous state', async () => {
        specialEquipmentServiceStub.find.mockResolvedValue(specialEquipmentSample);
        const wrapper = shallowMount(SpecialEquipmentUpdate, { global: mountOptions });
        comp = wrapper.vm;
        await comp.$nextTick();

        comp.previousState();
        await comp.$nextTick();

        expect(routerGoMock).toHaveBeenCalledWith(-1);
      });
    });
  });
});
