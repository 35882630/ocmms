import { afterEach, beforeEach, describe, expect, it, vi } from 'vitest';
import { type RouteLocation } from 'vue-router';

import { type MountingOptions, shallowMount } from '@vue/test-utils';

import AlertService from '@/shared/alert/alert.service';

import QualityRateDetails from './quality-rate-details.vue';

type QualityRateDetailsComponentType = InstanceType<typeof QualityRateDetails>;

let route: Partial<RouteLocation>;
const routerGoMock = vi.fn();

vi.mock('vue-router', () => ({
  useRoute: () => route,
  useRouter: () => ({ go: routerGoMock }),
}));

const qualityRateSample = { id: 123 };

describe('Component Tests', () => {
  let alertService: AlertService;

  afterEach(() => {
    vi.resetAllMocks();
  });

  describe('QualityRate Management Detail Component', () => {
    let qualityRateServiceStub: any;
    let mountOptions: MountingOptions<QualityRateDetailsComponentType>['global'];

    beforeEach(() => {
      route = {};
      qualityRateServiceStub = {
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
          qualityRateService: () => qualityRateServiceStub,
        },
      };
    });

    describe('Navigate to details', () => {
      it('Should call load all on init', async () => {
        // GIVEN
        qualityRateServiceStub.find.mockResolvedValue(qualityRateSample);
        route = {
          params: {
            qualityRateId: `${123}`,
          },
        };
        const wrapper = shallowMount(QualityRateDetails, { global: mountOptions });
        const comp = wrapper.vm;
        // WHEN
        await comp.$nextTick();

        // THEN
        expect(comp.qualityRate).toMatchObject(qualityRateSample);
      });
    });

    describe('Previous state', () => {
      it('Should go previous state', async () => {
        qualityRateServiceStub.find.mockResolvedValue(qualityRateSample);
        const wrapper = shallowMount(QualityRateDetails, { global: mountOptions });
        const comp = wrapper.vm;
        await comp.$nextTick();

        comp.previousState();
        await comp.$nextTick();

        expect(routerGoMock).toHaveBeenCalledWith(-1);
      });
    });
  });
});
