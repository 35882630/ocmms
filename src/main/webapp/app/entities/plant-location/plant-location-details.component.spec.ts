import { afterEach, beforeEach, describe, expect, it, vi } from 'vitest';
import { type RouteLocation } from 'vue-router';

import { type MountingOptions, shallowMount } from '@vue/test-utils';

import AlertService from '@/shared/alert/alert.service';

import PlantLocationDetails from './plant-location-details.vue';

type PlantLocationDetailsComponentType = InstanceType<typeof PlantLocationDetails>;

let route: Partial<RouteLocation>;
const routerGoMock = vi.fn();

vi.mock('vue-router', () => ({
  useRoute: () => route,
  useRouter: () => ({ go: routerGoMock }),
}));

const plantLocationSample = { id: 123 };

describe('Component Tests', () => {
  let alertService: AlertService;

  afterEach(() => {
    vi.resetAllMocks();
  });

  describe('PlantLocation Management Detail Component', () => {
    let plantLocationServiceStub: any;
    let mountOptions: MountingOptions<PlantLocationDetailsComponentType>['global'];

    beforeEach(() => {
      route = {};
      plantLocationServiceStub = {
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
          plantLocationService: () => plantLocationServiceStub,
        },
      };
    });

    describe('Navigate to details', () => {
      it('Should call load all on init', async () => {
        // GIVEN
        plantLocationServiceStub.find.mockResolvedValue(plantLocationSample);
        route = {
          params: {
            plantLocationId: `${123}`,
          },
        };
        const wrapper = shallowMount(PlantLocationDetails, { global: mountOptions });
        const comp = wrapper.vm;
        // WHEN
        await comp.$nextTick();

        // THEN
        expect(comp.plantLocation).toMatchObject(plantLocationSample);
      });
    });

    describe('Previous state', () => {
      it('Should go previous state', async () => {
        plantLocationServiceStub.find.mockResolvedValue(plantLocationSample);
        const wrapper = shallowMount(PlantLocationDetails, { global: mountOptions });
        const comp = wrapper.vm;
        await comp.$nextTick();

        comp.previousState();
        await comp.$nextTick();

        expect(routerGoMock).toHaveBeenCalledWith(-1);
      });
    });
  });
});
