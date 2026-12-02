import { afterEach, beforeEach, describe, expect, it, vi } from 'vitest';
import { type RouteLocation } from 'vue-router';

import { type MountingOptions, shallowMount } from '@vue/test-utils';

import AlertService from '@/shared/alert/alert.service';

import ProjectExecutionRecordDetails from './project-execution-record-details.vue';

type ProjectExecutionRecordDetailsComponentType = InstanceType<typeof ProjectExecutionRecordDetails>;

let route: Partial<RouteLocation>;
const routerGoMock = vi.fn();

vi.mock('vue-router', () => ({
  useRoute: () => route,
  useRouter: () => ({ go: routerGoMock }),
}));

const projectExecutionRecordSample = { id: 123 };

describe('Component Tests', () => {
  let alertService: AlertService;

  afterEach(() => {
    vi.resetAllMocks();
  });

  describe('ProjectExecutionRecord Management Detail Component', () => {
    let projectExecutionRecordServiceStub: any;
    let mountOptions: MountingOptions<ProjectExecutionRecordDetailsComponentType>['global'];

    beforeEach(() => {
      route = {};
      projectExecutionRecordServiceStub = {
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
          projectExecutionRecordService: () => projectExecutionRecordServiceStub,
        },
      };
    });

    describe('Navigate to details', () => {
      it('Should call load all on init', async () => {
        // GIVEN
        projectExecutionRecordServiceStub.find.mockResolvedValue(projectExecutionRecordSample);
        route = {
          params: {
            projectExecutionRecordId: `${123}`,
          },
        };
        const wrapper = shallowMount(ProjectExecutionRecordDetails, { global: mountOptions });
        const comp = wrapper.vm;
        // WHEN
        await comp.$nextTick();

        // THEN
        expect(comp.projectExecutionRecord).toMatchObject(projectExecutionRecordSample);
      });
    });

    describe('Previous state', () => {
      it('Should go previous state', async () => {
        projectExecutionRecordServiceStub.find.mockResolvedValue(projectExecutionRecordSample);
        const wrapper = shallowMount(ProjectExecutionRecordDetails, { global: mountOptions });
        const comp = wrapper.vm;
        await comp.$nextTick();

        comp.previousState();
        await comp.$nextTick();

        expect(routerGoMock).toHaveBeenCalledWith(-1);
      });
    });
  });
});
