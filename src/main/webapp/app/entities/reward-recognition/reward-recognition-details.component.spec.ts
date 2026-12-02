import { afterEach, beforeEach, describe, expect, it, vi } from 'vitest';
import { type RouteLocation } from 'vue-router';

import { type MountingOptions, shallowMount } from '@vue/test-utils';

import AlertService from '@/shared/alert/alert.service';

import RewardRecognitionDetails from './reward-recognition-details.vue';

type RewardRecognitionDetailsComponentType = InstanceType<typeof RewardRecognitionDetails>;

let route: Partial<RouteLocation>;
const routerGoMock = vi.fn();

vi.mock('vue-router', () => ({
  useRoute: () => route,
  useRouter: () => ({ go: routerGoMock }),
}));

const rewardRecognitionSample = { id: 123 };

describe('Component Tests', () => {
  let alertService: AlertService;

  afterEach(() => {
    vi.resetAllMocks();
  });

  describe('RewardRecognition Management Detail Component', () => {
    let rewardRecognitionServiceStub: any;
    let mountOptions: MountingOptions<RewardRecognitionDetailsComponentType>['global'];

    beforeEach(() => {
      route = {};
      rewardRecognitionServiceStub = {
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
          rewardRecognitionService: () => rewardRecognitionServiceStub,
        },
      };
    });

    describe('Navigate to details', () => {
      it('Should call load all on init', async () => {
        // GIVEN
        rewardRecognitionServiceStub.find.mockResolvedValue(rewardRecognitionSample);
        route = {
          params: {
            rewardRecognitionId: `${123}`,
          },
        };
        const wrapper = shallowMount(RewardRecognitionDetails, { global: mountOptions });
        const comp = wrapper.vm;
        // WHEN
        await comp.$nextTick();

        // THEN
        expect(comp.rewardRecognition).toMatchObject(rewardRecognitionSample);
      });
    });

    describe('Previous state', () => {
      it('Should go previous state', async () => {
        rewardRecognitionServiceStub.find.mockResolvedValue(rewardRecognitionSample);
        const wrapper = shallowMount(RewardRecognitionDetails, { global: mountOptions });
        const comp = wrapper.vm;
        await comp.$nextTick();

        comp.previousState();
        await comp.$nextTick();

        expect(routerGoMock).toHaveBeenCalledWith(-1);
      });
    });
  });
});
