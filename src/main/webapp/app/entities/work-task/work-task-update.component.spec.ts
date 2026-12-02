import { afterEach, beforeEach, describe, expect, it, vi } from 'vitest';
import { type RouteLocation } from 'vue-router';

import { type MountingOptions, shallowMount } from '@vue/test-utils';
import dayjs from 'dayjs';

import AlertService from '@/shared/alert/alert.service';
import { DATE_TIME_LONG_FORMAT } from '@/shared/composables/date-format';

import WorkTaskUpdate from './work-task-update.vue';

type WorkTaskUpdateComponentType = InstanceType<typeof WorkTaskUpdate>;

let route: Partial<RouteLocation>;
const routerGoMock = vi.fn();

vi.mock('vue-router', () => ({
  useRoute: () => route,
  useRouter: () => ({ go: routerGoMock }),
}));

const workTaskSample = { id: 123 };

describe('Component Tests', () => {
  let mountOptions: MountingOptions<WorkTaskUpdateComponentType>['global'];
  let alertService: AlertService;

  describe('WorkTask Management Update Component', () => {
    let comp: WorkTaskUpdateComponentType;
    let workTaskServiceStub: any;

    beforeEach(() => {
      route = {};
      workTaskServiceStub = {
        retrieve: vi.fn(),
        find: vi.fn(),
        update: vi.fn(),
        create: vi.fn(),
      };
      workTaskServiceStub.retrieve.mockResolvedValueOnce([]);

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
          workTaskService: () => workTaskServiceStub,
          observationHazardousService: () => ({
            retrieve: vi.fn().mockResolvedValue({}),
          }),
          functionalLocationService: () => ({
            retrieve: vi.fn().mockResolvedValue({}),
          }),
          equipmentService: () => ({
            retrieve: vi.fn().mockResolvedValue({}),
          }),
          workTaskPriorityService: () => ({
            retrieve: vi.fn().mockResolvedValue({}),
          }),
          organizationMemberService: () => ({
            retrieve: vi.fn().mockResolvedValue({}),
          }),
          observationStatusService: () => ({
            retrieve: vi.fn().mockResolvedValue({}),
          }),
          workTaskCategoryService: () => ({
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
        const wrapper = shallowMount(WorkTaskUpdate, { global: mountOptions });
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
        const wrapper = shallowMount(WorkTaskUpdate, { global: mountOptions });
        comp = wrapper.vm;
        comp.workTask = workTaskSample;
        workTaskServiceStub.update.mockResolvedValue(workTaskSample);

        // WHEN
        comp.save();
        await comp.$nextTick();

        // THEN
        expect(workTaskServiceStub.update).toHaveBeenCalledWith(workTaskSample);
        expect(comp.isSaving).toEqual(false);
      });

      it('Should call create service on save for new entity', async () => {
        // GIVEN
        const entity = {};
        workTaskServiceStub.create.mockResolvedValue(entity);
        const wrapper = shallowMount(WorkTaskUpdate, { global: mountOptions });
        comp = wrapper.vm;
        comp.workTask = entity;

        // WHEN
        comp.save();
        await comp.$nextTick();

        // THEN
        expect(workTaskServiceStub.create).toHaveBeenCalledWith(entity);
        expect(comp.isSaving).toEqual(false);
      });
    });

    describe('Before route enter', () => {
      it('Should retrieve data', async () => {
        // GIVEN
        workTaskServiceStub.find.mockResolvedValue(workTaskSample);
        workTaskServiceStub.retrieve.mockResolvedValue([workTaskSample]);

        // WHEN
        route = {
          params: {
            workTaskId: `${workTaskSample.id}`,
          },
        };
        const wrapper = shallowMount(WorkTaskUpdate, { global: mountOptions });
        comp = wrapper.vm;
        await comp.$nextTick();

        // THEN
        expect(comp.workTask).toMatchObject(workTaskSample);
      });
    });

    describe('Previous state', () => {
      it('Should go previous state', async () => {
        workTaskServiceStub.find.mockResolvedValue(workTaskSample);
        const wrapper = shallowMount(WorkTaskUpdate, { global: mountOptions });
        comp = wrapper.vm;
        await comp.$nextTick();

        comp.previousState();
        await comp.$nextTick();

        expect(routerGoMock).toHaveBeenCalledWith(-1);
      });
    });
  });
});
