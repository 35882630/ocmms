import { afterEach, beforeEach, describe, expect, it, vi } from 'vitest';
import { type RouteLocation } from 'vue-router';

import { type MountingOptions, shallowMount } from '@vue/test-utils';

import AlertService from '@/shared/alert/alert.service';

import ObservationHazardousDetails from './observation-hazardous-details.vue';

type ObservationHazardousDetailsComponentType = InstanceType<typeof ObservationHazardousDetails>;

let route: Partial<RouteLocation>;
const routerGoMock = vi.fn();

vi.mock('vue-router', () => ({
  useRoute: () => route,
  useRouter: () => ({ go: routerGoMock }),
}));

const observationHazardousSample = { id: 123 };

describe('Component Tests', () => {
  let alertService: AlertService;

  afterEach(() => {
    vi.resetAllMocks();
  });

  describe('ObservationHazardous Management Detail Component', () => {
    let observationHazardousServiceStub: any;
    let mountOptions: MountingOptions<ObservationHazardousDetailsComponentType>['global'];

    beforeEach(() => {
      route = {};
      observationHazardousServiceStub = {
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
          observationHazardousService: () => observationHazardousServiceStub,
        },
      };
    });

    describe('Navigate to details', () => {
      it('Should call load all on init', async () => {
        // GIVEN
        observationHazardousServiceStub.find.mockResolvedValue(observationHazardousSample);
        route = {
          params: {
            observationHazardousId: `${123}`,
          },
        };
        const wrapper = shallowMount(ObservationHazardousDetails, { global: mountOptions });
        const comp = wrapper.vm;
        // WHEN
        await comp.$nextTick();

        // THEN
        expect(comp.observationHazardous).toMatchObject(observationHazardousSample);
      });
    });

    describe('Previous state', () => {
      it('Should go previous state', async () => {
        observationHazardousServiceStub.find.mockResolvedValue(observationHazardousSample);
        const wrapper = shallowMount(ObservationHazardousDetails, { global: mountOptions });
        const comp = wrapper.vm;
        await comp.$nextTick();

        comp.previousState();
        await comp.$nextTick();

        expect(routerGoMock).toHaveBeenCalledWith(-1);
      });
    });
  });
});
