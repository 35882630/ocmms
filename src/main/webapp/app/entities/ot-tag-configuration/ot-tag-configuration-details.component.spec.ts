import { afterEach, beforeEach, describe, expect, it, vi } from 'vitest';
import { type RouteLocation } from 'vue-router';

import { type MountingOptions, shallowMount } from '@vue/test-utils';

import AlertService from '@/shared/alert/alert.service';

import OtTagConfigurationDetails from './ot-tag-configuration-details.vue';

type OtTagConfigurationDetailsComponentType = InstanceType<typeof OtTagConfigurationDetails>;

let route: Partial<RouteLocation>;
const routerGoMock = vi.fn();

vi.mock('vue-router', () => ({
  useRoute: () => route,
  useRouter: () => ({ go: routerGoMock }),
}));

const otTagConfigurationSample = { id: 123 };

describe('Component Tests', () => {
  let alertService: AlertService;

  afterEach(() => {
    vi.resetAllMocks();
  });

  describe('OtTagConfiguration Management Detail Component', () => {
    let otTagConfigurationServiceStub: any;
    let mountOptions: MountingOptions<OtTagConfigurationDetailsComponentType>['global'];

    beforeEach(() => {
      route = {};
      otTagConfigurationServiceStub = {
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
          otTagConfigurationService: () => otTagConfigurationServiceStub,
        },
      };
    });

    describe('Navigate to details', () => {
      it('Should call load all on init', async () => {
        // GIVEN
        otTagConfigurationServiceStub.find.mockResolvedValue(otTagConfigurationSample);
        route = {
          params: {
            otTagConfigurationId: `${123}`,
          },
        };
        const wrapper = shallowMount(OtTagConfigurationDetails, { global: mountOptions });
        const comp = wrapper.vm;
        // WHEN
        await comp.$nextTick();

        // THEN
        expect(comp.otTagConfiguration).toMatchObject(otTagConfigurationSample);
      });
    });

    describe('Previous state', () => {
      it('Should go previous state', async () => {
        otTagConfigurationServiceStub.find.mockResolvedValue(otTagConfigurationSample);
        const wrapper = shallowMount(OtTagConfigurationDetails, { global: mountOptions });
        const comp = wrapper.vm;
        await comp.$nextTick();

        comp.previousState();
        await comp.$nextTick();

        expect(routerGoMock).toHaveBeenCalledWith(-1);
      });
    });
  });
});
