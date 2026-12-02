import { afterEach, beforeEach, describe, expect, it, vi } from 'vitest';
import { type RouteLocation } from 'vue-router';

import { type MountingOptions, shallowMount } from '@vue/test-utils';

import AlertService from '@/shared/alert/alert.service';

import HotWorkPermitDetails from './hot-work-permit-details.vue';

type HotWorkPermitDetailsComponentType = InstanceType<typeof HotWorkPermitDetails>;

let route: Partial<RouteLocation>;
const routerGoMock = vi.fn();

vi.mock('vue-router', () => ({
  useRoute: () => route,
  useRouter: () => ({ go: routerGoMock }),
}));

const hotWorkPermitSample = { id: 123 };

describe('Component Tests', () => {
  let alertService: AlertService;

  afterEach(() => {
    vi.resetAllMocks();
  });

  describe('HotWorkPermit Management Detail Component', () => {
    let hotWorkPermitServiceStub: any;
    let mountOptions: MountingOptions<HotWorkPermitDetailsComponentType>['global'];

    beforeEach(() => {
      route = {};
      hotWorkPermitServiceStub = {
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
          hotWorkPermitService: () => hotWorkPermitServiceStub,
        },
      };
    });

    describe('Navigate to details', () => {
      it('Should call load all on init', async () => {
        // GIVEN
        hotWorkPermitServiceStub.find.mockResolvedValue(hotWorkPermitSample);
        route = {
          params: {
            hotWorkPermitId: `${123}`,
          },
        };
        const wrapper = shallowMount(HotWorkPermitDetails, { global: mountOptions });
        const comp = wrapper.vm;
        // WHEN
        await comp.$nextTick();

        // THEN
        expect(comp.hotWorkPermit).toMatchObject(hotWorkPermitSample);
      });
    });

    describe('Previous state', () => {
      it('Should go previous state', async () => {
        hotWorkPermitServiceStub.find.mockResolvedValue(hotWorkPermitSample);
        const wrapper = shallowMount(HotWorkPermitDetails, { global: mountOptions });
        const comp = wrapper.vm;
        await comp.$nextTick();

        comp.previousState();
        await comp.$nextTick();

        expect(routerGoMock).toHaveBeenCalledWith(-1);
      });
    });
  });
});
