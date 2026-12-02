import { afterEach, beforeEach, describe, expect, it, vi } from 'vitest';
import { type RouteLocation } from 'vue-router';

import { type MountingOptions, shallowMount } from '@vue/test-utils';

import AlertService from '@/shared/alert/alert.service';

import DoorAccessEventDetails from './door-access-event-details.vue';

type DoorAccessEventDetailsComponentType = InstanceType<typeof DoorAccessEventDetails>;

let route: Partial<RouteLocation>;
const routerGoMock = vi.fn();

vi.mock('vue-router', () => ({
  useRoute: () => route,
  useRouter: () => ({ go: routerGoMock }),
}));

const doorAccessEventSample = { id: 123 };

describe('Component Tests', () => {
  let alertService: AlertService;

  afterEach(() => {
    vi.resetAllMocks();
  });

  describe('DoorAccessEvent Management Detail Component', () => {
    let doorAccessEventServiceStub: any;
    let mountOptions: MountingOptions<DoorAccessEventDetailsComponentType>['global'];

    beforeEach(() => {
      route = {};
      doorAccessEventServiceStub = {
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
          doorAccessEventService: () => doorAccessEventServiceStub,
        },
      };
    });

    describe('Navigate to details', () => {
      it('Should call load all on init', async () => {
        // GIVEN
        doorAccessEventServiceStub.find.mockResolvedValue(doorAccessEventSample);
        route = {
          params: {
            doorAccessEventId: `${123}`,
          },
        };
        const wrapper = shallowMount(DoorAccessEventDetails, { global: mountOptions });
        const comp = wrapper.vm;
        // WHEN
        await comp.$nextTick();

        // THEN
        expect(comp.doorAccessEvent).toMatchObject(doorAccessEventSample);
      });
    });

    describe('Previous state', () => {
      it('Should go previous state', async () => {
        doorAccessEventServiceStub.find.mockResolvedValue(doorAccessEventSample);
        const wrapper = shallowMount(DoorAccessEventDetails, { global: mountOptions });
        const comp = wrapper.vm;
        await comp.$nextTick();

        comp.previousState();
        await comp.$nextTick();

        expect(routerGoMock).toHaveBeenCalledWith(-1);
      });
    });
  });
});
