import { afterEach, beforeEach, describe, expect, it, vi } from 'vitest';
import { type RouteLocation } from 'vue-router';

import { type MountingOptions, shallowMount } from '@vue/test-utils';

import AlertService from '@/shared/alert/alert.service';

import RfidReadRecordDetails from './rfid-read-record-details.vue';

type RfidReadRecordDetailsComponentType = InstanceType<typeof RfidReadRecordDetails>;

let route: Partial<RouteLocation>;
const routerGoMock = vi.fn();

vi.mock('vue-router', () => ({
  useRoute: () => route,
  useRouter: () => ({ go: routerGoMock }),
}));

const rfidReadRecordSample = { id: 123 };

describe('Component Tests', () => {
  let alertService: AlertService;

  afterEach(() => {
    vi.resetAllMocks();
  });

  describe('RfidReadRecord Management Detail Component', () => {
    let rfidReadRecordServiceStub: any;
    let mountOptions: MountingOptions<RfidReadRecordDetailsComponentType>['global'];

    beforeEach(() => {
      route = {};
      rfidReadRecordServiceStub = {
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
          rfidReadRecordService: () => rfidReadRecordServiceStub,
        },
      };
    });

    describe('Navigate to details', () => {
      it('Should call load all on init', async () => {
        // GIVEN
        rfidReadRecordServiceStub.find.mockResolvedValue(rfidReadRecordSample);
        route = {
          params: {
            rfidReadRecordId: `${123}`,
          },
        };
        const wrapper = shallowMount(RfidReadRecordDetails, { global: mountOptions });
        const comp = wrapper.vm;
        // WHEN
        await comp.$nextTick();

        // THEN
        expect(comp.rfidReadRecord).toMatchObject(rfidReadRecordSample);
      });
    });

    describe('Previous state', () => {
      it('Should go previous state', async () => {
        rfidReadRecordServiceStub.find.mockResolvedValue(rfidReadRecordSample);
        const wrapper = shallowMount(RfidReadRecordDetails, { global: mountOptions });
        const comp = wrapper.vm;
        await comp.$nextTick();

        comp.previousState();
        await comp.$nextTick();

        expect(routerGoMock).toHaveBeenCalledWith(-1);
      });
    });
  });
});
