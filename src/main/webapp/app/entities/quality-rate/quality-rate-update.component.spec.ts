import { afterEach, beforeEach, describe, expect, it, vi } from 'vitest';
import { type RouteLocation } from 'vue-router';

import { type MountingOptions, shallowMount } from '@vue/test-utils';
import dayjs from 'dayjs';

import AlertService from '@/shared/alert/alert.service';
import { DATE_TIME_LONG_FORMAT } from '@/shared/composables/date-format';

import QualityRateUpdate from './quality-rate-update.vue';

type QualityRateUpdateComponentType = InstanceType<typeof QualityRateUpdate>;

let route: Partial<RouteLocation>;
const routerGoMock = vi.fn();

vi.mock('vue-router', () => ({
  useRoute: () => route,
  useRouter: () => ({ go: routerGoMock }),
}));

const qualityRateSample = { id: 123 };

describe('Component Tests', () => {
  let mountOptions: MountingOptions<QualityRateUpdateComponentType>['global'];
  let alertService: AlertService;

  describe('QualityRate Management Update Component', () => {
    let comp: QualityRateUpdateComponentType;
    let qualityRateServiceStub: any;

    beforeEach(() => {
      route = {};
      qualityRateServiceStub = {
        retrieve: vi.fn(),
        find: vi.fn(),
        update: vi.fn(),
        create: vi.fn(),
      };
      qualityRateServiceStub.retrieve.mockResolvedValueOnce([]);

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
          qualityRateService: () => qualityRateServiceStub,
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
        const wrapper = shallowMount(QualityRateUpdate, { global: mountOptions });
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
        const wrapper = shallowMount(QualityRateUpdate, { global: mountOptions });
        comp = wrapper.vm;
        comp.qualityRate = qualityRateSample;
        qualityRateServiceStub.update.mockResolvedValue(qualityRateSample);

        // WHEN
        comp.save();
        await comp.$nextTick();

        // THEN
        expect(qualityRateServiceStub.update).toHaveBeenCalledWith(qualityRateSample);
        expect(comp.isSaving).toEqual(false);
      });

      it('Should call create service on save for new entity', async () => {
        // GIVEN
        const entity = {};
        qualityRateServiceStub.create.mockResolvedValue(entity);
        const wrapper = shallowMount(QualityRateUpdate, { global: mountOptions });
        comp = wrapper.vm;
        comp.qualityRate = entity;

        // WHEN
        comp.save();
        await comp.$nextTick();

        // THEN
        expect(qualityRateServiceStub.create).toHaveBeenCalledWith(entity);
        expect(comp.isSaving).toEqual(false);
      });
    });

    describe('Before route enter', () => {
      it('Should retrieve data', async () => {
        // GIVEN
        qualityRateServiceStub.find.mockResolvedValue(qualityRateSample);
        qualityRateServiceStub.retrieve.mockResolvedValue([qualityRateSample]);

        // WHEN
        route = {
          params: {
            qualityRateId: `${qualityRateSample.id}`,
          },
        };
        const wrapper = shallowMount(QualityRateUpdate, { global: mountOptions });
        comp = wrapper.vm;
        await comp.$nextTick();

        // THEN
        expect(comp.qualityRate).toMatchObject(qualityRateSample);
      });
    });

    describe('Previous state', () => {
      it('Should go previous state', async () => {
        qualityRateServiceStub.find.mockResolvedValue(qualityRateSample);
        const wrapper = shallowMount(QualityRateUpdate, { global: mountOptions });
        comp = wrapper.vm;
        await comp.$nextTick();

        comp.previousState();
        await comp.$nextTick();

        expect(routerGoMock).toHaveBeenCalledWith(-1);
      });
    });
  });
});
