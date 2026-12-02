import { afterEach, beforeEach, describe, expect, it, vi } from 'vitest';
import { type RouteLocation } from 'vue-router';

import { type MountingOptions, shallowMount } from '@vue/test-utils';
import dayjs from 'dayjs';

import AlertService from '@/shared/alert/alert.service';
import { DATE_TIME_LONG_FORMAT } from '@/shared/composables/date-format';

import ProjectPlanUpdate from './project-plan-update.vue';

type ProjectPlanUpdateComponentType = InstanceType<typeof ProjectPlanUpdate>;

let route: Partial<RouteLocation>;
const routerGoMock = vi.fn();

vi.mock('vue-router', () => ({
  useRoute: () => route,
  useRouter: () => ({ go: routerGoMock }),
}));

const projectPlanSample = { id: 123 };

describe('Component Tests', () => {
  let mountOptions: MountingOptions<ProjectPlanUpdateComponentType>['global'];
  let alertService: AlertService;

  describe('ProjectPlan Management Update Component', () => {
    let comp: ProjectPlanUpdateComponentType;
    let projectPlanServiceStub: any;

    beforeEach(() => {
      route = {};
      projectPlanServiceStub = {
        retrieve: vi.fn(),
        find: vi.fn(),
        update: vi.fn(),
        create: vi.fn(),
      };
      projectPlanServiceStub.retrieve.mockResolvedValueOnce([]);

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
          projectPlanService: () => projectPlanServiceStub,
          projectService: () => ({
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
        const wrapper = shallowMount(ProjectPlanUpdate, { global: mountOptions });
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
        const wrapper = shallowMount(ProjectPlanUpdate, { global: mountOptions });
        comp = wrapper.vm;
        comp.projectPlan = projectPlanSample;
        projectPlanServiceStub.update.mockResolvedValue(projectPlanSample);

        // WHEN
        comp.save();
        await comp.$nextTick();

        // THEN
        expect(projectPlanServiceStub.update).toHaveBeenCalledWith(projectPlanSample);
        expect(comp.isSaving).toEqual(false);
      });

      it('Should call create service on save for new entity', async () => {
        // GIVEN
        const entity = {};
        projectPlanServiceStub.create.mockResolvedValue(entity);
        const wrapper = shallowMount(ProjectPlanUpdate, { global: mountOptions });
        comp = wrapper.vm;
        comp.projectPlan = entity;

        // WHEN
        comp.save();
        await comp.$nextTick();

        // THEN
        expect(projectPlanServiceStub.create).toHaveBeenCalledWith(entity);
        expect(comp.isSaving).toEqual(false);
      });
    });

    describe('Before route enter', () => {
      it('Should retrieve data', async () => {
        // GIVEN
        projectPlanServiceStub.find.mockResolvedValue(projectPlanSample);
        projectPlanServiceStub.retrieve.mockResolvedValue([projectPlanSample]);

        // WHEN
        route = {
          params: {
            projectPlanId: `${projectPlanSample.id}`,
          },
        };
        const wrapper = shallowMount(ProjectPlanUpdate, { global: mountOptions });
        comp = wrapper.vm;
        await comp.$nextTick();

        // THEN
        expect(comp.projectPlan).toMatchObject(projectPlanSample);
      });
    });

    describe('Previous state', () => {
      it('Should go previous state', async () => {
        projectPlanServiceStub.find.mockResolvedValue(projectPlanSample);
        const wrapper = shallowMount(ProjectPlanUpdate, { global: mountOptions });
        comp = wrapper.vm;
        await comp.$nextTick();

        comp.previousState();
        await comp.$nextTick();

        expect(routerGoMock).toHaveBeenCalledWith(-1);
      });
    });
  });
});
