import { afterEach, beforeEach, describe, expect, it, vi } from 'vitest';
import { type RouteLocation } from 'vue-router';

import { type MountingOptions, shallowMount } from '@vue/test-utils';

import AlertService from '@/shared/alert/alert.service';

import VisitorRegistrationDetails from './visitor-registration-details.vue';

type VisitorRegistrationDetailsComponentType = InstanceType<typeof VisitorRegistrationDetails>;

let route: Partial<RouteLocation>;
const routerGoMock = vi.fn();

vi.mock('vue-router', () => ({
  useRoute: () => route,
  useRouter: () => ({ go: routerGoMock }),
}));

const visitorRegistrationSample = { id: 123 };

describe('Component Tests', () => {
  let alertService: AlertService;

  afterEach(() => {
    vi.resetAllMocks();
  });

  describe('VisitorRegistration Management Detail Component', () => {
    let visitorRegistrationServiceStub: any;
    let mountOptions: MountingOptions<VisitorRegistrationDetailsComponentType>['global'];

    beforeEach(() => {
      route = {};
      visitorRegistrationServiceStub = {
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
          visitorRegistrationService: () => visitorRegistrationServiceStub,
        },
      };
    });

    describe('Navigate to details', () => {
      it('Should call load all on init', async () => {
        // GIVEN
        visitorRegistrationServiceStub.find.mockResolvedValue(visitorRegistrationSample);
        route = {
          params: {
            visitorRegistrationId: `${123}`,
          },
        };
        const wrapper = shallowMount(VisitorRegistrationDetails, { global: mountOptions });
        const comp = wrapper.vm;
        // WHEN
        await comp.$nextTick();

        // THEN
        expect(comp.visitorRegistration).toMatchObject(visitorRegistrationSample);
      });
    });

    describe('Previous state', () => {
      it('Should go previous state', async () => {
        visitorRegistrationServiceStub.find.mockResolvedValue(visitorRegistrationSample);
        const wrapper = shallowMount(VisitorRegistrationDetails, { global: mountOptions });
        const comp = wrapper.vm;
        await comp.$nextTick();

        comp.previousState();
        await comp.$nextTick();

        expect(routerGoMock).toHaveBeenCalledWith(-1);
      });
    });
  });
});
