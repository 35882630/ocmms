import { afterEach, beforeEach, describe, expect, it, vi } from 'vitest';
import { type RouteLocation } from 'vue-router';

import { type MountingOptions, shallowMount } from '@vue/test-utils';

import AlertService from '@/shared/alert/alert.service';

import ProjectPlanDetails from './project-plan-details.vue';

type ProjectPlanDetailsComponentType = InstanceType<typeof ProjectPlanDetails>;

let route: Partial<RouteLocation>;
const routerGoMock = vi.fn();

vi.mock('vue-router', () => ({
  useRoute: () => route,
  useRouter: () => ({ go: routerGoMock }),
}));

const projectPlanSample = { id: 123 };

describe('Component Tests', () => {
  let alertService: AlertService;

  afterEach(() => {
    vi.resetAllMocks();
  });

  describe('ProjectPlan Management Detail Component', () => {
    let projectPlanServiceStub: any;
    let mountOptions: MountingOptions<ProjectPlanDetailsComponentType>['global'];

    beforeEach(() => {
      route = {};
      projectPlanServiceStub = {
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
          projectPlanService: () => projectPlanServiceStub,
        },
      };
    });

    describe('Navigate to details', () => {
      it('Should call load all on init', async () => {
        // GIVEN
        projectPlanServiceStub.find.mockResolvedValue(projectPlanSample);
        route = {
          params: {
            projectPlanId: `${123}`,
          },
        };
        const wrapper = shallowMount(ProjectPlanDetails, { global: mountOptions });
        const comp = wrapper.vm;
        // WHEN
        await comp.$nextTick();

        // THEN
        expect(comp.projectPlan).toMatchObject(projectPlanSample);
      });
    });

    describe('Previous state', () => {
      it('Should go previous state', async () => {
        projectPlanServiceStub.find.mockResolvedValue(projectPlanSample);
        const wrapper = shallowMount(ProjectPlanDetails, { global: mountOptions });
        const comp = wrapper.vm;
        await comp.$nextTick();

        comp.previousState();
        await comp.$nextTick();

        expect(routerGoMock).toHaveBeenCalledWith(-1);
      });
    });
  });
});
