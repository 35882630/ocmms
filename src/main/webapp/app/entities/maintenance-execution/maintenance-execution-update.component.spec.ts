import { afterEach, beforeEach, describe, expect, it, vi } from 'vitest';
import { type RouteLocation } from 'vue-router';

import { type MountingOptions, shallowMount } from '@vue/test-utils';
import dayjs from 'dayjs';

import AlertService from '@/shared/alert/alert.service';
import { DATE_TIME_LONG_FORMAT } from '@/shared/composables/date-format';

import MaintenanceExecutionUpdate from './maintenance-execution-update.vue';

type MaintenanceExecutionUpdateComponentType = InstanceType<typeof MaintenanceExecutionUpdate>;

let route: Partial<RouteLocation>;
const routerGoMock = vi.fn();

vi.mock('vue-router', () => ({
  useRoute: () => route,
  useRouter: () => ({ go: routerGoMock }),
}));

const maintenanceExecutionSample = { id: 123 };

describe('Component Tests', () => {
  let mountOptions: MountingOptions<MaintenanceExecutionUpdateComponentType>['global'];
  let alertService: AlertService;

  describe('MaintenanceExecution Management Update Component', () => {
    let comp: MaintenanceExecutionUpdateComponentType;
    let maintenanceExecutionServiceStub: any;

    beforeEach(() => {
      route = {};
      maintenanceExecutionServiceStub = {
        retrieve: vi.fn(),
        find: vi.fn(),
        update: vi.fn(),
        create: vi.fn(),
      };
      maintenanceExecutionServiceStub.retrieve.mockResolvedValueOnce([]);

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
          maintenanceExecutionService: () => maintenanceExecutionServiceStub,
          equipmentMaintenancePlanService: () => ({
            retrieve: vi.fn().mockResolvedValue({}),
          }),
          organizationMemberService: () => ({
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
        const wrapper = shallowMount(MaintenanceExecutionUpdate, { global: mountOptions });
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
        const wrapper = shallowMount(MaintenanceExecutionUpdate, { global: mountOptions });
        comp = wrapper.vm;
        comp.maintenanceExecution = maintenanceExecutionSample;
        maintenanceExecutionServiceStub.update.mockResolvedValue(maintenanceExecutionSample);

        // WHEN
        comp.save();
        await comp.$nextTick();

        // THEN
        expect(maintenanceExecutionServiceStub.update).toHaveBeenCalledWith(maintenanceExecutionSample);
        expect(comp.isSaving).toEqual(false);
      });

      it('Should call create service on save for new entity', async () => {
        // GIVEN
        const entity = {};
        maintenanceExecutionServiceStub.create.mockResolvedValue(entity);
        const wrapper = shallowMount(MaintenanceExecutionUpdate, { global: mountOptions });
        comp = wrapper.vm;
        comp.maintenanceExecution = entity;

        // WHEN
        comp.save();
        await comp.$nextTick();

        // THEN
        expect(maintenanceExecutionServiceStub.create).toHaveBeenCalledWith(entity);
        expect(comp.isSaving).toEqual(false);
      });
    });

    describe('Before route enter', () => {
      it('Should retrieve data', async () => {
        // GIVEN
        maintenanceExecutionServiceStub.find.mockResolvedValue(maintenanceExecutionSample);
        maintenanceExecutionServiceStub.retrieve.mockResolvedValue([maintenanceExecutionSample]);

        // WHEN
        route = {
          params: {
            maintenanceExecutionId: `${maintenanceExecutionSample.id}`,
          },
        };
        const wrapper = shallowMount(MaintenanceExecutionUpdate, { global: mountOptions });
        comp = wrapper.vm;
        await comp.$nextTick();

        // THEN
        expect(comp.maintenanceExecution).toMatchObject(maintenanceExecutionSample);
      });
    });

    describe('Previous state', () => {
      it('Should go previous state', async () => {
        maintenanceExecutionServiceStub.find.mockResolvedValue(maintenanceExecutionSample);
        const wrapper = shallowMount(MaintenanceExecutionUpdate, { global: mountOptions });
        comp = wrapper.vm;
        await comp.$nextTick();

        comp.previousState();
        await comp.$nextTick();

        expect(routerGoMock).toHaveBeenCalledWith(-1);
      });
    });
  });
});
