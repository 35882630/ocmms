import { afterEach, beforeEach, describe, expect, it, vi } from 'vitest';
import { type RouteLocation } from 'vue-router';

import { type MountingOptions, shallowMount } from '@vue/test-utils';

import AlertService from '@/shared/alert/alert.service';

import AccessControlDoorDetails from './access-control-door-details.vue';

type AccessControlDoorDetailsComponentType = InstanceType<typeof AccessControlDoorDetails>;

let route: Partial<RouteLocation>;
const routerGoMock = vi.fn();

vi.mock('vue-router', () => ({
  useRoute: () => route,
  useRouter: () => ({ go: routerGoMock }),
}));

const accessControlDoorSample = { id: 123 };

describe('Component Tests', () => {
  let alertService: AlertService;

  afterEach(() => {
    vi.resetAllMocks();
  });

  describe('AccessControlDoor Management Detail Component', () => {
    let accessControlDoorServiceStub: any;
    let mountOptions: MountingOptions<AccessControlDoorDetailsComponentType>['global'];

    beforeEach(() => {
      route = {};
      accessControlDoorServiceStub = {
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
          accessControlDoorService: () => accessControlDoorServiceStub,
        },
      };
    });

    describe('Navigate to details', () => {
      it('Should call load all on init', async () => {
        // GIVEN
        accessControlDoorServiceStub.find.mockResolvedValue(accessControlDoorSample);
        route = {
          params: {
            accessControlDoorId: `${123}`,
          },
        };
        const wrapper = shallowMount(AccessControlDoorDetails, { global: mountOptions });
        const comp = wrapper.vm;
        // WHEN
        await comp.$nextTick();

        // THEN
        expect(comp.accessControlDoor).toMatchObject(accessControlDoorSample);
      });
    });

    describe('Previous state', () => {
      it('Should go previous state', async () => {
        accessControlDoorServiceStub.find.mockResolvedValue(accessControlDoorSample);
        const wrapper = shallowMount(AccessControlDoorDetails, { global: mountOptions });
        const comp = wrapper.vm;
        await comp.$nextTick();

        comp.previousState();
        await comp.$nextTick();

        expect(routerGoMock).toHaveBeenCalledWith(-1);
      });
    });
  });
});
