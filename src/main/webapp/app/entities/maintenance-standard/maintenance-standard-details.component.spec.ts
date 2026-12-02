import { afterEach, beforeEach, describe, expect, it, vi } from 'vitest';
import { type RouteLocation } from 'vue-router';

import { type MountingOptions, shallowMount } from '@vue/test-utils';

import AlertService from '@/shared/alert/alert.service';

import MaintenanceStandardDetails from './maintenance-standard-details.vue';

type MaintenanceStandardDetailsComponentType = InstanceType<typeof MaintenanceStandardDetails>;

let route: Partial<RouteLocation>;
const routerGoMock = vi.fn();

vi.mock('vue-router', () => ({
  useRoute: () => route,
  useRouter: () => ({ go: routerGoMock }),
}));

const maintenanceStandardSample = { id: 123 };

describe('Component Tests', () => {
  let alertService: AlertService;

  afterEach(() => {
    vi.resetAllMocks();
  });

  describe('MaintenanceStandard Management Detail Component', () => {
    let maintenanceStandardServiceStub: any;
    let mountOptions: MountingOptions<MaintenanceStandardDetailsComponentType>['global'];

    beforeEach(() => {
      route = {};
      maintenanceStandardServiceStub = {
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
          maintenanceStandardService: () => maintenanceStandardServiceStub,
        },
      };
    });

    describe('Navigate to details', () => {
      it('Should call load all on init', async () => {
        // GIVEN
        maintenanceStandardServiceStub.find.mockResolvedValue(maintenanceStandardSample);
        route = {
          params: {
            maintenanceStandardId: `${123}`,
          },
        };
        const wrapper = shallowMount(MaintenanceStandardDetails, { global: mountOptions });
        const comp = wrapper.vm;
        // WHEN
        await comp.$nextTick();

        // THEN
        expect(comp.maintenanceStandard).toMatchObject(maintenanceStandardSample);
      });
    });

    describe('Previous state', () => {
      it('Should go previous state', async () => {
        maintenanceStandardServiceStub.find.mockResolvedValue(maintenanceStandardSample);
        const wrapper = shallowMount(MaintenanceStandardDetails, { global: mountOptions });
        const comp = wrapper.vm;
        await comp.$nextTick();

        comp.previousState();
        await comp.$nextTick();

        expect(routerGoMock).toHaveBeenCalledWith(-1);
      });
    });
  });
});
