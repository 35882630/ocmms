import { afterEach, beforeEach, describe, expect, it, vi } from 'vitest';
import { type RouteLocation } from 'vue-router';

import { type MountingOptions, shallowMount } from '@vue/test-utils';

import AlertService from '@/shared/alert/alert.service';

import IncidentCategoryDetails from './incident-category-details.vue';

type IncidentCategoryDetailsComponentType = InstanceType<typeof IncidentCategoryDetails>;

let route: Partial<RouteLocation>;
const routerGoMock = vi.fn();

vi.mock('vue-router', () => ({
  useRoute: () => route,
  useRouter: () => ({ go: routerGoMock }),
}));

const incidentCategorySample = { id: 123 };

describe('Component Tests', () => {
  let alertService: AlertService;

  afterEach(() => {
    vi.resetAllMocks();
  });

  describe('IncidentCategory Management Detail Component', () => {
    let incidentCategoryServiceStub: any;
    let mountOptions: MountingOptions<IncidentCategoryDetailsComponentType>['global'];

    beforeEach(() => {
      route = {};
      incidentCategoryServiceStub = {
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
          incidentCategoryService: () => incidentCategoryServiceStub,
        },
      };
    });

    describe('Navigate to details', () => {
      it('Should call load all on init', async () => {
        // GIVEN
        incidentCategoryServiceStub.find.mockResolvedValue(incidentCategorySample);
        route = {
          params: {
            incidentCategoryId: `${123}`,
          },
        };
        const wrapper = shallowMount(IncidentCategoryDetails, { global: mountOptions });
        const comp = wrapper.vm;
        // WHEN
        await comp.$nextTick();

        // THEN
        expect(comp.incidentCategory).toMatchObject(incidentCategorySample);
      });
    });

    describe('Previous state', () => {
      it('Should go previous state', async () => {
        incidentCategoryServiceStub.find.mockResolvedValue(incidentCategorySample);
        const wrapper = shallowMount(IncidentCategoryDetails, { global: mountOptions });
        const comp = wrapper.vm;
        await comp.$nextTick();

        comp.previousState();
        await comp.$nextTick();

        expect(routerGoMock).toHaveBeenCalledWith(-1);
      });
    });
  });
});
