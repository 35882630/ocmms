import { afterEach, beforeEach, describe, expect, it, vi } from 'vitest';
import { type RouteLocation } from 'vue-router';

import { type MountingOptions, shallowMount } from '@vue/test-utils';
import dayjs from 'dayjs';

import AlertService from '@/shared/alert/alert.service';
import { DATE_TIME_LONG_FORMAT } from '@/shared/composables/date-format';

import ProductItemUpdate from './product-item-update.vue';

type ProductItemUpdateComponentType = InstanceType<typeof ProductItemUpdate>;

let route: Partial<RouteLocation>;
const routerGoMock = vi.fn();

vi.mock('vue-router', () => ({
  useRoute: () => route,
  useRouter: () => ({ go: routerGoMock }),
}));

const productItemSample = { id: 123 };

describe('Component Tests', () => {
  let mountOptions: MountingOptions<ProductItemUpdateComponentType>['global'];
  let alertService: AlertService;

  describe('ProductItem Management Update Component', () => {
    let comp: ProductItemUpdateComponentType;
    let productItemServiceStub: any;

    beforeEach(() => {
      route = {};
      productItemServiceStub = {
        retrieve: vi.fn(),
        find: vi.fn(),
        update: vi.fn(),
        create: vi.fn(),
      };
      productItemServiceStub.retrieve.mockResolvedValueOnce([]);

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
          productItemService: () => productItemServiceStub,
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
        const wrapper = shallowMount(ProductItemUpdate, { global: mountOptions });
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
        const wrapper = shallowMount(ProductItemUpdate, { global: mountOptions });
        comp = wrapper.vm;
        comp.productItem = productItemSample;
        productItemServiceStub.update.mockResolvedValue(productItemSample);

        // WHEN
        comp.save();
        await comp.$nextTick();

        // THEN
        expect(productItemServiceStub.update).toHaveBeenCalledWith(productItemSample);
        expect(comp.isSaving).toEqual(false);
      });

      it('Should call create service on save for new entity', async () => {
        // GIVEN
        const entity = {};
        productItemServiceStub.create.mockResolvedValue(entity);
        const wrapper = shallowMount(ProductItemUpdate, { global: mountOptions });
        comp = wrapper.vm;
        comp.productItem = entity;

        // WHEN
        comp.save();
        await comp.$nextTick();

        // THEN
        expect(productItemServiceStub.create).toHaveBeenCalledWith(entity);
        expect(comp.isSaving).toEqual(false);
      });
    });

    describe('Before route enter', () => {
      it('Should retrieve data', async () => {
        // GIVEN
        productItemServiceStub.find.mockResolvedValue(productItemSample);
        productItemServiceStub.retrieve.mockResolvedValue([productItemSample]);

        // WHEN
        route = {
          params: {
            productItemId: `${productItemSample.id}`,
          },
        };
        const wrapper = shallowMount(ProductItemUpdate, { global: mountOptions });
        comp = wrapper.vm;
        await comp.$nextTick();

        // THEN
        expect(comp.productItem).toMatchObject(productItemSample);
      });
    });

    describe('Previous state', () => {
      it('Should go previous state', async () => {
        productItemServiceStub.find.mockResolvedValue(productItemSample);
        const wrapper = shallowMount(ProductItemUpdate, { global: mountOptions });
        comp = wrapper.vm;
        await comp.$nextTick();

        comp.previousState();
        await comp.$nextTick();

        expect(routerGoMock).toHaveBeenCalledWith(-1);
      });
    });
  });
});
