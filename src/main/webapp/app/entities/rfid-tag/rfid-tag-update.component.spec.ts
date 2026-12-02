import { afterEach, beforeEach, describe, expect, it, vi } from 'vitest';
import { type RouteLocation } from 'vue-router';

import { type MountingOptions, shallowMount } from '@vue/test-utils';
import dayjs from 'dayjs';

import AlertService from '@/shared/alert/alert.service';
import { DATE_TIME_LONG_FORMAT } from '@/shared/composables/date-format';

import RfidTagUpdate from './rfid-tag-update.vue';

type RfidTagUpdateComponentType = InstanceType<typeof RfidTagUpdate>;

let route: Partial<RouteLocation>;
const routerGoMock = vi.fn();

vi.mock('vue-router', () => ({
  useRoute: () => route,
  useRouter: () => ({ go: routerGoMock }),
}));

const rfidTagSample = { id: 123 };

describe('Component Tests', () => {
  let mountOptions: MountingOptions<RfidTagUpdateComponentType>['global'];
  let alertService: AlertService;

  describe('RfidTag Management Update Component', () => {
    let comp: RfidTagUpdateComponentType;
    let rfidTagServiceStub: any;

    beforeEach(() => {
      route = {};
      rfidTagServiceStub = {
        retrieve: vi.fn(),
        find: vi.fn(),
        update: vi.fn(),
        create: vi.fn(),
      };
      rfidTagServiceStub.retrieve.mockResolvedValueOnce([]);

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
          rfidTagService: () => rfidTagServiceStub,
          equipmentService: () => ({
            retrieve: vi.fn().mockResolvedValue({}),
          }),
          materialInventoryService: () => ({
            retrieve: vi.fn().mockResolvedValue({}),
          }),
          fixedAssetService: () => ({
            retrieve: vi.fn().mockResolvedValue({}),
          }),
          functionalLocationService: () => ({
            retrieve: vi.fn().mockResolvedValue({}),
          }),
          warehouseService: () => ({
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
        const wrapper = shallowMount(RfidTagUpdate, { global: mountOptions });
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
        const wrapper = shallowMount(RfidTagUpdate, { global: mountOptions });
        comp = wrapper.vm;
        comp.rfidTag = rfidTagSample;
        rfidTagServiceStub.update.mockResolvedValue(rfidTagSample);

        // WHEN
        comp.save();
        await comp.$nextTick();

        // THEN
        expect(rfidTagServiceStub.update).toHaveBeenCalledWith(rfidTagSample);
        expect(comp.isSaving).toEqual(false);
      });

      it('Should call create service on save for new entity', async () => {
        // GIVEN
        const entity = {};
        rfidTagServiceStub.create.mockResolvedValue(entity);
        const wrapper = shallowMount(RfidTagUpdate, { global: mountOptions });
        comp = wrapper.vm;
        comp.rfidTag = entity;

        // WHEN
        comp.save();
        await comp.$nextTick();

        // THEN
        expect(rfidTagServiceStub.create).toHaveBeenCalledWith(entity);
        expect(comp.isSaving).toEqual(false);
      });
    });

    describe('Before route enter', () => {
      it('Should retrieve data', async () => {
        // GIVEN
        rfidTagServiceStub.find.mockResolvedValue(rfidTagSample);
        rfidTagServiceStub.retrieve.mockResolvedValue([rfidTagSample]);

        // WHEN
        route = {
          params: {
            rfidTagId: `${rfidTagSample.id}`,
          },
        };
        const wrapper = shallowMount(RfidTagUpdate, { global: mountOptions });
        comp = wrapper.vm;
        await comp.$nextTick();

        // THEN
        expect(comp.rfidTag).toMatchObject(rfidTagSample);
      });
    });

    describe('Previous state', () => {
      it('Should go previous state', async () => {
        rfidTagServiceStub.find.mockResolvedValue(rfidTagSample);
        const wrapper = shallowMount(RfidTagUpdate, { global: mountOptions });
        comp = wrapper.vm;
        await comp.$nextTick();

        comp.previousState();
        await comp.$nextTick();

        expect(routerGoMock).toHaveBeenCalledWith(-1);
      });
    });
  });
});
