import { afterEach, beforeEach, describe, expect, it, vi } from 'vitest';
import { type RouteLocation } from 'vue-router';

import { type MountingOptions, shallowMount } from '@vue/test-utils';

import AlertService from '@/shared/alert/alert.service';

import SolarPanelModelDetails from './solar-panel-model-details.vue';

type SolarPanelModelDetailsComponentType = InstanceType<typeof SolarPanelModelDetails>;

let route: Partial<RouteLocation>;
const routerGoMock = vi.fn();

vi.mock('vue-router', () => ({
  useRoute: () => route,
  useRouter: () => ({ go: routerGoMock }),
}));

const solarPanelModelSample = { id: 123 };

describe('Component Tests', () => {
  let alertService: AlertService;

  afterEach(() => {
    vi.resetAllMocks();
  });

  describe('SolarPanelModel Management Detail Component', () => {
    let solarPanelModelServiceStub: any;
    let mountOptions: MountingOptions<SolarPanelModelDetailsComponentType>['global'];

    beforeEach(() => {
      route = {};
      solarPanelModelServiceStub = {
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
          solarPanelModelService: () => solarPanelModelServiceStub,
        },
      };
    });

    describe('Navigate to details', () => {
      it('Should call load all on init', async () => {
        // GIVEN
        solarPanelModelServiceStub.find.mockResolvedValue(solarPanelModelSample);
        route = {
          params: {
            solarPanelModelId: `${123}`,
          },
        };
        const wrapper = shallowMount(SolarPanelModelDetails, { global: mountOptions });
        const comp = wrapper.vm;
        // WHEN
        await comp.$nextTick();

        // THEN
        expect(comp.solarPanelModel).toMatchObject(solarPanelModelSample);
      });
    });

    describe('Previous state', () => {
      it('Should go previous state', async () => {
        solarPanelModelServiceStub.find.mockResolvedValue(solarPanelModelSample);
        const wrapper = shallowMount(SolarPanelModelDetails, { global: mountOptions });
        const comp = wrapper.vm;
        await comp.$nextTick();

        comp.previousState();
        await comp.$nextTick();

        expect(routerGoMock).toHaveBeenCalledWith(-1);
      });
    });
  });
});
