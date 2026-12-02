import { afterEach, beforeEach, describe, expect, it, vi } from 'vitest';
import { type RouteLocation } from 'vue-router';

import { type MountingOptions, shallowMount } from '@vue/test-utils';
import dayjs from 'dayjs';

import AlertService from '@/shared/alert/alert.service';
import { DATE_TIME_LONG_FORMAT } from '@/shared/composables/date-format';

import ProductGradeUpdate from './product-grade-update.vue';

type ProductGradeUpdateComponentType = InstanceType<typeof ProductGradeUpdate>;

let route: Partial<RouteLocation>;
const routerGoMock = vi.fn();

vi.mock('vue-router', () => ({
  useRoute: () => route,
  useRouter: () => ({ go: routerGoMock }),
}));

const productGradeSample = { id: 123 };

describe('Component Tests', () => {
  let mountOptions: MountingOptions<ProductGradeUpdateComponentType>['global'];
  let alertService: AlertService;

  describe('ProductGrade Management Update Component', () => {
    let comp: ProductGradeUpdateComponentType;
    let productGradeServiceStub: any;

    beforeEach(() => {
      route = {};
      productGradeServiceStub = {
        retrieve: vi.fn(),
        find: vi.fn(),
        update: vi.fn(),
        create: vi.fn(),
      };
      productGradeServiceStub.retrieve.mockResolvedValueOnce([]);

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
          productGradeService: () => productGradeServiceStub,
          unitOfMeasureService: () => ({
            retrieve: vi.fn().mockResolvedValue({}),
          }),
          dashboardSubTopicService: () => ({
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
        const wrapper = shallowMount(ProductGradeUpdate, { global: mountOptions });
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
        const wrapper = shallowMount(ProductGradeUpdate, { global: mountOptions });
        comp = wrapper.vm;
        comp.productGrade = productGradeSample;
        productGradeServiceStub.update.mockResolvedValue(productGradeSample);

        // WHEN
        comp.save();
        await comp.$nextTick();

        // THEN
        expect(productGradeServiceStub.update).toHaveBeenCalledWith(productGradeSample);
        expect(comp.isSaving).toEqual(false);
      });

      it('Should call create service on save for new entity', async () => {
        // GIVEN
        const entity = {};
        productGradeServiceStub.create.mockResolvedValue(entity);
        const wrapper = shallowMount(ProductGradeUpdate, { global: mountOptions });
        comp = wrapper.vm;
        comp.productGrade = entity;

        // WHEN
        comp.save();
        await comp.$nextTick();

        // THEN
        expect(productGradeServiceStub.create).toHaveBeenCalledWith(entity);
        expect(comp.isSaving).toEqual(false);
      });
    });

    describe('Before route enter', () => {
      it('Should retrieve data', async () => {
        // GIVEN
        productGradeServiceStub.find.mockResolvedValue(productGradeSample);
        productGradeServiceStub.retrieve.mockResolvedValue([productGradeSample]);

        // WHEN
        route = {
          params: {
            productGradeId: `${productGradeSample.id}`,
          },
        };
        const wrapper = shallowMount(ProductGradeUpdate, { global: mountOptions });
        comp = wrapper.vm;
        await comp.$nextTick();

        // THEN
        expect(comp.productGrade).toMatchObject(productGradeSample);
      });
    });

    describe('Previous state', () => {
      it('Should go previous state', async () => {
        productGradeServiceStub.find.mockResolvedValue(productGradeSample);
        const wrapper = shallowMount(ProductGradeUpdate, { global: mountOptions });
        comp = wrapper.vm;
        await comp.$nextTick();

        comp.previousState();
        await comp.$nextTick();

        expect(routerGoMock).toHaveBeenCalledWith(-1);
      });
    });
  });
});
