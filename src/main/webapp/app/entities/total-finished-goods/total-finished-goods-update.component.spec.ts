import { afterEach, beforeEach, describe, expect, it, vi } from 'vitest';
import { type RouteLocation } from 'vue-router';

import { type MountingOptions, shallowMount } from '@vue/test-utils';
import dayjs from 'dayjs';

import AlertService from '@/shared/alert/alert.service';
import { DATE_TIME_LONG_FORMAT } from '@/shared/composables/date-format';

import TotalFinishedGoodsUpdate from './total-finished-goods-update.vue';

type TotalFinishedGoodsUpdateComponentType = InstanceType<typeof TotalFinishedGoodsUpdate>;

let route: Partial<RouteLocation>;
const routerGoMock = vi.fn();

vi.mock('vue-router', () => ({
  useRoute: () => route,
  useRouter: () => ({ go: routerGoMock }),
}));

const totalFinishedGoodsSample = { id: 123 };

describe('Component Tests', () => {
  let mountOptions: MountingOptions<TotalFinishedGoodsUpdateComponentType>['global'];
  let alertService: AlertService;

  describe('TotalFinishedGoods Management Update Component', () => {
    let comp: TotalFinishedGoodsUpdateComponentType;
    let totalFinishedGoodsServiceStub: any;

    beforeEach(() => {
      route = {};
      totalFinishedGoodsServiceStub = {
        retrieve: vi.fn(),
        find: vi.fn(),
        update: vi.fn(),
        create: vi.fn(),
      };
      totalFinishedGoodsServiceStub.retrieve.mockResolvedValueOnce([]);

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
          totalFinishedGoodsService: () => totalFinishedGoodsServiceStub,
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
        const wrapper = shallowMount(TotalFinishedGoodsUpdate, { global: mountOptions });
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
        const wrapper = shallowMount(TotalFinishedGoodsUpdate, { global: mountOptions });
        comp = wrapper.vm;
        comp.totalFinishedGoods = totalFinishedGoodsSample;
        totalFinishedGoodsServiceStub.update.mockResolvedValue(totalFinishedGoodsSample);

        // WHEN
        comp.save();
        await comp.$nextTick();

        // THEN
        expect(totalFinishedGoodsServiceStub.update).toHaveBeenCalledWith(totalFinishedGoodsSample);
        expect(comp.isSaving).toEqual(false);
      });

      it('Should call create service on save for new entity', async () => {
        // GIVEN
        const entity = {};
        totalFinishedGoodsServiceStub.create.mockResolvedValue(entity);
        const wrapper = shallowMount(TotalFinishedGoodsUpdate, { global: mountOptions });
        comp = wrapper.vm;
        comp.totalFinishedGoods = entity;

        // WHEN
        comp.save();
        await comp.$nextTick();

        // THEN
        expect(totalFinishedGoodsServiceStub.create).toHaveBeenCalledWith(entity);
        expect(comp.isSaving).toEqual(false);
      });
    });

    describe('Before route enter', () => {
      it('Should retrieve data', async () => {
        // GIVEN
        totalFinishedGoodsServiceStub.find.mockResolvedValue(totalFinishedGoodsSample);
        totalFinishedGoodsServiceStub.retrieve.mockResolvedValue([totalFinishedGoodsSample]);

        // WHEN
        route = {
          params: {
            totalFinishedGoodsId: `${totalFinishedGoodsSample.id}`,
          },
        };
        const wrapper = shallowMount(TotalFinishedGoodsUpdate, { global: mountOptions });
        comp = wrapper.vm;
        await comp.$nextTick();

        // THEN
        expect(comp.totalFinishedGoods).toMatchObject(totalFinishedGoodsSample);
      });
    });

    describe('Previous state', () => {
      it('Should go previous state', async () => {
        totalFinishedGoodsServiceStub.find.mockResolvedValue(totalFinishedGoodsSample);
        const wrapper = shallowMount(TotalFinishedGoodsUpdate, { global: mountOptions });
        comp = wrapper.vm;
        await comp.$nextTick();

        comp.previousState();
        await comp.$nextTick();

        expect(routerGoMock).toHaveBeenCalledWith(-1);
      });
    });
  });
});
