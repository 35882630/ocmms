import { afterEach, beforeEach, describe, expect, it, vi } from 'vitest';
import { type RouteLocation } from 'vue-router';

import { type MountingOptions, shallowMount } from '@vue/test-utils';
import dayjs from 'dayjs';

import AlertService from '@/shared/alert/alert.service';
import { DATE_TIME_LONG_FORMAT } from '@/shared/composables/date-format';

import MaintenanceConditionRuleUpdate from './maintenance-condition-rule-update.vue';

type MaintenanceConditionRuleUpdateComponentType = InstanceType<typeof MaintenanceConditionRuleUpdate>;

let route: Partial<RouteLocation>;
const routerGoMock = vi.fn();

vi.mock('vue-router', () => ({
  useRoute: () => route,
  useRouter: () => ({ go: routerGoMock }),
}));

const maintenanceConditionRuleSample = { id: 123 };

describe('Component Tests', () => {
  let mountOptions: MountingOptions<MaintenanceConditionRuleUpdateComponentType>['global'];
  let alertService: AlertService;

  describe('MaintenanceConditionRule Management Update Component', () => {
    let comp: MaintenanceConditionRuleUpdateComponentType;
    let maintenanceConditionRuleServiceStub: any;

    beforeEach(() => {
      route = {};
      maintenanceConditionRuleServiceStub = {
        retrieve: vi.fn(),
        find: vi.fn(),
        update: vi.fn(),
        create: vi.fn(),
      };
      maintenanceConditionRuleServiceStub.retrieve.mockResolvedValueOnce([]);

      alertService = new AlertService({
        i18n: { t: vi.fn() } as any,
        toast: {
          create: vi.fn(),
        } as any,
      });

      mountOptions = {
        stubs: {
          'font-awesome-icon': true,
          'b-input-group': true,
          'b-input-group-prepend': true,
          'b-form-datepicker': true,
          'b-form-input': true,
        },
        provide: {
          alertService,
          maintenanceConditionRuleService: () => maintenanceConditionRuleServiceStub,
          maintenanceStandardService: () => ({
            retrieve: vi.fn().mockResolvedValue({}),
          }),
          otTagConfigurationService: () => ({
            retrieve: vi.fn().mockResolvedValue({}),
          }),
        },
      };
    });

    afterEach(() => {
      vi.resetAllMocks();
    });

    describe('load', () => {
      beforeEach(() => {
        const wrapper = shallowMount(MaintenanceConditionRuleUpdate, { global: mountOptions });
        comp = wrapper.vm;
      });
      it('Should convert date from string', () => {
        // GIVEN
        const date = new Date('2019-10-15T11:42:02Z');

        // WHEN
        const convertedDate = comp.convertDateTimeFromServer(date);

        // THEN
        expect(convertedDate).toEqual(dayjs(date).format(DATE_TIME_LONG_FORMAT));
      });

      it('Should not convert date if date is not present', () => {
        expect(comp.convertDateTimeFromServer(null)).toBeNull();
      });
    });

    describe('save', () => {
      it('Should call update service on save for existing entity', async () => {
        // GIVEN
        const wrapper = shallowMount(MaintenanceConditionRuleUpdate, { global: mountOptions });
        comp = wrapper.vm;
        comp.maintenanceConditionRule = maintenanceConditionRuleSample;
        maintenanceConditionRuleServiceStub.update.mockResolvedValue(maintenanceConditionRuleSample);

        // WHEN
        comp.save();
        await comp.$nextTick();

        // THEN
        expect(maintenanceConditionRuleServiceStub.update).toHaveBeenCalledWith(maintenanceConditionRuleSample);
        expect(comp.isSaving).toEqual(false);
      });

      it('Should call create service on save for new entity', async () => {
        // GIVEN
        const entity = {};
        maintenanceConditionRuleServiceStub.create.mockResolvedValue(entity);
        const wrapper = shallowMount(MaintenanceConditionRuleUpdate, { global: mountOptions });
        comp = wrapper.vm;
        comp.maintenanceConditionRule = entity;

        // WHEN
        comp.save();
        await comp.$nextTick();

        // THEN
        expect(maintenanceConditionRuleServiceStub.create).toHaveBeenCalledWith(entity);
        expect(comp.isSaving).toEqual(false);
      });
    });

    describe('Before route enter', () => {
      it('Should retrieve data', async () => {
        // GIVEN
        maintenanceConditionRuleServiceStub.find.mockResolvedValue(maintenanceConditionRuleSample);
        maintenanceConditionRuleServiceStub.retrieve.mockResolvedValue([maintenanceConditionRuleSample]);

        // WHEN
        route = {
          params: {
            maintenanceConditionRuleId: `${maintenanceConditionRuleSample.id}`,
          },
        };
        const wrapper = shallowMount(MaintenanceConditionRuleUpdate, { global: mountOptions });
        comp = wrapper.vm;
        await comp.$nextTick();

        // THEN
        expect(comp.maintenanceConditionRule).toMatchObject(maintenanceConditionRuleSample);
      });
    });

    describe('Previous state', () => {
      it('Should go previous state', async () => {
        maintenanceConditionRuleServiceStub.find.mockResolvedValue(maintenanceConditionRuleSample);
        const wrapper = shallowMount(MaintenanceConditionRuleUpdate, { global: mountOptions });
        comp = wrapper.vm;
        await comp.$nextTick();

        comp.previousState();
        await comp.$nextTick();

        expect(routerGoMock).toHaveBeenCalledWith(-1);
      });
    });
  });
});
