import { afterEach, beforeEach, describe, expect, it, vi } from 'vitest';
import { type RouteLocation } from 'vue-router';

import { type MountingOptions, shallowMount } from '@vue/test-utils';

import AlertService from '@/shared/alert/alert.service';

import AlarmPriorityDetails from './alarm-priority-details.vue';

type AlarmPriorityDetailsComponentType = InstanceType<typeof AlarmPriorityDetails>;

let route: Partial<RouteLocation>;
const routerGoMock = vi.fn();

vi.mock('vue-router', () => ({
  useRoute: () => route,
  useRouter: () => ({ go: routerGoMock }),
}));

const alarmPrioritySample = { id: 123 };

describe('Component Tests', () => {
  let alertService: AlertService;

  afterEach(() => {
    vi.resetAllMocks();
  });

  describe('AlarmPriority Management Detail Component', () => {
    let alarmPriorityServiceStub: any;
    let mountOptions: MountingOptions<AlarmPriorityDetailsComponentType>['global'];

    beforeEach(() => {
      route = {};
      alarmPriorityServiceStub = {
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
          alarmPriorityService: () => alarmPriorityServiceStub,
        },
      };
    });

    describe('Navigate to details', () => {
      it('Should call load all on init', async () => {
        // GIVEN
        alarmPriorityServiceStub.find.mockResolvedValue(alarmPrioritySample);
        route = {
          params: {
            alarmPriorityId: `${123}`,
          },
        };
        const wrapper = shallowMount(AlarmPriorityDetails, { global: mountOptions });
        const comp = wrapper.vm;
        // WHEN
        await comp.$nextTick();

        // THEN
        expect(comp.alarmPriority).toMatchObject(alarmPrioritySample);
      });
    });

    describe('Previous state', () => {
      it('Should go previous state', async () => {
        alarmPriorityServiceStub.find.mockResolvedValue(alarmPrioritySample);
        const wrapper = shallowMount(AlarmPriorityDetails, { global: mountOptions });
        const comp = wrapper.vm;
        await comp.$nextTick();

        comp.previousState();
        await comp.$nextTick();

        expect(routerGoMock).toHaveBeenCalledWith(-1);
      });
    });
  });
});
