import { afterEach, beforeEach, describe, expect, it, vi } from 'vitest';
import { type RouteLocation } from 'vue-router';

import { type MountingOptions, shallowMount } from '@vue/test-utils';
import dayjs from 'dayjs';

import AlertService from '@/shared/alert/alert.service';
import { DATE_TIME_LONG_FORMAT } from '@/shared/composables/date-format';

import UtilityCostRecordUpdate from './utility-cost-record-update.vue';

type UtilityCostRecordUpdateComponentType = InstanceType<typeof UtilityCostRecordUpdate>;

let route: Partial<RouteLocation>;
const routerGoMock = vi.fn();

vi.mock('vue-router', () => ({
  useRoute: () => route,
  useRouter: () => ({ go: routerGoMock }),
}));

const utilityCostRecordSample = { id: 123 };

describe('Component Tests', () => {
  let mountOptions: MountingOptions<UtilityCostRecordUpdateComponentType>['global'];
  let alertService: AlertService;

  describe('UtilityCostRecord Management Update Component', () => {
    let comp: UtilityCostRecordUpdateComponentType;
    let utilityCostRecordServiceStub: any;

    beforeEach(() => {
      route = {};
      utilityCostRecordServiceStub = {
        retrieve: vi.fn(),
        find: vi.fn(),
        update: vi.fn(),
        create: vi.fn(),
      };
      utilityCostRecordServiceStub.retrieve.mockResolvedValueOnce([]);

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
          utilityCostRecordService: () => utilityCostRecordServiceStub,
          utilityMeterService: () => ({
            retrieve: vi.fn().mockResolvedValue({}),
          }),
          currencyService: () => ({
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
        const wrapper = shallowMount(UtilityCostRecordUpdate, { global: mountOptions });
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
        const wrapper = shallowMount(UtilityCostRecordUpdate, { global: mountOptions });
        comp = wrapper.vm;
        comp.utilityCostRecord = utilityCostRecordSample;
        utilityCostRecordServiceStub.update.mockResolvedValue(utilityCostRecordSample);

        // WHEN
        comp.save();
        await comp.$nextTick();

        // THEN
        expect(utilityCostRecordServiceStub.update).toHaveBeenCalledWith(utilityCostRecordSample);
        expect(comp.isSaving).toEqual(false);
      });

      it('Should call create service on save for new entity', async () => {
        // GIVEN
        const entity = {};
        utilityCostRecordServiceStub.create.mockResolvedValue(entity);
        const wrapper = shallowMount(UtilityCostRecordUpdate, { global: mountOptions });
        comp = wrapper.vm;
        comp.utilityCostRecord = entity;

        // WHEN
        comp.save();
        await comp.$nextTick();

        // THEN
        expect(utilityCostRecordServiceStub.create).toHaveBeenCalledWith(entity);
        expect(comp.isSaving).toEqual(false);
      });
    });

    describe('Before route enter', () => {
      it('Should retrieve data', async () => {
        // GIVEN
        utilityCostRecordServiceStub.find.mockResolvedValue(utilityCostRecordSample);
        utilityCostRecordServiceStub.retrieve.mockResolvedValue([utilityCostRecordSample]);

        // WHEN
        route = {
          params: {
            utilityCostRecordId: `${utilityCostRecordSample.id}`,
          },
        };
        const wrapper = shallowMount(UtilityCostRecordUpdate, { global: mountOptions });
        comp = wrapper.vm;
        await comp.$nextTick();

        // THEN
        expect(comp.utilityCostRecord).toMatchObject(utilityCostRecordSample);
      });
    });

    describe('Previous state', () => {
      it('Should go previous state', async () => {
        utilityCostRecordServiceStub.find.mockResolvedValue(utilityCostRecordSample);
        const wrapper = shallowMount(UtilityCostRecordUpdate, { global: mountOptions });
        comp = wrapper.vm;
        await comp.$nextTick();

        comp.previousState();
        await comp.$nextTick();

        expect(routerGoMock).toHaveBeenCalledWith(-1);
      });
    });
  });
});
