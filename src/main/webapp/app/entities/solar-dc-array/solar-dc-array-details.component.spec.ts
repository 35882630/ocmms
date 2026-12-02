import { afterEach, beforeEach, describe, expect, it, vi } from 'vitest';
import { type RouteLocation } from 'vue-router';

import { type MountingOptions, shallowMount } from '@vue/test-utils';

import AlertService from '@/shared/alert/alert.service';

import SolarDcArrayDetails from './solar-dc-array-details.vue';

type SolarDcArrayDetailsComponentType = InstanceType<typeof SolarDcArrayDetails>;

let route: Partial<RouteLocation>;
const routerGoMock = vi.fn();

vi.mock('vue-router', () => ({
  useRoute: () => route,
  useRouter: () => ({ go: routerGoMock }),
}));

const solarDcArraySample = { id: 123 };

describe('Component Tests', () => {
  let alertService: AlertService;

  afterEach(() => {
    vi.resetAllMocks();
  });

  describe('SolarDcArray Management Detail Component', () => {
    let solarDcArrayServiceStub: any;
    let mountOptions: MountingOptions<SolarDcArrayDetailsComponentType>['global'];

    beforeEach(() => {
      route = {};
      solarDcArrayServiceStub = {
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
          solarDcArrayService: () => solarDcArrayServiceStub,
        },
      };
    });

    describe('Navigate to details', () => {
      it('Should call load all on init', async () => {
        // GIVEN
        solarDcArrayServiceStub.find.mockResolvedValue(solarDcArraySample);
        route = {
          params: {
            solarDcArrayId: `${123}`,
          },
        };
        const wrapper = shallowMount(SolarDcArrayDetails, { global: mountOptions });
        const comp = wrapper.vm;
        // WHEN
        await comp.$nextTick();

        // THEN
        expect(comp.solarDcArray).toMatchObject(solarDcArraySample);
      });
    });

    describe('Previous state', () => {
      it('Should go previous state', async () => {
        solarDcArrayServiceStub.find.mockResolvedValue(solarDcArraySample);
        const wrapper = shallowMount(SolarDcArrayDetails, { global: mountOptions });
        const comp = wrapper.vm;
        await comp.$nextTick();

        comp.previousState();
        await comp.$nextTick();

        expect(routerGoMock).toHaveBeenCalledWith(-1);
      });
    });
  });
});
