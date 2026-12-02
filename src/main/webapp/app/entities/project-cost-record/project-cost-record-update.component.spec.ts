import { afterEach, beforeEach, describe, expect, it, vi } from 'vitest';
import { type RouteLocation } from 'vue-router';

import { type MountingOptions, shallowMount } from '@vue/test-utils';
import dayjs from 'dayjs';

import AlertService from '@/shared/alert/alert.service';
import { DATE_TIME_LONG_FORMAT } from '@/shared/composables/date-format';

import ProjectCostRecordUpdate from './project-cost-record-update.vue';

type ProjectCostRecordUpdateComponentType = InstanceType<typeof ProjectCostRecordUpdate>;

let route: Partial<RouteLocation>;
const routerGoMock = vi.fn();

vi.mock('vue-router', () => ({
  useRoute: () => route,
  useRouter: () => ({ go: routerGoMock }),
}));

const projectCostRecordSample = { id: 123 };

describe('Component Tests', () => {
  let mountOptions: MountingOptions<ProjectCostRecordUpdateComponentType>['global'];
  let alertService: AlertService;

  describe('ProjectCostRecord Management Update Component', () => {
    let comp: ProjectCostRecordUpdateComponentType;
    let projectCostRecordServiceStub: any;

    beforeEach(() => {
      route = {};
      projectCostRecordServiceStub = {
        retrieve: vi.fn(),
        find: vi.fn(),
        update: vi.fn(),
        create: vi.fn(),
      };
      projectCostRecordServiceStub.retrieve.mockResolvedValueOnce([]);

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
          projectCostRecordService: () => projectCostRecordServiceStub,
          projectService: () => ({
            retrieve: vi.fn().mockResolvedValue({}),
          }),
          projectTaskService: () => ({
            retrieve: vi.fn().mockResolvedValue({}),
          }),
          projectResourceAllocationService: () => ({
            retrieve: vi.fn().mockResolvedValue({}),
          }),
          currencyService: () => ({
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
        const wrapper = shallowMount(ProjectCostRecordUpdate, { global: mountOptions });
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
        const wrapper = shallowMount(ProjectCostRecordUpdate, { global: mountOptions });
        comp = wrapper.vm;
        comp.projectCostRecord = projectCostRecordSample;
        projectCostRecordServiceStub.update.mockResolvedValue(projectCostRecordSample);

        // WHEN
        comp.save();
        await comp.$nextTick();

        // THEN
        expect(projectCostRecordServiceStub.update).toHaveBeenCalledWith(projectCostRecordSample);
        expect(comp.isSaving).toEqual(false);
      });

      it('Should call create service on save for new entity', async () => {
        // GIVEN
        const entity = {};
        projectCostRecordServiceStub.create.mockResolvedValue(entity);
        const wrapper = shallowMount(ProjectCostRecordUpdate, { global: mountOptions });
        comp = wrapper.vm;
        comp.projectCostRecord = entity;

        // WHEN
        comp.save();
        await comp.$nextTick();

        // THEN
        expect(projectCostRecordServiceStub.create).toHaveBeenCalledWith(entity);
        expect(comp.isSaving).toEqual(false);
      });
    });

    describe('Before route enter', () => {
      it('Should retrieve data', async () => {
        // GIVEN
        projectCostRecordServiceStub.find.mockResolvedValue(projectCostRecordSample);
        projectCostRecordServiceStub.retrieve.mockResolvedValue([projectCostRecordSample]);

        // WHEN
        route = {
          params: {
            projectCostRecordId: `${projectCostRecordSample.id}`,
          },
        };
        const wrapper = shallowMount(ProjectCostRecordUpdate, { global: mountOptions });
        comp = wrapper.vm;
        await comp.$nextTick();

        // THEN
        expect(comp.projectCostRecord).toMatchObject(projectCostRecordSample);
      });
    });

    describe('Previous state', () => {
      it('Should go previous state', async () => {
        projectCostRecordServiceStub.find.mockResolvedValue(projectCostRecordSample);
        const wrapper = shallowMount(ProjectCostRecordUpdate, { global: mountOptions });
        comp = wrapper.vm;
        await comp.$nextTick();

        comp.previousState();
        await comp.$nextTick();

        expect(routerGoMock).toHaveBeenCalledWith(-1);
      });
    });
  });
});
