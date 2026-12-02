import { afterEach, beforeEach, describe, expect, it, vi } from 'vitest';
import { type RouteLocation } from 'vue-router';

import { type MountingOptions, shallowMount } from '@vue/test-utils';
import dayjs from 'dayjs';

import AlertService from '@/shared/alert/alert.service';
import { DATE_TIME_LONG_FORMAT } from '@/shared/composables/date-format';

import WaterIntensityUpdate from './water-intensity-update.vue';

type WaterIntensityUpdateComponentType = InstanceType<typeof WaterIntensityUpdate>;

let route: Partial<RouteLocation>;
const routerGoMock = vi.fn();

vi.mock('vue-router', () => ({
  useRoute: () => route,
  useRouter: () => ({ go: routerGoMock }),
}));

const waterIntensitySample = { id: 123 };

describe('Component Tests', () => {
  let mountOptions: MountingOptions<WaterIntensityUpdateComponentType>['global'];
  let alertService: AlertService;

  describe('WaterIntensity Management Update Component', () => {
    let comp: WaterIntensityUpdateComponentType;
    let waterIntensityServiceStub: any;

    beforeEach(() => {
      route = {};
      waterIntensityServiceStub = {
        retrieve: vi.fn(),
        find: vi.fn(),
        update: vi.fn(),
        create: vi.fn(),
      };
      waterIntensityServiceStub.retrieve.mockResolvedValueOnce([]);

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
          waterIntensityService: () => waterIntensityServiceStub,
          plantSectionService: () => ({
            retrieve: vi.fn().mockResolvedValue({}),
          }),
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
        const wrapper = shallowMount(WaterIntensityUpdate, { global: mountOptions });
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
        const wrapper = shallowMount(WaterIntensityUpdate, { global: mountOptions });
        comp = wrapper.vm;
        comp.waterIntensity = waterIntensitySample;
        waterIntensityServiceStub.update.mockResolvedValue(waterIntensitySample);

        // WHEN
        comp.save();
        await comp.$nextTick();

        // THEN
        expect(waterIntensityServiceStub.update).toHaveBeenCalledWith(waterIntensitySample);
        expect(comp.isSaving).toEqual(false);
      });

      it('Should call create service on save for new entity', async () => {
        // GIVEN
        const entity = {};
        waterIntensityServiceStub.create.mockResolvedValue(entity);
        const wrapper = shallowMount(WaterIntensityUpdate, { global: mountOptions });
        comp = wrapper.vm;
        comp.waterIntensity = entity;

        // WHEN
        comp.save();
        await comp.$nextTick();

        // THEN
        expect(waterIntensityServiceStub.create).toHaveBeenCalledWith(entity);
        expect(comp.isSaving).toEqual(false);
      });
    });

    describe('Before route enter', () => {
      it('Should retrieve data', async () => {
        // GIVEN
        waterIntensityServiceStub.find.mockResolvedValue(waterIntensitySample);
        waterIntensityServiceStub.retrieve.mockResolvedValue([waterIntensitySample]);

        // WHEN
        route = {
          params: {
            waterIntensityId: `${waterIntensitySample.id}`,
          },
        };
        const wrapper = shallowMount(WaterIntensityUpdate, { global: mountOptions });
        comp = wrapper.vm;
        await comp.$nextTick();

        // THEN
        expect(comp.waterIntensity).toMatchObject(waterIntensitySample);
      });
    });

    describe('Previous state', () => {
      it('Should go previous state', async () => {
        waterIntensityServiceStub.find.mockResolvedValue(waterIntensitySample);
        const wrapper = shallowMount(WaterIntensityUpdate, { global: mountOptions });
        comp = wrapper.vm;
        await comp.$nextTick();

        comp.previousState();
        await comp.$nextTick();

        expect(routerGoMock).toHaveBeenCalledWith(-1);
      });
    });
  });
});
