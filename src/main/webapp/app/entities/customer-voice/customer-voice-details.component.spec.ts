import { afterEach, beforeEach, describe, expect, it, vi } from 'vitest';
import { type RouteLocation } from 'vue-router';

import { type MountingOptions, shallowMount } from '@vue/test-utils';

import AlertService from '@/shared/alert/alert.service';

import CustomerVoiceDetails from './customer-voice-details.vue';

type CustomerVoiceDetailsComponentType = InstanceType<typeof CustomerVoiceDetails>;

let route: Partial<RouteLocation>;
const routerGoMock = vi.fn();

vi.mock('vue-router', () => ({
  useRoute: () => route,
  useRouter: () => ({ go: routerGoMock }),
}));

const customerVoiceSample = { id: 123 };

describe('Component Tests', () => {
  let alertService: AlertService;

  afterEach(() => {
    vi.resetAllMocks();
  });

  describe('CustomerVoice Management Detail Component', () => {
    let customerVoiceServiceStub: any;
    let mountOptions: MountingOptions<CustomerVoiceDetailsComponentType>['global'];

    beforeEach(() => {
      route = {};
      customerVoiceServiceStub = {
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
          customerVoiceService: () => customerVoiceServiceStub,
        },
      };
    });

    describe('Navigate to details', () => {
      it('Should call load all on init', async () => {
        // GIVEN
        customerVoiceServiceStub.find.mockResolvedValue(customerVoiceSample);
        route = {
          params: {
            customerVoiceId: `${123}`,
          },
        };
        const wrapper = shallowMount(CustomerVoiceDetails, { global: mountOptions });
        const comp = wrapper.vm;
        // WHEN
        await comp.$nextTick();

        // THEN
        expect(comp.customerVoice).toMatchObject(customerVoiceSample);
      });
    });

    describe('Previous state', () => {
      it('Should go previous state', async () => {
        customerVoiceServiceStub.find.mockResolvedValue(customerVoiceSample);
        const wrapper = shallowMount(CustomerVoiceDetails, { global: mountOptions });
        const comp = wrapper.vm;
        await comp.$nextTick();

        comp.previousState();
        await comp.$nextTick();

        expect(routerGoMock).toHaveBeenCalledWith(-1);
      });
    });
  });
});
