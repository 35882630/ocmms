import { beforeEach, describe, expect, it, vi } from 'vitest';

import { type MountingOptions, shallowMount } from '@vue/test-utils';

import AlertService from '@/shared/alert/alert.service';

import MaintenanceConditionRule from './maintenance-condition-rule.vue';

type MaintenanceConditionRuleComponentType = InstanceType<typeof MaintenanceConditionRule>;

const bModalStub = {
  render: () => {},
  methods: {
    hide: () => {},
    show: () => {},
  },
};

describe('Component Tests', () => {
  let alertService: AlertService;

  describe('MaintenanceConditionRule Management Component', () => {
    let maintenanceConditionRuleServiceStub: any;
    let mountOptions: MountingOptions<MaintenanceConditionRuleComponentType>['global'];

    beforeEach(() => {
      maintenanceConditionRuleServiceStub = {
        retrieve: vi.fn(),
        delete: vi.fn(),
      };
      maintenanceConditionRuleServiceStub.retrieve.mockResolvedValue({ headers: {} });

      alertService = new AlertService({
        i18n: { t: vi.fn() } as any,
        toast: {
          create: vi.fn(),
        } as any,
      });

      mountOptions = {
        stubs: {
          bModal: bModalStub as any,
          'font-awesome-icon': true,
          'b-badge': true,
          'b-button': true,
          'router-link': true,
        },
        directives: {
          'b-modal': {},
        },
        provide: {
          alertService,
          maintenanceConditionRuleService: () => maintenanceConditionRuleServiceStub,
        },
      };
    });

    describe('Mount', () => {
      it('Should call load all on init', async () => {
        // GIVEN
        maintenanceConditionRuleServiceStub.retrieve.mockResolvedValue({ headers: {}, data: [{ id: 123 }] });

        // WHEN
        const wrapper = shallowMount(MaintenanceConditionRule, { global: mountOptions });
        const comp = wrapper.vm;
        await comp.$nextTick();

        // THEN
        expect(maintenanceConditionRuleServiceStub.retrieve).toHaveBeenCalledOnce();
        expect(comp.maintenanceConditionRules[0]).toEqual(expect.objectContaining({ id: 123 }));
      });
    });
    describe('Handles', () => {
      let comp: MaintenanceConditionRuleComponentType;

      beforeEach(async () => {
        const wrapper = shallowMount(MaintenanceConditionRule, { global: mountOptions });
        comp = wrapper.vm;
        await comp.$nextTick();
        maintenanceConditionRuleServiceStub.retrieve.mockReset();
        maintenanceConditionRuleServiceStub.retrieve.mockResolvedValue({ headers: {}, data: [] });
      });

      it('Should call delete service on confirmDelete', async () => {
        // GIVEN
        maintenanceConditionRuleServiceStub.delete.mockResolvedValue({});

        // WHEN
        comp.prepareRemove({ id: 123 });

        comp.removeMaintenanceConditionRule();
        await comp.$nextTick(); // clear components

        // THEN
        expect(maintenanceConditionRuleServiceStub.delete).toHaveBeenCalled();

        // THEN
        await comp.$nextTick(); // handle component clear watch
        expect(maintenanceConditionRuleServiceStub.retrieve).toHaveBeenCalledTimes(1);
      });
    });
  });
});
