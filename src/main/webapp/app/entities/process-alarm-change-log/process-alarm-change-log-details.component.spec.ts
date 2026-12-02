import { afterEach, beforeEach, describe, expect, it, vi } from 'vitest';
import { type RouteLocation } from 'vue-router';

import { type MountingOptions, shallowMount } from '@vue/test-utils';

import AlertService from '@/shared/alert/alert.service';

import ProcessAlarmChangeLogDetails from './process-alarm-change-log-details.vue';

type ProcessAlarmChangeLogDetailsComponentType = InstanceType<typeof ProcessAlarmChangeLogDetails>;

let route: Partial<RouteLocation>;
const routerGoMock = vi.fn();

vi.mock('vue-router', () => ({
  useRoute: () => route,
  useRouter: () => ({ go: routerGoMock }),
}));

const processAlarmChangeLogSample = { id: 123 };

describe('Component Tests', () => {
  let alertService: AlertService;

  afterEach(() => {
    vi.resetAllMocks();
  });

  describe('ProcessAlarmChangeLog Management Detail Component', () => {
    let processAlarmChangeLogServiceStub: any;
    let mountOptions: MountingOptions<ProcessAlarmChangeLogDetailsComponentType>['global'];

    beforeEach(() => {
      route = {};
      processAlarmChangeLogServiceStub = {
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
          processAlarmChangeLogService: () => processAlarmChangeLogServiceStub,
        },
      };
    });

    describe('Navigate to details', () => {
      it('Should call load all on init', async () => {
        // GIVEN
        processAlarmChangeLogServiceStub.find.mockResolvedValue(processAlarmChangeLogSample);
        route = {
          params: {
            processAlarmChangeLogId: `${123}`,
          },
        };
        const wrapper = shallowMount(ProcessAlarmChangeLogDetails, { global: mountOptions });
        const comp = wrapper.vm;
        // WHEN
        await comp.$nextTick();

        // THEN
        expect(comp.processAlarmChangeLog).toMatchObject(processAlarmChangeLogSample);
      });
    });

    describe('Previous state', () => {
      it('Should go previous state', async () => {
        processAlarmChangeLogServiceStub.find.mockResolvedValue(processAlarmChangeLogSample);
        const wrapper = shallowMount(ProcessAlarmChangeLogDetails, { global: mountOptions });
        const comp = wrapper.vm;
        await comp.$nextTick();

        comp.previousState();
        await comp.$nextTick();

        expect(routerGoMock).toHaveBeenCalledWith(-1);
      });
    });
  });
});
