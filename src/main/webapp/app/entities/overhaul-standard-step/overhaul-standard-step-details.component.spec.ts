import { afterEach, beforeEach, describe, expect, it, vi } from 'vitest';
import { type RouteLocation } from 'vue-router';

import { type MountingOptions, shallowMount } from '@vue/test-utils';

import AlertService from '@/shared/alert/alert.service';

import OverhaulStandardStepDetails from './overhaul-standard-step-details.vue';

type OverhaulStandardStepDetailsComponentType = InstanceType<typeof OverhaulStandardStepDetails>;

let route: Partial<RouteLocation>;
const routerGoMock = vi.fn();

vi.mock('vue-router', () => ({
  useRoute: () => route,
  useRouter: () => ({ go: routerGoMock }),
}));

const overhaulStandardStepSample = { id: 123 };

describe('Component Tests', () => {
  let alertService: AlertService;

  afterEach(() => {
    vi.resetAllMocks();
  });

  describe('OverhaulStandardStep Management Detail Component', () => {
    let overhaulStandardStepServiceStub: any;
    let mountOptions: MountingOptions<OverhaulStandardStepDetailsComponentType>['global'];

    beforeEach(() => {
      route = {};
      overhaulStandardStepServiceStub = {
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
          overhaulStandardStepService: () => overhaulStandardStepServiceStub,
        },
      };
    });

    describe('Navigate to details', () => {
      it('Should call load all on init', async () => {
        // GIVEN
        overhaulStandardStepServiceStub.find.mockResolvedValue(overhaulStandardStepSample);
        route = {
          params: {
            overhaulStandardStepId: `${123}`,
          },
        };
        const wrapper = shallowMount(OverhaulStandardStepDetails, { global: mountOptions });
        const comp = wrapper.vm;
        // WHEN
        await comp.$nextTick();

        // THEN
        expect(comp.overhaulStandardStep).toMatchObject(overhaulStandardStepSample);
      });
    });

    describe('Previous state', () => {
      it('Should go previous state', async () => {
        overhaulStandardStepServiceStub.find.mockResolvedValue(overhaulStandardStepSample);
        const wrapper = shallowMount(OverhaulStandardStepDetails, { global: mountOptions });
        const comp = wrapper.vm;
        await comp.$nextTick();

        comp.previousState();
        await comp.$nextTick();

        expect(routerGoMock).toHaveBeenCalledWith(-1);
      });
    });
  });
});
