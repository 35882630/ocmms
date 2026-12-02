import { afterEach, beforeEach, describe, expect, it, vi } from 'vitest';
import { type RouteLocation } from 'vue-router';

import { type MountingOptions, shallowMount } from '@vue/test-utils';

import AlertService from '@/shared/alert/alert.service';

import RfidTagDetails from './rfid-tag-details.vue';

type RfidTagDetailsComponentType = InstanceType<typeof RfidTagDetails>;

let route: Partial<RouteLocation>;
const routerGoMock = vi.fn();

vi.mock('vue-router', () => ({
  useRoute: () => route,
  useRouter: () => ({ go: routerGoMock }),
}));

const rfidTagSample = { id: 123 };

describe('Component Tests', () => {
  let alertService: AlertService;

  afterEach(() => {
    vi.resetAllMocks();
  });

  describe('RfidTag Management Detail Component', () => {
    let rfidTagServiceStub: any;
    let mountOptions: MountingOptions<RfidTagDetailsComponentType>['global'];

    beforeEach(() => {
      route = {};
      rfidTagServiceStub = {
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
          rfidTagService: () => rfidTagServiceStub,
        },
      };
    });

    describe('Navigate to details', () => {
      it('Should call load all on init', async () => {
        // GIVEN
        rfidTagServiceStub.find.mockResolvedValue(rfidTagSample);
        route = {
          params: {
            rfidTagId: `${123}`,
          },
        };
        const wrapper = shallowMount(RfidTagDetails, { global: mountOptions });
        const comp = wrapper.vm;
        // WHEN
        await comp.$nextTick();

        // THEN
        expect(comp.rfidTag).toMatchObject(rfidTagSample);
      });
    });

    describe('Previous state', () => {
      it('Should go previous state', async () => {
        rfidTagServiceStub.find.mockResolvedValue(rfidTagSample);
        const wrapper = shallowMount(RfidTagDetails, { global: mountOptions });
        const comp = wrapper.vm;
        await comp.$nextTick();

        comp.previousState();
        await comp.$nextTick();

        expect(routerGoMock).toHaveBeenCalledWith(-1);
      });
    });
  });
});
