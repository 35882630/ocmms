import { afterEach, beforeEach, describe, expect, it, vi } from 'vitest';
import { type RouteLocation } from 'vue-router';

import { type MountingOptions, shallowMount } from '@vue/test-utils';

import AlertService from '@/shared/alert/alert.service';

import OtDeviceDetails from './ot-device-details.vue';

type OtDeviceDetailsComponentType = InstanceType<typeof OtDeviceDetails>;

let route: Partial<RouteLocation>;
const routerGoMock = vi.fn();

vi.mock('vue-router', () => ({
  useRoute: () => route,
  useRouter: () => ({ go: routerGoMock }),
}));

const otDeviceSample = { id: 123 };

describe('Component Tests', () => {
  let alertService: AlertService;

  afterEach(() => {
    vi.resetAllMocks();
  });

  describe('OtDevice Management Detail Component', () => {
    let otDeviceServiceStub: any;
    let mountOptions: MountingOptions<OtDeviceDetailsComponentType>['global'];

    beforeEach(() => {
      route = {};
      otDeviceServiceStub = {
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
          otDeviceService: () => otDeviceServiceStub,
        },
      };
    });

    describe('Navigate to details', () => {
      it('Should call load all on init', async () => {
        // GIVEN
        otDeviceServiceStub.find.mockResolvedValue(otDeviceSample);
        route = {
          params: {
            otDeviceId: `${123}`,
          },
        };
        const wrapper = shallowMount(OtDeviceDetails, { global: mountOptions });
        const comp = wrapper.vm;
        // WHEN
        await comp.$nextTick();

        // THEN
        expect(comp.otDevice).toMatchObject(otDeviceSample);
      });
    });

    describe('Previous state', () => {
      it('Should go previous state', async () => {
        otDeviceServiceStub.find.mockResolvedValue(otDeviceSample);
        const wrapper = shallowMount(OtDeviceDetails, { global: mountOptions });
        const comp = wrapper.vm;
        await comp.$nextTick();

        comp.previousState();
        await comp.$nextTick();

        expect(routerGoMock).toHaveBeenCalledWith(-1);
      });
    });
  });
});
