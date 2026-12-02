import { afterEach, beforeEach, describe, expect, it, vi } from 'vitest';
import { type RouteLocation } from 'vue-router';

import { type MountingOptions, shallowMount } from '@vue/test-utils';

import AlertService from '@/shared/alert/alert.service';

import WorkTaskPriorityDetails from './work-task-priority-details.vue';

type WorkTaskPriorityDetailsComponentType = InstanceType<typeof WorkTaskPriorityDetails>;

let route: Partial<RouteLocation>;
const routerGoMock = vi.fn();

vi.mock('vue-router', () => ({
  useRoute: () => route,
  useRouter: () => ({ go: routerGoMock }),
}));

const workTaskPrioritySample = { id: 123 };

describe('Component Tests', () => {
  let alertService: AlertService;

  afterEach(() => {
    vi.resetAllMocks();
  });

  describe('WorkTaskPriority Management Detail Component', () => {
    let workTaskPriorityServiceStub: any;
    let mountOptions: MountingOptions<WorkTaskPriorityDetailsComponentType>['global'];

    beforeEach(() => {
      route = {};
      workTaskPriorityServiceStub = {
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
          workTaskPriorityService: () => workTaskPriorityServiceStub,
        },
      };
    });

    describe('Navigate to details', () => {
      it('Should call load all on init', async () => {
        // GIVEN
        workTaskPriorityServiceStub.find.mockResolvedValue(workTaskPrioritySample);
        route = {
          params: {
            workTaskPriorityId: `${123}`,
          },
        };
        const wrapper = shallowMount(WorkTaskPriorityDetails, { global: mountOptions });
        const comp = wrapper.vm;
        // WHEN
        await comp.$nextTick();

        // THEN
        expect(comp.workTaskPriority).toMatchObject(workTaskPrioritySample);
      });
    });

    describe('Previous state', () => {
      it('Should go previous state', async () => {
        workTaskPriorityServiceStub.find.mockResolvedValue(workTaskPrioritySample);
        const wrapper = shallowMount(WorkTaskPriorityDetails, { global: mountOptions });
        const comp = wrapper.vm;
        await comp.$nextTick();

        comp.previousState();
        await comp.$nextTick();

        expect(routerGoMock).toHaveBeenCalledWith(-1);
      });
    });
  });
});
