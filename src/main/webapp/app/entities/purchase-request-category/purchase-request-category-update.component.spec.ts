import { afterEach, beforeEach, describe, expect, it, vi } from 'vitest';
import { type RouteLocation } from 'vue-router';

import { type MountingOptions, shallowMount } from '@vue/test-utils';

import AlertService from '@/shared/alert/alert.service';

import PurchaseRequestCategoryUpdate from './purchase-request-category-update.vue';

type PurchaseRequestCategoryUpdateComponentType = InstanceType<typeof PurchaseRequestCategoryUpdate>;

let route: Partial<RouteLocation>;
const routerGoMock = vi.fn();

vi.mock('vue-router', () => ({
  useRoute: () => route,
  useRouter: () => ({ go: routerGoMock }),
}));

const purchaseRequestCategorySample = { id: 123 };

describe('Component Tests', () => {
  let mountOptions: MountingOptions<PurchaseRequestCategoryUpdateComponentType>['global'];
  let alertService: AlertService;

  describe('PurchaseRequestCategory Management Update Component', () => {
    let comp: PurchaseRequestCategoryUpdateComponentType;
    let purchaseRequestCategoryServiceStub: any;

    beforeEach(() => {
      route = {};
      purchaseRequestCategoryServiceStub = {
        retrieve: vi.fn(),
        find: vi.fn(),
        update: vi.fn(),
        create: vi.fn(),
      };
      purchaseRequestCategoryServiceStub.retrieve.mockResolvedValueOnce([]);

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
          purchaseRequestCategoryService: () => purchaseRequestCategoryServiceStub,
        },
      };
    });

    afterEach(() => {
      vi.resetAllMocks();
    });

    describe('save', () => {
      it('Should call update service on save for existing entity', async () => {
        // GIVEN
        const wrapper = shallowMount(PurchaseRequestCategoryUpdate, { global: mountOptions });
        comp = wrapper.vm;
        comp.purchaseRequestCategory = purchaseRequestCategorySample;
        purchaseRequestCategoryServiceStub.update.mockResolvedValue(purchaseRequestCategorySample);

        // WHEN
        comp.save();
        await comp.$nextTick();

        // THEN
        expect(purchaseRequestCategoryServiceStub.update).toHaveBeenCalledWith(purchaseRequestCategorySample);
        expect(comp.isSaving).toEqual(false);
      });

      it('Should call create service on save for new entity', async () => {
        // GIVEN
        const entity = {};
        purchaseRequestCategoryServiceStub.create.mockResolvedValue(entity);
        const wrapper = shallowMount(PurchaseRequestCategoryUpdate, { global: mountOptions });
        comp = wrapper.vm;
        comp.purchaseRequestCategory = entity;

        // WHEN
        comp.save();
        await comp.$nextTick();

        // THEN
        expect(purchaseRequestCategoryServiceStub.create).toHaveBeenCalledWith(entity);
        expect(comp.isSaving).toEqual(false);
      });
    });

    describe('Before route enter', () => {
      it('Should retrieve data', async () => {
        // GIVEN
        purchaseRequestCategoryServiceStub.find.mockResolvedValue(purchaseRequestCategorySample);
        purchaseRequestCategoryServiceStub.retrieve.mockResolvedValue([purchaseRequestCategorySample]);

        // WHEN
        route = {
          params: {
            purchaseRequestCategoryId: `${purchaseRequestCategorySample.id}`,
          },
        };
        const wrapper = shallowMount(PurchaseRequestCategoryUpdate, { global: mountOptions });
        comp = wrapper.vm;
        await comp.$nextTick();

        // THEN
        expect(comp.purchaseRequestCategory).toMatchObject(purchaseRequestCategorySample);
      });
    });

    describe('Previous state', () => {
      it('Should go previous state', async () => {
        purchaseRequestCategoryServiceStub.find.mockResolvedValue(purchaseRequestCategorySample);
        const wrapper = shallowMount(PurchaseRequestCategoryUpdate, { global: mountOptions });
        comp = wrapper.vm;
        await comp.$nextTick();

        comp.previousState();
        await comp.$nextTick();

        expect(routerGoMock).toHaveBeenCalledWith(-1);
      });
    });
  });
});
