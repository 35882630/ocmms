import { afterEach, beforeEach, describe, expect, it, vi } from 'vitest';
import { type RouteLocation } from 'vue-router';

import { type MountingOptions, shallowMount } from '@vue/test-utils';
import dayjs from 'dayjs';

import AlertService from '@/shared/alert/alert.service';
import { DATE_TIME_LONG_FORMAT } from '@/shared/composables/date-format';

import ProcessAlarmChangeLogUpdate from './process-alarm-change-log-update.vue';

type ProcessAlarmChangeLogUpdateComponentType = InstanceType<typeof ProcessAlarmChangeLogUpdate>;

let route: Partial<RouteLocation>;
const routerGoMock = vi.fn();

vi.mock('vue-router', () => ({
  useRoute: () => route,
  useRouter: () => ({ go: routerGoMock }),
}));

const processAlarmChangeLogSample = { id: 123 };

describe('Component Tests', () => {
  let mountOptions: MountingOptions<ProcessAlarmChangeLogUpdateComponentType>['global'];
  let alertService: AlertService;

  describe('ProcessAlarmChangeLog Management Update Component', () => {
    let comp: ProcessAlarmChangeLogUpdateComponentType;
    let processAlarmChangeLogServiceStub: any;

    beforeEach(() => {
      route = {};
      processAlarmChangeLogServiceStub = {
        retrieve: vi.fn(),
        find: vi.fn(),
        update: vi.fn(),
        create: vi.fn(),
      };
      processAlarmChangeLogServiceStub.retrieve.mockResolvedValueOnce([]);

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
          processAlarmChangeLogService: () => processAlarmChangeLogServiceStub,
          organizationMemberService: () => ({
            retrieve: vi.fn().mockResolvedValue({}),
          }),
          processAlarmDefinitionService: () => ({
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
        const wrapper = shallowMount(ProcessAlarmChangeLogUpdate, { global: mountOptions });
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
        const wrapper = shallowMount(ProcessAlarmChangeLogUpdate, { global: mountOptions });
        comp = wrapper.vm;
        comp.processAlarmChangeLog = processAlarmChangeLogSample;
        processAlarmChangeLogServiceStub.update.mockResolvedValue(processAlarmChangeLogSample);

        // WHEN
        comp.save();
        await comp.$nextTick();

        // THEN
        expect(processAlarmChangeLogServiceStub.update).toHaveBeenCalledWith(processAlarmChangeLogSample);
        expect(comp.isSaving).toEqual(false);
      });

      it('Should call create service on save for new entity', async () => {
        // GIVEN
        const entity = {};
        processAlarmChangeLogServiceStub.create.mockResolvedValue(entity);
        const wrapper = shallowMount(ProcessAlarmChangeLogUpdate, { global: mountOptions });
        comp = wrapper.vm;
        comp.processAlarmChangeLog = entity;

        // WHEN
        comp.save();
        await comp.$nextTick();

        // THEN
        expect(processAlarmChangeLogServiceStub.create).toHaveBeenCalledWith(entity);
        expect(comp.isSaving).toEqual(false);
      });
    });

    describe('Before route enter', () => {
      it('Should retrieve data', async () => {
        // GIVEN
        processAlarmChangeLogServiceStub.find.mockResolvedValue(processAlarmChangeLogSample);
        processAlarmChangeLogServiceStub.retrieve.mockResolvedValue([processAlarmChangeLogSample]);

        // WHEN
        route = {
          params: {
            processAlarmChangeLogId: `${processAlarmChangeLogSample.id}`,
          },
        };
        const wrapper = shallowMount(ProcessAlarmChangeLogUpdate, { global: mountOptions });
        comp = wrapper.vm;
        await comp.$nextTick();

        // THEN
        expect(comp.processAlarmChangeLog).toMatchObject(processAlarmChangeLogSample);
      });
    });

    describe('Previous state', () => {
      it('Should go previous state', async () => {
        processAlarmChangeLogServiceStub.find.mockResolvedValue(processAlarmChangeLogSample);
        const wrapper = shallowMount(ProcessAlarmChangeLogUpdate, { global: mountOptions });
        comp = wrapper.vm;
        await comp.$nextTick();

        comp.previousState();
        await comp.$nextTick();

        expect(routerGoMock).toHaveBeenCalledWith(-1);
      });
    });
  });
});
