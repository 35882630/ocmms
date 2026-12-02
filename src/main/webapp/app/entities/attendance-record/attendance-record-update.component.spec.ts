import { afterEach, beforeEach, describe, expect, it, vi } from 'vitest';
import { type RouteLocation } from 'vue-router';

import { type MountingOptions, shallowMount } from '@vue/test-utils';
import dayjs from 'dayjs';

import AlertService from '@/shared/alert/alert.service';
import { DATE_TIME_LONG_FORMAT } from '@/shared/composables/date-format';

import AttendanceRecordUpdate from './attendance-record-update.vue';

type AttendanceRecordUpdateComponentType = InstanceType<typeof AttendanceRecordUpdate>;

let route: Partial<RouteLocation>;
const routerGoMock = vi.fn();

vi.mock('vue-router', () => ({
  useRoute: () => route,
  useRouter: () => ({ go: routerGoMock }),
}));

const attendanceRecordSample = { id: 123 };

describe('Component Tests', () => {
  let mountOptions: MountingOptions<AttendanceRecordUpdateComponentType>['global'];
  let alertService: AlertService;

  describe('AttendanceRecord Management Update Component', () => {
    let comp: AttendanceRecordUpdateComponentType;
    let attendanceRecordServiceStub: any;

    beforeEach(() => {
      route = {};
      attendanceRecordServiceStub = {
        retrieve: vi.fn(),
        find: vi.fn(),
        update: vi.fn(),
        create: vi.fn(),
      };
      attendanceRecordServiceStub.retrieve.mockResolvedValueOnce([]);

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
          attendanceRecordService: () => attendanceRecordServiceStub,
          organizationMemberService: () => ({
            retrieve: vi.fn().mockResolvedValue({}),
          }),
          shiftAssignmentService: () => ({
            retrieve: vi.fn().mockResolvedValue({}),
          }),
          leaveRequestService: () => ({
            retrieve: vi.fn().mockResolvedValue({}),
          }),
          rfidReadRecordService: () => ({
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
        const wrapper = shallowMount(AttendanceRecordUpdate, { global: mountOptions });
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
        const wrapper = shallowMount(AttendanceRecordUpdate, { global: mountOptions });
        comp = wrapper.vm;
        comp.attendanceRecord = attendanceRecordSample;
        attendanceRecordServiceStub.update.mockResolvedValue(attendanceRecordSample);

        // WHEN
        comp.save();
        await comp.$nextTick();

        // THEN
        expect(attendanceRecordServiceStub.update).toHaveBeenCalledWith(attendanceRecordSample);
        expect(comp.isSaving).toEqual(false);
      });

      it('Should call create service on save for new entity', async () => {
        // GIVEN
        const entity = {};
        attendanceRecordServiceStub.create.mockResolvedValue(entity);
        const wrapper = shallowMount(AttendanceRecordUpdate, { global: mountOptions });
        comp = wrapper.vm;
        comp.attendanceRecord = entity;

        // WHEN
        comp.save();
        await comp.$nextTick();

        // THEN
        expect(attendanceRecordServiceStub.create).toHaveBeenCalledWith(entity);
        expect(comp.isSaving).toEqual(false);
      });
    });

    describe('Before route enter', () => {
      it('Should retrieve data', async () => {
        // GIVEN
        attendanceRecordServiceStub.find.mockResolvedValue(attendanceRecordSample);
        attendanceRecordServiceStub.retrieve.mockResolvedValue([attendanceRecordSample]);

        // WHEN
        route = {
          params: {
            attendanceRecordId: `${attendanceRecordSample.id}`,
          },
        };
        const wrapper = shallowMount(AttendanceRecordUpdate, { global: mountOptions });
        comp = wrapper.vm;
        await comp.$nextTick();

        // THEN
        expect(comp.attendanceRecord).toMatchObject(attendanceRecordSample);
      });
    });

    describe('Previous state', () => {
      it('Should go previous state', async () => {
        attendanceRecordServiceStub.find.mockResolvedValue(attendanceRecordSample);
        const wrapper = shallowMount(AttendanceRecordUpdate, { global: mountOptions });
        comp = wrapper.vm;
        await comp.$nextTick();

        comp.previousState();
        await comp.$nextTick();

        expect(routerGoMock).toHaveBeenCalledWith(-1);
      });
    });
  });
});
