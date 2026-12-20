import { afterEach, beforeEach, describe, expect, it, vi } from 'vitest';
import { type RouteLocation } from 'vue-router';

import { type MountingOptions, shallowMount } from '@vue/test-utils';
import dayjs from 'dayjs';

import AlertService from '@/shared/alert/alert.service';
import { DATE_TIME_LONG_FORMAT } from '@/shared/composables/date-format';

import MaterialCategoryUpdate from './material-category-update.vue';

type MaterialCategoryUpdateComponentType = InstanceType<typeof MaterialCategoryUpdate>;

let route: Partial<RouteLocation>;
const routerGoMock = vi.fn();

vi.mock('vue-router', () => ({
  useRoute: () => route,
  useRouter: () => ({ go: routerGoMock }),
}));

const materialCategorySample = { id: 123 };

describe('Component Tests', () => {
  let mountOptions: MountingOptions<MaterialCategoryUpdateComponentType>['global'];
  let alertService: AlertService;

  describe('MaterialCategory Management Update Component', () => {
    let comp: MaterialCategoryUpdateComponentType;
    let materialCategoryServiceStub: any;

    beforeEach(() => {
      route = {};
      materialCategoryServiceStub = {
        retrieve: vi.fn(),
        find: vi.fn(),
        update: vi.fn(),
        create: vi.fn(),
      };
      materialCategoryServiceStub.retrieve.mockResolvedValueOnce([]);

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
          materialCategoryService: () => materialCategoryServiceStub,
        },
      };
    });

    afterEach(() => {
      vi.resetAllMocks();
    });

    describe('load', () => {
      beforeEach(() => {
        const wrapper = shallowMount(MaterialCategoryUpdate, { global: mountOptions });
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
        const wrapper = shallowMount(MaterialCategoryUpdate, { global: mountOptions });
        comp = wrapper.vm;
        comp.materialCategory = materialCategorySample;
        materialCategoryServiceStub.update.mockResolvedValue(materialCategorySample);

        // WHEN
        comp.save();
        await comp.$nextTick();

        // THEN
        expect(materialCategoryServiceStub.update).toHaveBeenCalledWith(materialCategorySample);
        expect(comp.isSaving).toEqual(false);
      });

      it('Should call create service on save for new entity', async () => {
        // GIVEN
        const entity = {};
        materialCategoryServiceStub.create.mockResolvedValue(entity);
        const wrapper = shallowMount(MaterialCategoryUpdate, { global: mountOptions });
        comp = wrapper.vm;
        comp.materialCategory = entity;

        // WHEN
        comp.save();
        await comp.$nextTick();

        // THEN
        expect(materialCategoryServiceStub.create).toHaveBeenCalledWith(entity);
        expect(comp.isSaving).toEqual(false);
      });
    });

    describe('Before route enter', () => {
      it('Should retrieve data', async () => {
        // GIVEN
        materialCategoryServiceStub.find.mockResolvedValue(materialCategorySample);
        materialCategoryServiceStub.retrieve.mockResolvedValue([materialCategorySample]);

        // WHEN
        route = {
          params: {
            materialCategoryId: `${materialCategorySample.id}`,
          },
        };
        const wrapper = shallowMount(MaterialCategoryUpdate, { global: mountOptions });
        comp = wrapper.vm;
        await comp.$nextTick();

        // THEN
        expect(comp.materialCategory).toMatchObject(materialCategorySample);
      });
    });

    describe('Previous state', () => {
      it('Should go previous state', async () => {
        materialCategoryServiceStub.find.mockResolvedValue(materialCategorySample);
        const wrapper = shallowMount(MaterialCategoryUpdate, { global: mountOptions });
        comp = wrapper.vm;
        await comp.$nextTick();

        comp.previousState();
        await comp.$nextTick();

        expect(routerGoMock).toHaveBeenCalledWith(-1);
      });
    });
  });
});
