import { afterEach, beforeEach, describe, expect, it, vi } from 'vitest';
import { type RouteLocation } from 'vue-router';

import { type MountingOptions, shallowMount } from '@vue/test-utils';

import AlertService from '@/shared/alert/alert.service';

import MaintenanceExecutionDetails from './maintenance-execution-details.vue';

type MaintenanceExecutionDetailsComponentType = InstanceType<typeof MaintenanceExecutionDetails>;

let route: Partial<RouteLocation>;
const routerGoMock = vi.fn();

vi.mock('vue-router', () => ({
  useRoute: () => route,
  useRouter: () => ({ go: routerGoMock }),
}));

const maintenanceExecutionSample = { id: 123 };

describe('Component Tests', () => {
  let alertService: AlertService;

  afterEach(() => {
    vi.resetAllMocks();
  });

  describe('MaintenanceExecution Management Detail Component', () => {
    let maintenanceExecutionServiceStub: any;
    let mountOptions: MountingOptions<MaintenanceExecutionDetailsComponentType>['global'];

    beforeEach(() => {
      route = {};
      maintenanceExecutionServiceStub = {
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
          maintenanceExecutionService: () => maintenanceExecutionServiceStub,
        },
      };
    });

    describe('Navigate to details', () => {
      it('Should call load all on init', async () => {
        // GIVEN
        maintenanceExecutionServiceStub.find.mockResolvedValue(maintenanceExecutionSample);
        route = {
          params: {
            maintenanceExecutionId: `${123}`,
          },
        };
        const wrapper = shallowMount(MaintenanceExecutionDetails, { global: mountOptions });
        const comp = wrapper.vm;
        // WHEN
        await comp.$nextTick();

        // THEN
        expect(comp.maintenanceExecution).toMatchObject(maintenanceExecutionSample);
      });
    });

    describe('Previous state', () => {
      it('Should go previous state', async () => {
        maintenanceExecutionServiceStub.find.mockResolvedValue(maintenanceExecutionSample);
        const wrapper = shallowMount(MaintenanceExecutionDetails, { global: mountOptions });
        const comp = wrapper.vm;
        await comp.$nextTick();

        comp.previousState();
        await comp.$nextTick();

        expect(routerGoMock).toHaveBeenCalledWith(-1);
      });
    });
  });
});
