import { afterEach, beforeEach, describe, expect, it, vi } from 'vitest';
import { type RouteLocation } from 'vue-router';

import { type MountingOptions, shallowMount } from '@vue/test-utils';

import AlertService from '@/shared/alert/alert.service';

import RfidReaderTerminalDetails from './rfid-reader-terminal-details.vue';

type RfidReaderTerminalDetailsComponentType = InstanceType<typeof RfidReaderTerminalDetails>;

let route: Partial<RouteLocation>;
const routerGoMock = vi.fn();

vi.mock('vue-router', () => ({
  useRoute: () => route,
  useRouter: () => ({ go: routerGoMock }),
}));

const rfidReaderTerminalSample = { id: 123 };

describe('Component Tests', () => {
  let alertService: AlertService;

  afterEach(() => {
    vi.resetAllMocks();
  });

  describe('RfidReaderTerminal Management Detail Component', () => {
    let rfidReaderTerminalServiceStub: any;
    let mountOptions: MountingOptions<RfidReaderTerminalDetailsComponentType>['global'];

    beforeEach(() => {
      route = {};
      rfidReaderTerminalServiceStub = {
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
          rfidReaderTerminalService: () => rfidReaderTerminalServiceStub,
        },
      };
    });

    describe('Navigate to details', () => {
      it('Should call load all on init', async () => {
        // GIVEN
        rfidReaderTerminalServiceStub.find.mockResolvedValue(rfidReaderTerminalSample);
        route = {
          params: {
            rfidReaderTerminalId: `${123}`,
          },
        };
        const wrapper = shallowMount(RfidReaderTerminalDetails, { global: mountOptions });
        const comp = wrapper.vm;
        // WHEN
        await comp.$nextTick();

        // THEN
        expect(comp.rfidReaderTerminal).toMatchObject(rfidReaderTerminalSample);
      });
    });

    describe('Previous state', () => {
      it('Should go previous state', async () => {
        rfidReaderTerminalServiceStub.find.mockResolvedValue(rfidReaderTerminalSample);
        const wrapper = shallowMount(RfidReaderTerminalDetails, { global: mountOptions });
        const comp = wrapper.vm;
        await comp.$nextTick();

        comp.previousState();
        await comp.$nextTick();

        expect(routerGoMock).toHaveBeenCalledWith(-1);
      });
    });
  });
});
