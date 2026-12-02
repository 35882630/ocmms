import { afterEach, beforeEach, describe, expect, it, vi } from 'vitest';
import { type RouteLocation } from 'vue-router';

import { type MountingOptions, shallowMount } from '@vue/test-utils';

import AlertService from '@/shared/alert/alert.service';

import ProjectResourceAllocationDetails from './project-resource-allocation-details.vue';

type ProjectResourceAllocationDetailsComponentType = InstanceType<typeof ProjectResourceAllocationDetails>;

let route: Partial<RouteLocation>;
const routerGoMock = vi.fn();

vi.mock('vue-router', () => ({
  useRoute: () => route,
  useRouter: () => ({ go: routerGoMock }),
}));

const projectResourceAllocationSample = { id: 123 };

describe('Component Tests', () => {
  let alertService: AlertService;

  afterEach(() => {
    vi.resetAllMocks();
  });

  describe('ProjectResourceAllocation Management Detail Component', () => {
    let projectResourceAllocationServiceStub: any;
    let mountOptions: MountingOptions<ProjectResourceAllocationDetailsComponentType>['global'];

    beforeEach(() => {
      route = {};
      projectResourceAllocationServiceStub = {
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
          projectResourceAllocationService: () => projectResourceAllocationServiceStub,
        },
      };
    });

    describe('Navigate to details', () => {
      it('Should call load all on init', async () => {
        // GIVEN
        projectResourceAllocationServiceStub.find.mockResolvedValue(projectResourceAllocationSample);
        route = {
          params: {
            projectResourceAllocationId: `${123}`,
          },
        };
        const wrapper = shallowMount(ProjectResourceAllocationDetails, { global: mountOptions });
        const comp = wrapper.vm;
        // WHEN
        await comp.$nextTick();

        // THEN
        expect(comp.projectResourceAllocation).toMatchObject(projectResourceAllocationSample);
      });
    });

    describe('Previous state', () => {
      it('Should go previous state', async () => {
        projectResourceAllocationServiceStub.find.mockResolvedValue(projectResourceAllocationSample);
        const wrapper = shallowMount(ProjectResourceAllocationDetails, { global: mountOptions });
        const comp = wrapper.vm;
        await comp.$nextTick();

        comp.previousState();
        await comp.$nextTick();

        expect(routerGoMock).toHaveBeenCalledWith(-1);
      });
    });
  });
});
