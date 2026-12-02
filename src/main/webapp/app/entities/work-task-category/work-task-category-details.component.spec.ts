import { afterEach, beforeEach, describe, expect, it, vi } from 'vitest';
import { type RouteLocation } from 'vue-router';

import { type MountingOptions, shallowMount } from '@vue/test-utils';

import AlertService from '@/shared/alert/alert.service';

import WorkTaskCategoryDetails from './work-task-category-details.vue';

type WorkTaskCategoryDetailsComponentType = InstanceType<typeof WorkTaskCategoryDetails>;

let route: Partial<RouteLocation>;
const routerGoMock = vi.fn();

vi.mock('vue-router', () => ({
  useRoute: () => route,
  useRouter: () => ({ go: routerGoMock }),
}));

const workTaskCategorySample = { id: 123 };

describe('Component Tests', () => {
  let alertService: AlertService;

  afterEach(() => {
    vi.resetAllMocks();
  });

  describe('WorkTaskCategory Management Detail Component', () => {
    let workTaskCategoryServiceStub: any;
    let mountOptions: MountingOptions<WorkTaskCategoryDetailsComponentType>['global'];

    beforeEach(() => {
      route = {};
      workTaskCategoryServiceStub = {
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
          workTaskCategoryService: () => workTaskCategoryServiceStub,
        },
      };
    });

    describe('Navigate to details', () => {
      it('Should call load all on init', async () => {
        // GIVEN
        workTaskCategoryServiceStub.find.mockResolvedValue(workTaskCategorySample);
        route = {
          params: {
            workTaskCategoryId: `${123}`,
          },
        };
        const wrapper = shallowMount(WorkTaskCategoryDetails, { global: mountOptions });
        const comp = wrapper.vm;
        // WHEN
        await comp.$nextTick();

        // THEN
        expect(comp.workTaskCategory).toMatchObject(workTaskCategorySample);
      });
    });

    describe('Previous state', () => {
      it('Should go previous state', async () => {
        workTaskCategoryServiceStub.find.mockResolvedValue(workTaskCategorySample);
        const wrapper = shallowMount(WorkTaskCategoryDetails, { global: mountOptions });
        const comp = wrapper.vm;
        await comp.$nextTick();

        comp.previousState();
        await comp.$nextTick();

        expect(routerGoMock).toHaveBeenCalledWith(-1);
      });
    });
  });
});
