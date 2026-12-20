import { afterEach, beforeEach, describe, expect, it, vi } from 'vitest';
import { type RouteLocation } from 'vue-router';

import { type MountingOptions, shallowMount } from '@vue/test-utils';
import dayjs from 'dayjs';

import AlertService from '@/shared/alert/alert.service';
import { DATE_TIME_LONG_FORMAT } from '@/shared/composables/date-format';

import MaterialStockBalanceUpdate from './material-stock-balance-update.vue';

type MaterialStockBalanceUpdateComponentType = InstanceType<typeof MaterialStockBalanceUpdate>;

let route: Partial<RouteLocation>;
const routerGoMock = vi.fn();

vi.mock('vue-router', () => ({
  useRoute: () => route,
  useRouter: () => ({ go: routerGoMock }),
}));

const materialStockBalanceSample = { id: 123 };

describe('Component Tests', () => {
  let mountOptions: MountingOptions<MaterialStockBalanceUpdateComponentType>['global'];
  let alertService: AlertService;

  describe('MaterialStockBalance Management Update Component', () => {
    let comp: MaterialStockBalanceUpdateComponentType;
    let materialStockBalanceServiceStub: any;

    beforeEach(() => {
      route = {};
      materialStockBalanceServiceStub = {
        retrieve: vi.fn(),
        find: vi.fn(),
        update: vi.fn(),
        create: vi.fn(),
      };
      materialStockBalanceServiceStub.retrieve.mockResolvedValueOnce([]);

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
          materialStockBalanceService: () => materialStockBalanceServiceStub,
          materialInventoryService: () => ({
            retrieve: vi.fn().mockResolvedValue({}),
          }),
          stockLocationService: () => ({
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
        const wrapper = shallowMount(MaterialStockBalanceUpdate, { global: mountOptions });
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
        const wrapper = shallowMount(MaterialStockBalanceUpdate, { global: mountOptions });
        comp = wrapper.vm;
        comp.materialStockBalance = materialStockBalanceSample;
        materialStockBalanceServiceStub.update.mockResolvedValue(materialStockBalanceSample);

        // WHEN
        comp.save();
        await comp.$nextTick();

        // THEN
        expect(materialStockBalanceServiceStub.update).toHaveBeenCalledWith(materialStockBalanceSample);
        expect(comp.isSaving).toEqual(false);
      });

      it('Should call create service on save for new entity', async () => {
        // GIVEN
        const entity = {};
        materialStockBalanceServiceStub.create.mockResolvedValue(entity);
        const wrapper = shallowMount(MaterialStockBalanceUpdate, { global: mountOptions });
        comp = wrapper.vm;
        comp.materialStockBalance = entity;

        // WHEN
        comp.save();
        await comp.$nextTick();

        // THEN
        expect(materialStockBalanceServiceStub.create).toHaveBeenCalledWith(entity);
        expect(comp.isSaving).toEqual(false);
      });
    });

    describe('Before route enter', () => {
      it('Should retrieve data', async () => {
        // GIVEN
        materialStockBalanceServiceStub.find.mockResolvedValue(materialStockBalanceSample);
        materialStockBalanceServiceStub.retrieve.mockResolvedValue([materialStockBalanceSample]);

        // WHEN
        route = {
          params: {
            materialStockBalanceId: `${materialStockBalanceSample.id}`,
          },
        };
        const wrapper = shallowMount(MaterialStockBalanceUpdate, { global: mountOptions });
        comp = wrapper.vm;
        await comp.$nextTick();

        // THEN
        expect(comp.materialStockBalance).toMatchObject(materialStockBalanceSample);
      });
    });

    describe('Previous state', () => {
      it('Should go previous state', async () => {
        materialStockBalanceServiceStub.find.mockResolvedValue(materialStockBalanceSample);
        const wrapper = shallowMount(MaterialStockBalanceUpdate, { global: mountOptions });
        comp = wrapper.vm;
        await comp.$nextTick();

        comp.previousState();
        await comp.$nextTick();

        expect(routerGoMock).toHaveBeenCalledWith(-1);
      });
    });
  });
});
