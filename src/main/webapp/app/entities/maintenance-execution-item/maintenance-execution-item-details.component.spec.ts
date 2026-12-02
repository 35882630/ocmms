import { afterEach, beforeEach, describe, expect, it, vi } from 'vitest';
import { type RouteLocation } from 'vue-router';

import { type MountingOptions, shallowMount } from '@vue/test-utils';

import AlertService from '@/shared/alert/alert.service';

import MaintenanceExecutionItemDetails from './maintenance-execution-item-details.vue';

type MaintenanceExecutionItemDetailsComponentType = InstanceType<typeof MaintenanceExecutionItemDetails>;

let route: Partial<RouteLocation>;
const routerGoMock = vi.fn();

vi.mock('vue-router', () => ({
  useRoute: () => route,
  useRouter: () => ({ go: routerGoMock }),
}));

const maintenanceExecutionItemSample = { id: 123 };

describe('Component Tests', () => {
  let alertService: AlertService;

  afterEach(() => {
    vi.resetAllMocks();
  });

  describe('MaintenanceExecutionItem Management Detail Component', () => {
    let maintenanceExecutionItemServiceStub: any;
    let mountOptions: MountingOptions<MaintenanceExecutionItemDetailsComponentType>['global'];

    beforeEach(() => {
      route = {};
      maintenanceExecutionItemServiceStub = {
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
          maintenanceExecutionItemService: () => maintenanceExecutionItemServiceStub,
        },
      };
    });

    describe('Navigate to details', () => {
      it('Should call load all on init', async () => {
        // GIVEN
        maintenanceExecutionItemServiceStub.find.mockResolvedValue(maintenanceExecutionItemSample);
        route = {
          params: {
            maintenanceExecutionItemId: `${123}`,
          },
        };
        const wrapper = shallowMount(MaintenanceExecutionItemDetails, { global: mountOptions });
        const comp = wrapper.vm;
        // WHEN
        await comp.$nextTick();

        // THEN
        expect(comp.maintenanceExecutionItem).toMatchObject(maintenanceExecutionItemSample);
      });
    });

    describe('Previous state', () => {
      it('Should go previous state', async () => {
        maintenanceExecutionItemServiceStub.find.mockResolvedValue(maintenanceExecutionItemSample);
        const wrapper = shallowMount(MaintenanceExecutionItemDetails, { global: mountOptions });
        const comp = wrapper.vm;
        await comp.$nextTick();

        comp.previousState();
        await comp.$nextTick();

        expect(routerGoMock).toHaveBeenCalledWith(-1);
      });
    });
  });
});
