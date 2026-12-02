import { afterEach, beforeEach, describe, expect, it, vi } from 'vitest';
import { type RouteLocation } from 'vue-router';

import { type MountingOptions, shallowMount } from '@vue/test-utils';

import AlertService from '@/shared/alert/alert.service';

import DashboardChartTypeUpdate from './dashboard-chart-type-update.vue';

type DashboardChartTypeUpdateComponentType = InstanceType<typeof DashboardChartTypeUpdate>;

let route: Partial<RouteLocation>;
const routerGoMock = vi.fn();

vi.mock('vue-router', () => ({
  useRoute: () => route,
  useRouter: () => ({ go: routerGoMock }),
}));

const dashboardChartTypeSample = { id: 123 };

describe('Component Tests', () => {
  let mountOptions: MountingOptions<DashboardChartTypeUpdateComponentType>['global'];
  let alertService: AlertService;

  describe('DashboardChartType Management Update Component', () => {
    let comp: DashboardChartTypeUpdateComponentType;
    let dashboardChartTypeServiceStub: any;

    beforeEach(() => {
      route = {};
      dashboardChartTypeServiceStub = {
        retrieve: vi.fn(),
        find: vi.fn(),
        update: vi.fn(),
        create: vi.fn(),
      };
      dashboardChartTypeServiceStub.retrieve.mockResolvedValueOnce([]);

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
          dashboardChartTypeService: () => dashboardChartTypeServiceStub,
        },
      };
    });

    afterEach(() => {
      vi.resetAllMocks();
    });

    describe('save', () => {
      it('Should call update service on save for existing entity', async () => {
        // GIVEN
        const wrapper = shallowMount(DashboardChartTypeUpdate, { global: mountOptions });
        comp = wrapper.vm;
        comp.dashboardChartType = dashboardChartTypeSample;
        dashboardChartTypeServiceStub.update.mockResolvedValue(dashboardChartTypeSample);

        // WHEN
        comp.save();
        await comp.$nextTick();

        // THEN
        expect(dashboardChartTypeServiceStub.update).toHaveBeenCalledWith(dashboardChartTypeSample);
        expect(comp.isSaving).toEqual(false);
      });

      it('Should call create service on save for new entity', async () => {
        // GIVEN
        const entity = {};
        dashboardChartTypeServiceStub.create.mockResolvedValue(entity);
        const wrapper = shallowMount(DashboardChartTypeUpdate, { global: mountOptions });
        comp = wrapper.vm;
        comp.dashboardChartType = entity;

        // WHEN
        comp.save();
        await comp.$nextTick();

        // THEN
        expect(dashboardChartTypeServiceStub.create).toHaveBeenCalledWith(entity);
        expect(comp.isSaving).toEqual(false);
      });
    });

    describe('Before route enter', () => {
      it('Should retrieve data', async () => {
        // GIVEN
        dashboardChartTypeServiceStub.find.mockResolvedValue(dashboardChartTypeSample);
        dashboardChartTypeServiceStub.retrieve.mockResolvedValue([dashboardChartTypeSample]);

        // WHEN
        route = {
          params: {
            dashboardChartTypeId: `${dashboardChartTypeSample.id}`,
          },
        };
        const wrapper = shallowMount(DashboardChartTypeUpdate, { global: mountOptions });
        comp = wrapper.vm;
        await comp.$nextTick();

        // THEN
        expect(comp.dashboardChartType).toMatchObject(dashboardChartTypeSample);
      });
    });

    describe('Previous state', () => {
      it('Should go previous state', async () => {
        dashboardChartTypeServiceStub.find.mockResolvedValue(dashboardChartTypeSample);
        const wrapper = shallowMount(DashboardChartTypeUpdate, { global: mountOptions });
        comp = wrapper.vm;
        await comp.$nextTick();

        comp.previousState();
        await comp.$nextTick();

        expect(routerGoMock).toHaveBeenCalledWith(-1);
      });
    });
  });
});
