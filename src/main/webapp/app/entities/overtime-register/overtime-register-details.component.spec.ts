import { afterEach, beforeEach, describe, expect, it, vi } from 'vitest';
import { type RouteLocation } from 'vue-router';

import { type MountingOptions, shallowMount } from '@vue/test-utils';

import AlertService from '@/shared/alert/alert.service';

import OvertimeRegisterDetails from './overtime-register-details.vue';

type OvertimeRegisterDetailsComponentType = InstanceType<typeof OvertimeRegisterDetails>;

let route: Partial<RouteLocation>;
const routerGoMock = vi.fn();

vi.mock('vue-router', () => ({
  useRoute: () => route,
  useRouter: () => ({ go: routerGoMock }),
}));

const overtimeRegisterSample = { id: 123 };

describe('Component Tests', () => {
  let alertService: AlertService;

  afterEach(() => {
    vi.resetAllMocks();
  });

  describe('OvertimeRegister Management Detail Component', () => {
    let overtimeRegisterServiceStub: any;
    let mountOptions: MountingOptions<OvertimeRegisterDetailsComponentType>['global'];

    beforeEach(() => {
      route = {};
      overtimeRegisterServiceStub = {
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
          overtimeRegisterService: () => overtimeRegisterServiceStub,
        },
      };
    });

    describe('Navigate to details', () => {
      it('Should call load all on init', async () => {
        // GIVEN
        overtimeRegisterServiceStub.find.mockResolvedValue(overtimeRegisterSample);
        route = {
          params: {
            overtimeRegisterId: `${123}`,
          },
        };
        const wrapper = shallowMount(OvertimeRegisterDetails, { global: mountOptions });
        const comp = wrapper.vm;
        // WHEN
        await comp.$nextTick();

        // THEN
        expect(comp.overtimeRegister).toMatchObject(overtimeRegisterSample);
      });
    });

    describe('Previous state', () => {
      it('Should go previous state', async () => {
        overtimeRegisterServiceStub.find.mockResolvedValue(overtimeRegisterSample);
        const wrapper = shallowMount(OvertimeRegisterDetails, { global: mountOptions });
        const comp = wrapper.vm;
        await comp.$nextTick();

        comp.previousState();
        await comp.$nextTick();

        expect(routerGoMock).toHaveBeenCalledWith(-1);
      });
    });
  });
});
