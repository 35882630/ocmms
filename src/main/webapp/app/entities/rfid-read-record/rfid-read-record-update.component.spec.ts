import { afterEach, beforeEach, describe, expect, it, vi } from 'vitest';
import { type RouteLocation } from 'vue-router';

import { type MountingOptions, shallowMount } from '@vue/test-utils';
import dayjs from 'dayjs';

import AlertService from '@/shared/alert/alert.service';
import { DATE_TIME_LONG_FORMAT } from '@/shared/composables/date-format';

import RfidReadRecordUpdate from './rfid-read-record-update.vue';

type RfidReadRecordUpdateComponentType = InstanceType<typeof RfidReadRecordUpdate>;

let route: Partial<RouteLocation>;
const routerGoMock = vi.fn();

vi.mock('vue-router', () => ({
  useRoute: () => route,
  useRouter: () => ({ go: routerGoMock }),
}));

const rfidReadRecordSample = { id: 123 };

describe('Component Tests', () => {
  let mountOptions: MountingOptions<RfidReadRecordUpdateComponentType>['global'];
  let alertService: AlertService;

  describe('RfidReadRecord Management Update Component', () => {
    let comp: RfidReadRecordUpdateComponentType;
    let rfidReadRecordServiceStub: any;

    beforeEach(() => {
      route = {};
      rfidReadRecordServiceStub = {
        retrieve: vi.fn(),
        find: vi.fn(),
        update: vi.fn(),
        create: vi.fn(),
      };
      rfidReadRecordServiceStub.retrieve.mockResolvedValueOnce([]);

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
          rfidReadRecordService: () => rfidReadRecordServiceStub,
          rfidTagService: () => ({
            retrieve: vi.fn().mockResolvedValue({}),
          }),
          functionalLocationService: () => ({
            retrieve: vi.fn().mockResolvedValue({}),
          }),
          warehouseService: () => ({
            retrieve: vi.fn().mockResolvedValue({}),
          }),
          rfidReaderTerminalService: () => ({
            retrieve: vi.fn().mockResolvedValue({}),
          }),
          equipmentService: () => ({
            retrieve: vi.fn().mockResolvedValue({}),
          }),
          organizationMemberService: () => ({
            retrieve: vi.fn().mockResolvedValue({}),
          }),
          accessControlDoorService: () => ({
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
        const wrapper = shallowMount(RfidReadRecordUpdate, { global: mountOptions });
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
        const wrapper = shallowMount(RfidReadRecordUpdate, { global: mountOptions });
        comp = wrapper.vm;
        comp.rfidReadRecord = rfidReadRecordSample;
        rfidReadRecordServiceStub.update.mockResolvedValue(rfidReadRecordSample);

        // WHEN
        comp.save();
        await comp.$nextTick();

        // THEN
        expect(rfidReadRecordServiceStub.update).toHaveBeenCalledWith(rfidReadRecordSample);
        expect(comp.isSaving).toEqual(false);
      });

      it('Should call create service on save for new entity', async () => {
        // GIVEN
        const entity = {};
        rfidReadRecordServiceStub.create.mockResolvedValue(entity);
        const wrapper = shallowMount(RfidReadRecordUpdate, { global: mountOptions });
        comp = wrapper.vm;
        comp.rfidReadRecord = entity;

        // WHEN
        comp.save();
        await comp.$nextTick();

        // THEN
        expect(rfidReadRecordServiceStub.create).toHaveBeenCalledWith(entity);
        expect(comp.isSaving).toEqual(false);
      });
    });

    describe('Before route enter', () => {
      it('Should retrieve data', async () => {
        // GIVEN
        rfidReadRecordServiceStub.find.mockResolvedValue(rfidReadRecordSample);
        rfidReadRecordServiceStub.retrieve.mockResolvedValue([rfidReadRecordSample]);

        // WHEN
        route = {
          params: {
            rfidReadRecordId: `${rfidReadRecordSample.id}`,
          },
        };
        const wrapper = shallowMount(RfidReadRecordUpdate, { global: mountOptions });
        comp = wrapper.vm;
        await comp.$nextTick();

        // THEN
        expect(comp.rfidReadRecord).toMatchObject(rfidReadRecordSample);
      });
    });

    describe('Previous state', () => {
      it('Should go previous state', async () => {
        rfidReadRecordServiceStub.find.mockResolvedValue(rfidReadRecordSample);
        const wrapper = shallowMount(RfidReadRecordUpdate, { global: mountOptions });
        comp = wrapper.vm;
        await comp.$nextTick();

        comp.previousState();
        await comp.$nextTick();

        expect(routerGoMock).toHaveBeenCalledWith(-1);
      });
    });
  });
});
