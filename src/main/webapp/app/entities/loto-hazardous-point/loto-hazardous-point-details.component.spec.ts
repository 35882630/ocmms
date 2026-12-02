import { afterEach, beforeEach, describe, expect, it, vi } from 'vitest';
import { type RouteLocation } from 'vue-router';

import { type MountingOptions, shallowMount } from '@vue/test-utils';

import AlertService from '@/shared/alert/alert.service';

import LotoHazardousPointDetails from './loto-hazardous-point-details.vue';

type LotoHazardousPointDetailsComponentType = InstanceType<typeof LotoHazardousPointDetails>;

let route: Partial<RouteLocation>;
const routerGoMock = vi.fn();

vi.mock('vue-router', () => ({
  useRoute: () => route,
  useRouter: () => ({ go: routerGoMock }),
}));

const lotoHazardousPointSample = { id: 123 };

describe('Component Tests', () => {
  let alertService: AlertService;

  afterEach(() => {
    vi.resetAllMocks();
  });

  describe('LotoHazardousPoint Management Detail Component', () => {
    let lotoHazardousPointServiceStub: any;
    let mountOptions: MountingOptions<LotoHazardousPointDetailsComponentType>['global'];

    beforeEach(() => {
      route = {};
      lotoHazardousPointServiceStub = {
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
          lotoHazardousPointService: () => lotoHazardousPointServiceStub,
        },
      };
    });

    describe('Navigate to details', () => {
      it('Should call load all on init', async () => {
        // GIVEN
        lotoHazardousPointServiceStub.find.mockResolvedValue(lotoHazardousPointSample);
        route = {
          params: {
            lotoHazardousPointId: `${123}`,
          },
        };
        const wrapper = shallowMount(LotoHazardousPointDetails, { global: mountOptions });
        const comp = wrapper.vm;
        // WHEN
        await comp.$nextTick();

        // THEN
        expect(comp.lotoHazardousPoint).toMatchObject(lotoHazardousPointSample);
      });
    });

    describe('Previous state', () => {
      it('Should go previous state', async () => {
        lotoHazardousPointServiceStub.find.mockResolvedValue(lotoHazardousPointSample);
        const wrapper = shallowMount(LotoHazardousPointDetails, { global: mountOptions });
        const comp = wrapper.vm;
        await comp.$nextTick();

        comp.previousState();
        await comp.$nextTick();

        expect(routerGoMock).toHaveBeenCalledWith(-1);
      });
    });
  });
});
