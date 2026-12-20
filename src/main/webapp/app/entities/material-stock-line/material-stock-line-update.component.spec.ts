import { afterEach, beforeEach, describe, expect, it, vi } from 'vitest';
import { type RouteLocation } from 'vue-router';

import { type MountingOptions, shallowMount } from '@vue/test-utils';
import dayjs from 'dayjs';

import AlertService from '@/shared/alert/alert.service';
import { DATE_TIME_LONG_FORMAT } from '@/shared/composables/date-format';

import MaterialStockLineUpdate from './material-stock-line-update.vue';

type MaterialStockLineUpdateComponentType = InstanceType<typeof MaterialStockLineUpdate>;

let route: Partial<RouteLocation>;
const routerGoMock = vi.fn();

vi.mock('vue-router', () => ({
  useRoute: () => route,
  useRouter: () => ({ go: routerGoMock }),
}));

const materialStockLineSample = { id: 123 };

describe('Component Tests', () => {
  let mountOptions: MountingOptions<MaterialStockLineUpdateComponentType>['global'];
  let alertService: AlertService;

  describe('MaterialStockLine Management Update Component', () => {
    let comp: MaterialStockLineUpdateComponentType;
    let materialStockLineServiceStub: any;

    beforeEach(() => {
      route = {};
      materialStockLineServiceStub = {
        retrieve: vi.fn(),
        find: vi.fn(),
        update: vi.fn(),
        create: vi.fn(),
      };
      materialStockLineServiceStub.retrieve.mockResolvedValueOnce([]);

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
          materialStockLineService: () => materialStockLineServiceStub,
          materialStockDocumentService: () => ({
            retrieve: vi.fn().mockResolvedValue({}),
          }),
          materialInventoryService: () => ({
            retrieve: vi.fn().mockResolvedValue({}),
          }),
          stockLocationService: () => ({
            retrieve: vi.fn().mockResolvedValue({}),
          }),
          procurementInformationService: () => ({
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
        const wrapper = shallowMount(MaterialStockLineUpdate, { global: mountOptions });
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
        const wrapper = shallowMount(MaterialStockLineUpdate, { global: mountOptions });
        comp = wrapper.vm;
        comp.materialStockLine = materialStockLineSample;
        materialStockLineServiceStub.update.mockResolvedValue(materialStockLineSample);

        // WHEN
        comp.save();
        await comp.$nextTick();

        // THEN
        expect(materialStockLineServiceStub.update).toHaveBeenCalledWith(materialStockLineSample);
        expect(comp.isSaving).toEqual(false);
      });

      it('Should call create service on save for new entity', async () => {
        // GIVEN
        const entity = {};
        materialStockLineServiceStub.create.mockResolvedValue(entity);
        const wrapper = shallowMount(MaterialStockLineUpdate, { global: mountOptions });
        comp = wrapper.vm;
        comp.materialStockLine = entity;

        // WHEN
        comp.save();
        await comp.$nextTick();

        // THEN
        expect(materialStockLineServiceStub.create).toHaveBeenCalledWith(entity);
        expect(comp.isSaving).toEqual(false);
      });
    });

    describe('Before route enter', () => {
      it('Should retrieve data', async () => {
        // GIVEN
        materialStockLineServiceStub.find.mockResolvedValue(materialStockLineSample);
        materialStockLineServiceStub.retrieve.mockResolvedValue([materialStockLineSample]);

        // WHEN
        route = {
          params: {
            materialStockLineId: `${materialStockLineSample.id}`,
          },
        };
        const wrapper = shallowMount(MaterialStockLineUpdate, { global: mountOptions });
        comp = wrapper.vm;
        await comp.$nextTick();

        // THEN
        expect(comp.materialStockLine).toMatchObject(materialStockLineSample);
      });
    });

    describe('Previous state', () => {
      it('Should go previous state', async () => {
        materialStockLineServiceStub.find.mockResolvedValue(materialStockLineSample);
        const wrapper = shallowMount(MaterialStockLineUpdate, { global: mountOptions });
        comp = wrapper.vm;
        await comp.$nextTick();

        comp.previousState();
        await comp.$nextTick();

        expect(routerGoMock).toHaveBeenCalledWith(-1);
      });
    });
  });
});
