import { afterEach, beforeEach, describe, expect, it, vi } from 'vitest';
import { type RouteLocation } from 'vue-router';

import { type MountingOptions, shallowMount } from '@vue/test-utils';

import AlertService from '@/shared/alert/alert.service';

import PlantSectionDetails from './plant-section-details.vue';

type PlantSectionDetailsComponentType = InstanceType<typeof PlantSectionDetails>;

let route: Partial<RouteLocation>;
const routerGoMock = vi.fn();

vi.mock('vue-router', () => ({
  useRoute: () => route,
  useRouter: () => ({ go: routerGoMock }),
}));

const plantSectionSample = { id: 123 };

describe('Component Tests', () => {
  let alertService: AlertService;

  afterEach(() => {
    vi.resetAllMocks();
  });

  describe('PlantSection Management Detail Component', () => {
    let plantSectionServiceStub: any;
    let mountOptions: MountingOptions<PlantSectionDetailsComponentType>['global'];

    beforeEach(() => {
      route = {};
      plantSectionServiceStub = {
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
          plantSectionService: () => plantSectionServiceStub,
        },
      };
    });

    describe('Navigate to details', () => {
      it('Should call load all on init', async () => {
        // GIVEN
        plantSectionServiceStub.find.mockResolvedValue(plantSectionSample);
        route = {
          params: {
            plantSectionId: `${123}`,
          },
        };
        const wrapper = shallowMount(PlantSectionDetails, { global: mountOptions });
        const comp = wrapper.vm;
        // WHEN
        await comp.$nextTick();

        // THEN
        expect(comp.plantSection).toMatchObject(plantSectionSample);
      });
    });

    describe('Previous state', () => {
      it('Should go previous state', async () => {
        plantSectionServiceStub.find.mockResolvedValue(plantSectionSample);
        const wrapper = shallowMount(PlantSectionDetails, { global: mountOptions });
        const comp = wrapper.vm;
        await comp.$nextTick();

        comp.previousState();
        await comp.$nextTick();

        expect(routerGoMock).toHaveBeenCalledWith(-1);
      });
    });
  });
});
