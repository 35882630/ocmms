import { afterEach, beforeEach, describe, expect, it, vi } from 'vitest';
import { type RouteLocation } from 'vue-router';

import { type MountingOptions, shallowMount } from '@vue/test-utils';
import dayjs from 'dayjs';

import AlertService from '@/shared/alert/alert.service';
import { DATE_TIME_LONG_FORMAT } from '@/shared/composables/date-format';

import WaterConsumptionUpdate from './water-consumption-update.vue';

type WaterConsumptionUpdateComponentType = InstanceType<typeof WaterConsumptionUpdate>;

let route: Partial<RouteLocation>;
const routerGoMock = vi.fn();

vi.mock('vue-router', () => ({
  useRoute: () => route,
  useRouter: () => ({ go: routerGoMock }),
}));

const waterConsumptionSample = { id: 123 };

describe('Component Tests', () => {
  let mountOptions: MountingOptions<WaterConsumptionUpdateComponentType>['global'];
  let alertService: AlertService;

  describe('WaterConsumption Management Update Component', () => {
    let comp: WaterConsumptionUpdateComponentType;
    let waterConsumptionServiceStub: any;

    beforeEach(() => {
      route = {};
      waterConsumptionServiceStub = {
        retrieve: vi.fn(),
        find: vi.fn(),
        update: vi.fn(),
        create: vi.fn(),
      };
      waterConsumptionServiceStub.retrieve.mockResolvedValueOnce([]);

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
          waterConsumptionService: () => waterConsumptionServiceStub,
          utilityMeterService: () => ({
            retrieve: vi.fn().mockResolvedValue({}),
          }),
          unitOfMeasureService: () => ({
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
        const wrapper = shallowMount(WaterConsumptionUpdate, { global: mountOptions });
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
        const wrapper = shallowMount(WaterConsumptionUpdate, { global: mountOptions });
        comp = wrapper.vm;
        comp.waterConsumption = waterConsumptionSample;
        waterConsumptionServiceStub.update.mockResolvedValue(waterConsumptionSample);

        // WHEN
        comp.save();
        await comp.$nextTick();

        // THEN
        expect(waterConsumptionServiceStub.update).toHaveBeenCalledWith(waterConsumptionSample);
        expect(comp.isSaving).toEqual(false);
      });

      it('Should call create service on save for new entity', async () => {
        // GIVEN
        const entity = {};
        waterConsumptionServiceStub.create.mockResolvedValue(entity);
        const wrapper = shallowMount(WaterConsumptionUpdate, { global: mountOptions });
        comp = wrapper.vm;
        comp.waterConsumption = entity;

        // WHEN
        comp.save();
        await comp.$nextTick();

        // THEN
        expect(waterConsumptionServiceStub.create).toHaveBeenCalledWith(entity);
        expect(comp.isSaving).toEqual(false);
      });
    });

    describe('Before route enter', () => {
      it('Should retrieve data', async () => {
        // GIVEN
        waterConsumptionServiceStub.find.mockResolvedValue(waterConsumptionSample);
        waterConsumptionServiceStub.retrieve.mockResolvedValue([waterConsumptionSample]);

        // WHEN
        route = {
          params: {
            waterConsumptionId: `${waterConsumptionSample.id}`,
          },
        };
        const wrapper = shallowMount(WaterConsumptionUpdate, { global: mountOptions });
        comp = wrapper.vm;
        await comp.$nextTick();

        // THEN
        expect(comp.waterConsumption).toMatchObject(waterConsumptionSample);
      });
    });

    describe('Previous state', () => {
      it('Should go previous state', async () => {
        waterConsumptionServiceStub.find.mockResolvedValue(waterConsumptionSample);
        const wrapper = shallowMount(WaterConsumptionUpdate, { global: mountOptions });
        comp = wrapper.vm;
        await comp.$nextTick();

        comp.previousState();
        await comp.$nextTick();

        expect(routerGoMock).toHaveBeenCalledWith(-1);
      });
    });
  });
});
