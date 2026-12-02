import { afterEach, beforeEach, describe, expect, it, vi } from 'vitest';
import { type RouteLocation } from 'vue-router';

import { type MountingOptions, shallowMount } from '@vue/test-utils';

import AlertService from '@/shared/alert/alert.service';

import LowTemperatureWorkPermitDetails from './low-temperature-work-permit-details.vue';

type LowTemperatureWorkPermitDetailsComponentType = InstanceType<typeof LowTemperatureWorkPermitDetails>;

let route: Partial<RouteLocation>;
const routerGoMock = vi.fn();

vi.mock('vue-router', () => ({
  useRoute: () => route,
  useRouter: () => ({ go: routerGoMock }),
}));

const lowTemperatureWorkPermitSample = { id: 123 };

describe('Component Tests', () => {
  let alertService: AlertService;

  afterEach(() => {
    vi.resetAllMocks();
  });

  describe('LowTemperatureWorkPermit Management Detail Component', () => {
    let lowTemperatureWorkPermitServiceStub: any;
    let mountOptions: MountingOptions<LowTemperatureWorkPermitDetailsComponentType>['global'];

    beforeEach(() => {
      route = {};
      lowTemperatureWorkPermitServiceStub = {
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
          lowTemperatureWorkPermitService: () => lowTemperatureWorkPermitServiceStub,
        },
      };
    });

    describe('Navigate to details', () => {
      it('Should call load all on init', async () => {
        // GIVEN
        lowTemperatureWorkPermitServiceStub.find.mockResolvedValue(lowTemperatureWorkPermitSample);
        route = {
          params: {
            lowTemperatureWorkPermitId: `${123}`,
          },
        };
        const wrapper = shallowMount(LowTemperatureWorkPermitDetails, { global: mountOptions });
        const comp = wrapper.vm;
        // WHEN
        await comp.$nextTick();

        // THEN
        expect(comp.lowTemperatureWorkPermit).toMatchObject(lowTemperatureWorkPermitSample);
      });
    });

    describe('Previous state', () => {
      it('Should go previous state', async () => {
        lowTemperatureWorkPermitServiceStub.find.mockResolvedValue(lowTemperatureWorkPermitSample);
        const wrapper = shallowMount(LowTemperatureWorkPermitDetails, { global: mountOptions });
        const comp = wrapper.vm;
        await comp.$nextTick();

        comp.previousState();
        await comp.$nextTick();

        expect(routerGoMock).toHaveBeenCalledWith(-1);
      });
    });
  });
});
