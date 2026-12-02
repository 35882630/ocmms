import { afterEach, beforeEach, describe, expect, it, vi } from 'vitest';
import { type RouteLocation } from 'vue-router';

import { type MountingOptions, shallowMount } from '@vue/test-utils';

import AlertService from '@/shared/alert/alert.service';

import ProjectCostRecordDetails from './project-cost-record-details.vue';

type ProjectCostRecordDetailsComponentType = InstanceType<typeof ProjectCostRecordDetails>;

let route: Partial<RouteLocation>;
const routerGoMock = vi.fn();

vi.mock('vue-router', () => ({
  useRoute: () => route,
  useRouter: () => ({ go: routerGoMock }),
}));

const projectCostRecordSample = { id: 123 };

describe('Component Tests', () => {
  let alertService: AlertService;

  afterEach(() => {
    vi.resetAllMocks();
  });

  describe('ProjectCostRecord Management Detail Component', () => {
    let projectCostRecordServiceStub: any;
    let mountOptions: MountingOptions<ProjectCostRecordDetailsComponentType>['global'];

    beforeEach(() => {
      route = {};
      projectCostRecordServiceStub = {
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
          projectCostRecordService: () => projectCostRecordServiceStub,
        },
      };
    });

    describe('Navigate to details', () => {
      it('Should call load all on init', async () => {
        // GIVEN
        projectCostRecordServiceStub.find.mockResolvedValue(projectCostRecordSample);
        route = {
          params: {
            projectCostRecordId: `${123}`,
          },
        };
        const wrapper = shallowMount(ProjectCostRecordDetails, { global: mountOptions });
        const comp = wrapper.vm;
        // WHEN
        await comp.$nextTick();

        // THEN
        expect(comp.projectCostRecord).toMatchObject(projectCostRecordSample);
      });
    });

    describe('Previous state', () => {
      it('Should go previous state', async () => {
        projectCostRecordServiceStub.find.mockResolvedValue(projectCostRecordSample);
        const wrapper = shallowMount(ProjectCostRecordDetails, { global: mountOptions });
        const comp = wrapper.vm;
        await comp.$nextTick();

        comp.previousState();
        await comp.$nextTick();

        expect(routerGoMock).toHaveBeenCalledWith(-1);
      });
    });
  });
});
