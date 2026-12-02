import { afterEach, beforeEach, describe, expect, it, vi } from 'vitest';
import { type RouteLocation } from 'vue-router';

import { type MountingOptions, shallowMount } from '@vue/test-utils';

import AlertService from '@/shared/alert/alert.service';

import EhssRateDetails from './ehss-rate-details.vue';

type EhssRateDetailsComponentType = InstanceType<typeof EhssRateDetails>;

let route: Partial<RouteLocation>;
const routerGoMock = vi.fn();

vi.mock('vue-router', () => ({
  useRoute: () => route,
  useRouter: () => ({ go: routerGoMock }),
}));

const ehssRateSample = { id: 123 };

describe('Component Tests', () => {
  let alertService: AlertService;

  afterEach(() => {
    vi.resetAllMocks();
  });

  describe('EhssRate Management Detail Component', () => {
    let ehssRateServiceStub: any;
    let mountOptions: MountingOptions<EhssRateDetailsComponentType>['global'];

    beforeEach(() => {
      route = {};
      ehssRateServiceStub = {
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
          ehssRateService: () => ehssRateServiceStub,
        },
      };
    });

    describe('Navigate to details', () => {
      it('Should call load all on init', async () => {
        // GIVEN
        ehssRateServiceStub.find.mockResolvedValue(ehssRateSample);
        route = {
          params: {
            ehssRateId: `${123}`,
          },
        };
        const wrapper = shallowMount(EhssRateDetails, { global: mountOptions });
        const comp = wrapper.vm;
        // WHEN
        await comp.$nextTick();

        // THEN
        expect(comp.ehssRate).toMatchObject(ehssRateSample);
      });
    });

    describe('Previous state', () => {
      it('Should go previous state', async () => {
        ehssRateServiceStub.find.mockResolvedValue(ehssRateSample);
        const wrapper = shallowMount(EhssRateDetails, { global: mountOptions });
        const comp = wrapper.vm;
        await comp.$nextTick();

        comp.previousState();
        await comp.$nextTick();

        expect(routerGoMock).toHaveBeenCalledWith(-1);
      });
    });
  });
});
