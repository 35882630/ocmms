import { afterEach, beforeEach, describe, expect, it, vi } from 'vitest';
import { type RouteLocation } from 'vue-router';

import { type MountingOptions, shallowMount } from '@vue/test-utils';

import AlertService from '@/shared/alert/alert.service';

import FunctionalLocationDetails from './functional-location-details.vue';

type FunctionalLocationDetailsComponentType = InstanceType<typeof FunctionalLocationDetails>;

let route: Partial<RouteLocation>;
const routerGoMock = vi.fn();

vi.mock('vue-router', () => ({
  useRoute: () => route,
  useRouter: () => ({ go: routerGoMock }),
}));

const functionalLocationSample = { id: 123 };

describe('Component Tests', () => {
  let alertService: AlertService;

  afterEach(() => {
    vi.resetAllMocks();
  });

  describe('FunctionalLocation Management Detail Component', () => {
    let functionalLocationServiceStub: any;
    let mountOptions: MountingOptions<FunctionalLocationDetailsComponentType>['global'];

    beforeEach(() => {
      route = {};
      functionalLocationServiceStub = {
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
          functionalLocationService: () => functionalLocationServiceStub,
        },
      };
    });

    describe('Navigate to details', () => {
      it('Should call load all on init', async () => {
        // GIVEN
        functionalLocationServiceStub.find.mockResolvedValue(functionalLocationSample);
        route = {
          params: {
            functionalLocationId: `${123}`,
          },
        };
        const wrapper = shallowMount(FunctionalLocationDetails, { global: mountOptions });
        const comp = wrapper.vm;
        // WHEN
        await comp.$nextTick();

        // THEN
        expect(comp.functionalLocation).toMatchObject(functionalLocationSample);
      });
    });

    describe('Previous state', () => {
      it('Should go previous state', async () => {
        functionalLocationServiceStub.find.mockResolvedValue(functionalLocationSample);
        const wrapper = shallowMount(FunctionalLocationDetails, { global: mountOptions });
        const comp = wrapper.vm;
        await comp.$nextTick();

        comp.previousState();
        await comp.$nextTick();

        expect(routerGoMock).toHaveBeenCalledWith(-1);
      });
    });
  });
});
