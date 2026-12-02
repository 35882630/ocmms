import { afterEach, beforeEach, describe, expect, it, vi } from 'vitest';
import { type RouteLocation } from 'vue-router';

import { type MountingOptions, shallowMount } from '@vue/test-utils';

import AlertService from '@/shared/alert/alert.service';

import ProjectTaskUpdate from './project-task-update.vue';

type ProjectTaskUpdateComponentType = InstanceType<typeof ProjectTaskUpdate>;

let route: Partial<RouteLocation>;
const routerGoMock = vi.fn();

vi.mock('vue-router', () => ({
  useRoute: () => route,
  useRouter: () => ({ go: routerGoMock }),
}));

const projectTaskSample = { id: 123 };

describe('Component Tests', () => {
  let mountOptions: MountingOptions<ProjectTaskUpdateComponentType>['global'];
  let alertService: AlertService;

  describe('ProjectTask Management Update Component', () => {
    let comp: ProjectTaskUpdateComponentType;
    let projectTaskServiceStub: any;

    beforeEach(() => {
      route = {};
      projectTaskServiceStub = {
        retrieve: vi.fn(),
        find: vi.fn(),
        update: vi.fn(),
        create: vi.fn(),
      };
      projectTaskServiceStub.retrieve.mockResolvedValueOnce([]);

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
          projectTaskService: () => projectTaskServiceStub,
          projectService: () => ({
            retrieve: vi.fn().mockResolvedValue({}),
          }),
          projectPlanService: () => ({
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

    describe('save', () => {
      it('Should call update service on save for existing entity', async () => {
        // GIVEN
        const wrapper = shallowMount(ProjectTaskUpdate, { global: mountOptions });
        comp = wrapper.vm;
        comp.projectTask = projectTaskSample;
        projectTaskServiceStub.update.mockResolvedValue(projectTaskSample);

        // WHEN
        comp.save();
        await comp.$nextTick();

        // THEN
        expect(projectTaskServiceStub.update).toHaveBeenCalledWith(projectTaskSample);
        expect(comp.isSaving).toEqual(false);
      });

      it('Should call create service on save for new entity', async () => {
        // GIVEN
        const entity = {};
        projectTaskServiceStub.create.mockResolvedValue(entity);
        const wrapper = shallowMount(ProjectTaskUpdate, { global: mountOptions });
        comp = wrapper.vm;
        comp.projectTask = entity;

        // WHEN
        comp.save();
        await comp.$nextTick();

        // THEN
        expect(projectTaskServiceStub.create).toHaveBeenCalledWith(entity);
        expect(comp.isSaving).toEqual(false);
      });
    });

    describe('Before route enter', () => {
      it('Should retrieve data', async () => {
        // GIVEN
        projectTaskServiceStub.find.mockResolvedValue(projectTaskSample);
        projectTaskServiceStub.retrieve.mockResolvedValue([projectTaskSample]);

        // WHEN
        route = {
          params: {
            projectTaskId: `${projectTaskSample.id}`,
          },
        };
        const wrapper = shallowMount(ProjectTaskUpdate, { global: mountOptions });
        comp = wrapper.vm;
        await comp.$nextTick();

        // THEN
        expect(comp.projectTask).toMatchObject(projectTaskSample);
      });
    });

    describe('Previous state', () => {
      it('Should go previous state', async () => {
        projectTaskServiceStub.find.mockResolvedValue(projectTaskSample);
        const wrapper = shallowMount(ProjectTaskUpdate, { global: mountOptions });
        comp = wrapper.vm;
        await comp.$nextTick();

        comp.previousState();
        await comp.$nextTick();

        expect(routerGoMock).toHaveBeenCalledWith(-1);
      });
    });
  });
});
