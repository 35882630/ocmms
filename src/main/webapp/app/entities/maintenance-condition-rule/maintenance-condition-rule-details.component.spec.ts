import { afterEach, beforeEach, describe, expect, it, vi } from 'vitest';
import { type RouteLocation } from 'vue-router';

import { type MountingOptions, shallowMount } from '@vue/test-utils';

import AlertService from '@/shared/alert/alert.service';

import MaintenanceConditionRuleDetails from './maintenance-condition-rule-details.vue';

type MaintenanceConditionRuleDetailsComponentType = InstanceType<typeof MaintenanceConditionRuleDetails>;

let route: Partial<RouteLocation>;
const routerGoMock = vi.fn();

vi.mock('vue-router', () => ({
  useRoute: () => route,
  useRouter: () => ({ go: routerGoMock }),
}));

const maintenanceConditionRuleSample = { id: 123 };

describe('Component Tests', () => {
  let alertService: AlertService;

  afterEach(() => {
    vi.resetAllMocks();
  });

  describe('MaintenanceConditionRule Management Detail Component', () => {
    let maintenanceConditionRuleServiceStub: any;
    let mountOptions: MountingOptions<MaintenanceConditionRuleDetailsComponentType>['global'];

    beforeEach(() => {
      route = {};
      maintenanceConditionRuleServiceStub = {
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
          maintenanceConditionRuleService: () => maintenanceConditionRuleServiceStub,
        },
      };
    });

    describe('Navigate to details', () => {
      it('Should call load all on init', async () => {
        // GIVEN
        maintenanceConditionRuleServiceStub.find.mockResolvedValue(maintenanceConditionRuleSample);
        route = {
          params: {
            maintenanceConditionRuleId: `${123}`,
          },
        };
        const wrapper = shallowMount(MaintenanceConditionRuleDetails, { global: mountOptions });
        const comp = wrapper.vm;
        // WHEN
        await comp.$nextTick();

        // THEN
        expect(comp.maintenanceConditionRule).toMatchObject(maintenanceConditionRuleSample);
      });
    });

    describe('Previous state', () => {
      it('Should go previous state', async () => {
        maintenanceConditionRuleServiceStub.find.mockResolvedValue(maintenanceConditionRuleSample);
        const wrapper = shallowMount(MaintenanceConditionRuleDetails, { global: mountOptions });
        const comp = wrapper.vm;
        await comp.$nextTick();

        comp.previousState();
        await comp.$nextTick();

        expect(routerGoMock).toHaveBeenCalledWith(-1);
      });
    });
  });
});
