import { afterEach, beforeEach, describe, expect, it, vi } from 'vitest';
import { type RouteLocation } from 'vue-router';

import { type MountingOptions, shallowMount } from '@vue/test-utils';

import AlertService from '@/shared/alert/alert.service';

import OnStreamFactorDetails from './on-stream-factor-details.vue';

type OnStreamFactorDetailsComponentType = InstanceType<typeof OnStreamFactorDetails>;

let route: Partial<RouteLocation>;
const routerGoMock = vi.fn();

vi.mock('vue-router', () => ({
  useRoute: () => route,
  useRouter: () => ({ go: routerGoMock }),
}));

const onStreamFactorSample = { id: 123 };

describe('Component Tests', () => {
  let alertService: AlertService;

  afterEach(() => {
    vi.resetAllMocks();
  });

  describe('OnStreamFactor Management Detail Component', () => {
    let onStreamFactorServiceStub: any;
    let mountOptions: MountingOptions<OnStreamFactorDetailsComponentType>['global'];

    beforeEach(() => {
      route = {};
      onStreamFactorServiceStub = {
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
          onStreamFactorService: () => onStreamFactorServiceStub,
        },
      };
    });

    describe('Navigate to details', () => {
      it('Should call load all on init', async () => {
        // GIVEN
        onStreamFactorServiceStub.find.mockResolvedValue(onStreamFactorSample);
        route = {
          params: {
            onStreamFactorId: `${123}`,
          },
        };
        const wrapper = shallowMount(OnStreamFactorDetails, { global: mountOptions });
        const comp = wrapper.vm;
        // WHEN
        await comp.$nextTick();

        // THEN
        expect(comp.onStreamFactor).toMatchObject(onStreamFactorSample);
      });
    });

    describe('Previous state', () => {
      it('Should go previous state', async () => {
        onStreamFactorServiceStub.find.mockResolvedValue(onStreamFactorSample);
        const wrapper = shallowMount(OnStreamFactorDetails, { global: mountOptions });
        const comp = wrapper.vm;
        await comp.$nextTick();

        comp.previousState();
        await comp.$nextTick();

        expect(routerGoMock).toHaveBeenCalledWith(-1);
      });
    });
  });
});
