import { afterEach, beforeEach, describe, expect, it, vi } from 'vitest';
import { type RouteLocation } from 'vue-router';

import { type MountingOptions, shallowMount } from '@vue/test-utils';

import AlertService from '@/shared/alert/alert.service';

import EffectiveCapabilityDetails from './effective-capability-details.vue';

type EffectiveCapabilityDetailsComponentType = InstanceType<typeof EffectiveCapabilityDetails>;

let route: Partial<RouteLocation>;
const routerGoMock = vi.fn();

vi.mock('vue-router', () => ({
  useRoute: () => route,
  useRouter: () => ({ go: routerGoMock }),
}));

const effectiveCapabilitySample = { id: 123 };

describe('Component Tests', () => {
  let alertService: AlertService;

  afterEach(() => {
    vi.resetAllMocks();
  });

  describe('EffectiveCapability Management Detail Component', () => {
    let effectiveCapabilityServiceStub: any;
    let mountOptions: MountingOptions<EffectiveCapabilityDetailsComponentType>['global'];

    beforeEach(() => {
      route = {};
      effectiveCapabilityServiceStub = {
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
          effectiveCapabilityService: () => effectiveCapabilityServiceStub,
        },
      };
    });

    describe('Navigate to details', () => {
      it('Should call load all on init', async () => {
        // GIVEN
        effectiveCapabilityServiceStub.find.mockResolvedValue(effectiveCapabilitySample);
        route = {
          params: {
            effectiveCapabilityId: `${123}`,
          },
        };
        const wrapper = shallowMount(EffectiveCapabilityDetails, { global: mountOptions });
        const comp = wrapper.vm;
        // WHEN
        await comp.$nextTick();

        // THEN
        expect(comp.effectiveCapability).toMatchObject(effectiveCapabilitySample);
      });
    });

    describe('Previous state', () => {
      it('Should go previous state', async () => {
        effectiveCapabilityServiceStub.find.mockResolvedValue(effectiveCapabilitySample);
        const wrapper = shallowMount(EffectiveCapabilityDetails, { global: mountOptions });
        const comp = wrapper.vm;
        await comp.$nextTick();

        comp.previousState();
        await comp.$nextTick();

        expect(routerGoMock).toHaveBeenCalledWith(-1);
      });
    });
  });
});
