import { afterEach, beforeEach, describe, expect, it, vi } from 'vitest';
import { type RouteLocation } from 'vue-router';

import { type MountingOptions, shallowMount } from '@vue/test-utils';
import dayjs from 'dayjs';

import AlertService from '@/shared/alert/alert.service';
import { DATE_TIME_LONG_FORMAT } from '@/shared/composables/date-format';

import ProductionRecordUpdate from './production-record-update.vue';

type ProductionRecordUpdateComponentType = InstanceType<typeof ProductionRecordUpdate>;

let route: Partial<RouteLocation>;
const routerGoMock = vi.fn();

vi.mock('vue-router', () => ({
  useRoute: () => route,
  useRouter: () => ({ go: routerGoMock }),
}));

const productionRecordSample = { id: 123 };

describe('Component Tests', () => {
  let mountOptions: MountingOptions<ProductionRecordUpdateComponentType>['global'];
  let alertService: AlertService;

  describe('ProductionRecord Management Update Component', () => {
    let comp: ProductionRecordUpdateComponentType;
    let productionRecordServiceStub: any;

    beforeEach(() => {
      route = {};
      productionRecordServiceStub = {
        retrieve: vi.fn(),
        find: vi.fn(),
        update: vi.fn(),
        create: vi.fn(),
      };
      productionRecordServiceStub.retrieve.mockResolvedValueOnce([]);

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
          productionRecordService: () => productionRecordServiceStub,
          productionShiftScheduleService: () => ({
            retrieve: vi.fn().mockResolvedValue({}),
          }),
          plantSectionService: () => ({
            retrieve: vi.fn().mockResolvedValue({}),
          }),
          unitOfMeasureService: () => ({
            retrieve: vi.fn().mockResolvedValue({}),
          }),
          processOrderService: () => ({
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
        const wrapper = shallowMount(ProductionRecordUpdate, { global: mountOptions });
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
        const wrapper = shallowMount(ProductionRecordUpdate, { global: mountOptions });
        comp = wrapper.vm;
        comp.productionRecord = productionRecordSample;
        productionRecordServiceStub.update.mockResolvedValue(productionRecordSample);

        // WHEN
        comp.save();
        await comp.$nextTick();

        // THEN
        expect(productionRecordServiceStub.update).toHaveBeenCalledWith(productionRecordSample);
        expect(comp.isSaving).toEqual(false);
      });

      it('Should call create service on save for new entity', async () => {
        // GIVEN
        const entity = {};
        productionRecordServiceStub.create.mockResolvedValue(entity);
        const wrapper = shallowMount(ProductionRecordUpdate, { global: mountOptions });
        comp = wrapper.vm;
        comp.productionRecord = entity;

        // WHEN
        comp.save();
        await comp.$nextTick();

        // THEN
        expect(productionRecordServiceStub.create).toHaveBeenCalledWith(entity);
        expect(comp.isSaving).toEqual(false);
      });
    });

    describe('Before route enter', () => {
      it('Should retrieve data', async () => {
        // GIVEN
        productionRecordServiceStub.find.mockResolvedValue(productionRecordSample);
        productionRecordServiceStub.retrieve.mockResolvedValue([productionRecordSample]);

        // WHEN
        route = {
          params: {
            productionRecordId: `${productionRecordSample.id}`,
          },
        };
        const wrapper = shallowMount(ProductionRecordUpdate, { global: mountOptions });
        comp = wrapper.vm;
        await comp.$nextTick();

        // THEN
        expect(comp.productionRecord).toMatchObject(productionRecordSample);
      });
    });

    describe('Previous state', () => {
      it('Should go previous state', async () => {
        productionRecordServiceStub.find.mockResolvedValue(productionRecordSample);
        const wrapper = shallowMount(ProductionRecordUpdate, { global: mountOptions });
        comp = wrapper.vm;
        await comp.$nextTick();

        comp.previousState();
        await comp.$nextTick();

        expect(routerGoMock).toHaveBeenCalledWith(-1);
      });
    });
  });
});
