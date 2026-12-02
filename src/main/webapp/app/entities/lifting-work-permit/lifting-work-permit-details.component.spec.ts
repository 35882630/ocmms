import { afterEach, beforeEach, describe, expect, it, vi } from 'vitest';
import { type RouteLocation } from 'vue-router';

import { type MountingOptions, shallowMount } from '@vue/test-utils';

import AlertService from '@/shared/alert/alert.service';

import LiftingWorkPermitDetails from './lifting-work-permit-details.vue';

type LiftingWorkPermitDetailsComponentType = InstanceType<typeof LiftingWorkPermitDetails>;

let route: Partial<RouteLocation>;
const routerGoMock = vi.fn();

vi.mock('vue-router', () => ({
  useRoute: () => route,
  useRouter: () => ({ go: routerGoMock }),
}));

const liftingWorkPermitSample = { id: 123 };

describe('Component Tests', () => {
  let alertService: AlertService;

  afterEach(() => {
    vi.resetAllMocks();
  });

  describe('LiftingWorkPermit Management Detail Component', () => {
    let liftingWorkPermitServiceStub: any;
    let mountOptions: MountingOptions<LiftingWorkPermitDetailsComponentType>['global'];

    beforeEach(() => {
      route = {};
      liftingWorkPermitServiceStub = {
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
          liftingWorkPermitService: () => liftingWorkPermitServiceStub,
        },
      };
    });

    describe('Navigate to details', () => {
      it('Should call load all on init', async () => {
        // GIVEN
        liftingWorkPermitServiceStub.find.mockResolvedValue(liftingWorkPermitSample);
        route = {
          params: {
            liftingWorkPermitId: `${123}`,
          },
        };
        const wrapper = shallowMount(LiftingWorkPermitDetails, { global: mountOptions });
        const comp = wrapper.vm;
        // WHEN
        await comp.$nextTick();

        // THEN
        expect(comp.liftingWorkPermit).toMatchObject(liftingWorkPermitSample);
      });
    });

    describe('Previous state', () => {
      it('Should go previous state', async () => {
        liftingWorkPermitServiceStub.find.mockResolvedValue(liftingWorkPermitSample);
        const wrapper = shallowMount(LiftingWorkPermitDetails, { global: mountOptions });
        const comp = wrapper.vm;
        await comp.$nextTick();

        comp.previousState();
        await comp.$nextTick();

        expect(routerGoMock).toHaveBeenCalledWith(-1);
      });
    });
  });
});
