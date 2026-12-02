import { afterEach, beforeEach, describe, expect, it, vi } from 'vitest';
import { type RouteLocation } from 'vue-router';

import { type MountingOptions, shallowMount } from '@vue/test-utils';

import AlertService from '@/shared/alert/alert.service';

import ProcessAlarmDefinitionDetails from './process-alarm-definition-details.vue';

type ProcessAlarmDefinitionDetailsComponentType = InstanceType<typeof ProcessAlarmDefinitionDetails>;

let route: Partial<RouteLocation>;
const routerGoMock = vi.fn();

vi.mock('vue-router', () => ({
  useRoute: () => route,
  useRouter: () => ({ go: routerGoMock }),
}));

const processAlarmDefinitionSample = { id: 123 };

describe('Component Tests', () => {
  let alertService: AlertService;

  afterEach(() => {
    vi.resetAllMocks();
  });

  describe('ProcessAlarmDefinition Management Detail Component', () => {
    let processAlarmDefinitionServiceStub: any;
    let mountOptions: MountingOptions<ProcessAlarmDefinitionDetailsComponentType>['global'];

    beforeEach(() => {
      route = {};
      processAlarmDefinitionServiceStub = {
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
          processAlarmDefinitionService: () => processAlarmDefinitionServiceStub,
        },
      };
    });

    describe('Navigate to details', () => {
      it('Should call load all on init', async () => {
        // GIVEN
        processAlarmDefinitionServiceStub.find.mockResolvedValue(processAlarmDefinitionSample);
        route = {
          params: {
            processAlarmDefinitionId: `${123}`,
          },
        };
        const wrapper = shallowMount(ProcessAlarmDefinitionDetails, { global: mountOptions });
        const comp = wrapper.vm;
        // WHEN
        await comp.$nextTick();

        // THEN
        expect(comp.processAlarmDefinition).toMatchObject(processAlarmDefinitionSample);
      });
    });

    describe('Previous state', () => {
      it('Should go previous state', async () => {
        processAlarmDefinitionServiceStub.find.mockResolvedValue(processAlarmDefinitionSample);
        const wrapper = shallowMount(ProcessAlarmDefinitionDetails, { global: mountOptions });
        const comp = wrapper.vm;
        await comp.$nextTick();

        comp.previousState();
        await comp.$nextTick();

        expect(routerGoMock).toHaveBeenCalledWith(-1);
      });
    });
  });
});
