import { afterEach, beforeEach, describe, expect, it, vi } from 'vitest';
import { type RouteLocation } from 'vue-router';

import { type MountingOptions, shallowMount } from '@vue/test-utils';

import AlertService from '@/shared/alert/alert.service';

import AbcIndicatorDetails from './abc-indicator-details.vue';

type AbcIndicatorDetailsComponentType = InstanceType<typeof AbcIndicatorDetails>;

let route: Partial<RouteLocation>;
const routerGoMock = vi.fn();

vi.mock('vue-router', () => ({
  useRoute: () => route,
  useRouter: () => ({ go: routerGoMock }),
}));

const abcIndicatorSample = { id: 123 };

describe('Component Tests', () => {
  let alertService: AlertService;

  afterEach(() => {
    vi.resetAllMocks();
  });

  describe('AbcIndicator Management Detail Component', () => {
    let abcIndicatorServiceStub: any;
    let mountOptions: MountingOptions<AbcIndicatorDetailsComponentType>['global'];

    beforeEach(() => {
      route = {};
      abcIndicatorServiceStub = {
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
          abcIndicatorService: () => abcIndicatorServiceStub,
        },
      };
    });

    describe('Navigate to details', () => {
      it('Should call load all on init', async () => {
        // GIVEN
        abcIndicatorServiceStub.find.mockResolvedValue(abcIndicatorSample);
        route = {
          params: {
            abcIndicatorId: `${123}`,
          },
        };
        const wrapper = shallowMount(AbcIndicatorDetails, { global: mountOptions });
        const comp = wrapper.vm;
        // WHEN
        await comp.$nextTick();

        // THEN
        expect(comp.abcIndicator).toMatchObject(abcIndicatorSample);
      });
    });

    describe('Previous state', () => {
      it('Should go previous state', async () => {
        abcIndicatorServiceStub.find.mockResolvedValue(abcIndicatorSample);
        const wrapper = shallowMount(AbcIndicatorDetails, { global: mountOptions });
        const comp = wrapper.vm;
        await comp.$nextTick();

        comp.previousState();
        await comp.$nextTick();

        expect(routerGoMock).toHaveBeenCalledWith(-1);
      });
    });
  });
});
