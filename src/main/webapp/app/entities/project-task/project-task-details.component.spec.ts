import { afterEach, beforeEach, describe, expect, it, vi } from 'vitest';
import { type RouteLocation } from 'vue-router';

import { type MountingOptions, shallowMount } from '@vue/test-utils';

import AlertService from '@/shared/alert/alert.service';

import ProjectTaskDetails from './project-task-details.vue';

type ProjectTaskDetailsComponentType = InstanceType<typeof ProjectTaskDetails>;

let route: Partial<RouteLocation>;
const routerGoMock = vi.fn();

vi.mock('vue-router', () => ({
  useRoute: () => route,
  useRouter: () => ({ go: routerGoMock }),
}));

const projectTaskSample = { id: 123 };

describe('Component Tests', () => {
  let alertService: AlertService;

  afterEach(() => {
    vi.resetAllMocks();
  });

  describe('ProjectTask Management Detail Component', () => {
    let projectTaskServiceStub: any;
    let mountOptions: MountingOptions<ProjectTaskDetailsComponentType>['global'];

    beforeEach(() => {
      route = {};
      projectTaskServiceStub = {
        find: vi.fn(),
      };

      alertService = new AlertService({
        i18n: { t: vi.fn() } as any,
        toast: {
          create: vi.fn(),
        } as any,
      });

      mountOptions = {
        stubs: {
          'font-awesome-icon': true,
          'router-link': true,
        },
        provide: {
          alertService,
          projectTaskService: () => projectTaskServiceStub,
        },
      };
    });

    describe('Navigate to details', () => {
      it('Should call load all on init', async () => {
        // GIVEN
        projectTaskServiceStub.find.mockResolvedValue(projectTaskSample);
        route = {
          params: {
            projectTaskId: `${123}`,
          },
        };
        const wrapper = shallowMount(ProjectTaskDetails, { global: mountOptions });
        const comp = wrapper.vm;
        // WHEN
        await comp.$nextTick();

        // THEN
        expect(comp.projectTask).toMatchObject(projectTaskSample);
      });
    });

    describe('Previous state', () => {
      it('Should go previous state', async () => {
        projectTaskServiceStub.find.mockResolvedValue(projectTaskSample);
        const wrapper = shallowMount(ProjectTaskDetails, { global: mountOptions });
        const comp = wrapper.vm;
        await comp.$nextTick();

        comp.previousState();
        await comp.$nextTick();

        expect(routerGoMock).toHaveBeenCalledWith(-1);
      });
    });
  });
});
