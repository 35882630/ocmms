import { afterEach, beforeEach, describe, expect, it, vi } from 'vitest';
import { type RouteLocation } from 'vue-router';

import { type MountingOptions, shallowMount } from '@vue/test-utils';
import dayjs from 'dayjs';

import AlertService from '@/shared/alert/alert.service';
import { DATE_TIME_LONG_FORMAT } from '@/shared/composables/date-format';

import WorkTaskCategoryUpdate from './work-task-category-update.vue';

type WorkTaskCategoryUpdateComponentType = InstanceType<typeof WorkTaskCategoryUpdate>;

let route: Partial<RouteLocation>;
const routerGoMock = vi.fn();

vi.mock('vue-router', () => ({
  useRoute: () => route,
  useRouter: () => ({ go: routerGoMock }),
}));

const workTaskCategorySample = { id: 123 };

describe('Component Tests', () => {
  let mountOptions: MountingOptions<WorkTaskCategoryUpdateComponentType>['global'];
  let alertService: AlertService;

  describe('WorkTaskCategory Management Update Component', () => {
    let comp: WorkTaskCategoryUpdateComponentType;
    let workTaskCategoryServiceStub: any;

    beforeEach(() => {
      route = {};
      workTaskCategoryServiceStub = {
        retrieve: vi.fn(),
        find: vi.fn(),
        update: vi.fn(),
        create: vi.fn(),
      };
      workTaskCategoryServiceStub.retrieve.mockResolvedValueOnce([]);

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
          workTaskCategoryService: () => workTaskCategoryServiceStub,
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
        const wrapper = shallowMount(WorkTaskCategoryUpdate, { global: mountOptions });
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
        const wrapper = shallowMount(WorkTaskCategoryUpdate, { global: mountOptions });
        comp = wrapper.vm;
        comp.workTaskCategory = workTaskCategorySample;
        workTaskCategoryServiceStub.update.mockResolvedValue(workTaskCategorySample);

        // WHEN
        comp.save();
        await comp.$nextTick();

        // THEN
        expect(workTaskCategoryServiceStub.update).toHaveBeenCalledWith(workTaskCategorySample);
        expect(comp.isSaving).toEqual(false);
      });

      it('Should call create service on save for new entity', async () => {
        // GIVEN
        const entity = {};
        workTaskCategoryServiceStub.create.mockResolvedValue(entity);
        const wrapper = shallowMount(WorkTaskCategoryUpdate, { global: mountOptions });
        comp = wrapper.vm;
        comp.workTaskCategory = entity;

        // WHEN
        comp.save();
        await comp.$nextTick();

        // THEN
        expect(workTaskCategoryServiceStub.create).toHaveBeenCalledWith(entity);
        expect(comp.isSaving).toEqual(false);
      });
    });

    describe('Before route enter', () => {
      it('Should retrieve data', async () => {
        // GIVEN
        workTaskCategoryServiceStub.find.mockResolvedValue(workTaskCategorySample);
        workTaskCategoryServiceStub.retrieve.mockResolvedValue([workTaskCategorySample]);

        // WHEN
        route = {
          params: {
            workTaskCategoryId: `${workTaskCategorySample.id}`,
          },
        };
        const wrapper = shallowMount(WorkTaskCategoryUpdate, { global: mountOptions });
        comp = wrapper.vm;
        await comp.$nextTick();

        // THEN
        expect(comp.workTaskCategory).toMatchObject(workTaskCategorySample);
      });
    });

    describe('Previous state', () => {
      it('Should go previous state', async () => {
        workTaskCategoryServiceStub.find.mockResolvedValue(workTaskCategorySample);
        const wrapper = shallowMount(WorkTaskCategoryUpdate, { global: mountOptions });
        comp = wrapper.vm;
        await comp.$nextTick();

        comp.previousState();
        await comp.$nextTick();

        expect(routerGoMock).toHaveBeenCalledWith(-1);
      });
    });
  });
});
