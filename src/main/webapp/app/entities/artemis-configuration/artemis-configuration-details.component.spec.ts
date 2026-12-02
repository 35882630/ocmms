import { afterEach, beforeEach, describe, expect, it, vi } from 'vitest';
import { type RouteLocation } from 'vue-router';

import { type MountingOptions, shallowMount } from '@vue/test-utils';

import AlertService from '@/shared/alert/alert.service';

import ArtemisConfigurationDetails from './artemis-configuration-details.vue';

type ArtemisConfigurationDetailsComponentType = InstanceType<typeof ArtemisConfigurationDetails>;

let route: Partial<RouteLocation>;
const routerGoMock = vi.fn();

vi.mock('vue-router', () => ({
  useRoute: () => route,
  useRouter: () => ({ go: routerGoMock }),
}));

const artemisConfigurationSample = { id: 123 };

describe('Component Tests', () => {
  let alertService: AlertService;

  afterEach(() => {
    vi.resetAllMocks();
  });

  describe('ArtemisConfiguration Management Detail Component', () => {
    let artemisConfigurationServiceStub: any;
    let mountOptions: MountingOptions<ArtemisConfigurationDetailsComponentType>['global'];

    beforeEach(() => {
      route = {};
      artemisConfigurationServiceStub = {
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
          artemisConfigurationService: () => artemisConfigurationServiceStub,
        },
      };
    });

    describe('Navigate to details', () => {
      it('Should call load all on init', async () => {
        // GIVEN
        artemisConfigurationServiceStub.find.mockResolvedValue(artemisConfigurationSample);
        route = {
          params: {
            artemisConfigurationId: `${123}`,
          },
        };
        const wrapper = shallowMount(ArtemisConfigurationDetails, { global: mountOptions });
        const comp = wrapper.vm;
        // WHEN
        await comp.$nextTick();

        // THEN
        expect(comp.artemisConfiguration).toMatchObject(artemisConfigurationSample);
      });
    });

    describe('Previous state', () => {
      it('Should go previous state', async () => {
        artemisConfigurationServiceStub.find.mockResolvedValue(artemisConfigurationSample);
        const wrapper = shallowMount(ArtemisConfigurationDetails, { global: mountOptions });
        const comp = wrapper.vm;
        await comp.$nextTick();

        comp.previousState();
        await comp.$nextTick();

        expect(routerGoMock).toHaveBeenCalledWith(-1);
      });
    });
  });
});
