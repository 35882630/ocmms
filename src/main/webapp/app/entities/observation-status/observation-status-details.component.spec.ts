import { afterEach, beforeEach, describe, expect, it, vi } from 'vitest';
import { type RouteLocation } from 'vue-router';

import { type MountingOptions, shallowMount } from '@vue/test-utils';

import AlertService from '@/shared/alert/alert.service';

import ObservationStatusDetails from './observation-status-details.vue';

type ObservationStatusDetailsComponentType = InstanceType<typeof ObservationStatusDetails>;

let route: Partial<RouteLocation>;
const routerGoMock = vi.fn();

vi.mock('vue-router', () => ({
  useRoute: () => route,
  useRouter: () => ({ go: routerGoMock }),
}));

const observationStatusSample = { id: 123 };

describe('Component Tests', () => {
  let alertService: AlertService;

  afterEach(() => {
    vi.resetAllMocks();
  });

  describe('ObservationStatus Management Detail Component', () => {
    let observationStatusServiceStub: any;
    let mountOptions: MountingOptions<ObservationStatusDetailsComponentType>['global'];

    beforeEach(() => {
      route = {};
      observationStatusServiceStub = {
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
          observationStatusService: () => observationStatusServiceStub,
        },
      };
    });

    describe('Navigate to details', () => {
      it('Should call load all on init', async () => {
        // GIVEN
        observationStatusServiceStub.find.mockResolvedValue(observationStatusSample);
        route = {
          params: {
            observationStatusId: `${123}`,
          },
        };
        const wrapper = shallowMount(ObservationStatusDetails, { global: mountOptions });
        const comp = wrapper.vm;
        // WHEN
        await comp.$nextTick();

        // THEN
        expect(comp.observationStatus).toMatchObject(observationStatusSample);
      });
    });

    describe('Previous state', () => {
      it('Should go previous state', async () => {
        observationStatusServiceStub.find.mockResolvedValue(observationStatusSample);
        const wrapper = shallowMount(ObservationStatusDetails, { global: mountOptions });
        const comp = wrapper.vm;
        await comp.$nextTick();

        comp.previousState();
        await comp.$nextTick();

        expect(routerGoMock).toHaveBeenCalledWith(-1);
      });
    });
  });
});
