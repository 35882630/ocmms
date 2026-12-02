import { afterEach, beforeEach, describe, expect, it, vi } from 'vitest';
import { type RouteLocation } from 'vue-router';

import { type MountingOptions, shallowMount } from '@vue/test-utils';

import AlertService from '@/shared/alert/alert.service';

import WorkTaskDetails from './work-task-details.vue';

type WorkTaskDetailsComponentType = InstanceType<typeof WorkTaskDetails>;

let route: Partial<RouteLocation>;
const routerGoMock = vi.fn();

vi.mock('vue-router', () => ({
  useRoute: () => route,
  useRouter: () => ({ go: routerGoMock }),
}));

const workTaskSample = { id: 123 };

describe('Component Tests', () => {
  let alertService: AlertService;

  afterEach(() => {
    vi.resetAllMocks();
  });

  describe('WorkTask Management Detail Component', () => {
    let workTaskServiceStub: any;
    let mountOptions: MountingOptions<WorkTaskDetailsComponentType>['global'];

    beforeEach(() => {
      route = {};
      workTaskServiceStub = {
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
          workTaskService: () => workTaskServiceStub,
        },
      };
    });

    describe('Navigate to details', () => {
      it('Should call load all on init', async () => {
        // GIVEN
        workTaskServiceStub.find.mockResolvedValue(workTaskSample);
        route = {
          params: {
            workTaskId: `${123}`,
          },
        };
        const wrapper = shallowMount(WorkTaskDetails, { global: mountOptions });
        const comp = wrapper.vm;
        // WHEN
        await comp.$nextTick();

        // THEN
        expect(comp.workTask).toMatchObject(workTaskSample);
      });
    });

    describe('Previous state', () => {
      it('Should go previous state', async () => {
        workTaskServiceStub.find.mockResolvedValue(workTaskSample);
        const wrapper = shallowMount(WorkTaskDetails, { global: mountOptions });
        const comp = wrapper.vm;
        await comp.$nextTick();

        comp.previousState();
        await comp.$nextTick();

        expect(routerGoMock).toHaveBeenCalledWith(-1);
      });
    });
  });
});
