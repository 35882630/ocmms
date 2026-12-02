import { afterEach, beforeEach, describe, expect, it, vi } from 'vitest';
import { type RouteLocation } from 'vue-router';

import { type MountingOptions, shallowMount } from '@vue/test-utils';

import AlertService from '@/shared/alert/alert.service';

import MaintenanceStandardItemDetails from './maintenance-standard-item-details.vue';

type MaintenanceStandardItemDetailsComponentType = InstanceType<typeof MaintenanceStandardItemDetails>;

let route: Partial<RouteLocation>;
const routerGoMock = vi.fn();

vi.mock('vue-router', () => ({
  useRoute: () => route,
  useRouter: () => ({ go: routerGoMock }),
}));

const maintenanceStandardItemSample = { id: 123 };

describe('Component Tests', () => {
  let alertService: AlertService;

  afterEach(() => {
    vi.resetAllMocks();
  });

  describe('MaintenanceStandardItem Management Detail Component', () => {
    let maintenanceStandardItemServiceStub: any;
    let mountOptions: MountingOptions<MaintenanceStandardItemDetailsComponentType>['global'];

    beforeEach(() => {
      route = {};
      maintenanceStandardItemServiceStub = {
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
          maintenanceStandardItemService: () => maintenanceStandardItemServiceStub,
        },
      };
    });

    describe('Navigate to details', () => {
      it('Should call load all on init', async () => {
        // GIVEN
        maintenanceStandardItemServiceStub.find.mockResolvedValue(maintenanceStandardItemSample);
        route = {
          params: {
            maintenanceStandardItemId: `${123}`,
          },
        };
        const wrapper = shallowMount(MaintenanceStandardItemDetails, { global: mountOptions });
        const comp = wrapper.vm;
        // WHEN
        await comp.$nextTick();

        // THEN
        expect(comp.maintenanceStandardItem).toMatchObject(maintenanceStandardItemSample);
      });
    });

    describe('Previous state', () => {
      it('Should go previous state', async () => {
        maintenanceStandardItemServiceStub.find.mockResolvedValue(maintenanceStandardItemSample);
        const wrapper = shallowMount(MaintenanceStandardItemDetails, { global: mountOptions });
        const comp = wrapper.vm;
        await comp.$nextTick();

        comp.previousState();
        await comp.$nextTick();

        expect(routerGoMock).toHaveBeenCalledWith(-1);
      });
    });
  });
});
