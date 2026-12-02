import { afterEach, beforeEach, describe, expect, it, vi } from 'vitest';
import { type RouteLocation } from 'vue-router';

import { type MountingOptions, shallowMount } from '@vue/test-utils';
import dayjs from 'dayjs';

import AlertService from '@/shared/alert/alert.service';
import { DATE_TIME_LONG_FORMAT } from '@/shared/composables/date-format';

import EhssRateUpdate from './ehss-rate-update.vue';

type EhssRateUpdateComponentType = InstanceType<typeof EhssRateUpdate>;

let route: Partial<RouteLocation>;
const routerGoMock = vi.fn();

vi.mock('vue-router', () => ({
  useRoute: () => route,
  useRouter: () => ({ go: routerGoMock }),
}));

const ehssRateSample = { id: 123 };

describe('Component Tests', () => {
  let mountOptions: MountingOptions<EhssRateUpdateComponentType>['global'];
  let alertService: AlertService;

  describe('EhssRate Management Update Component', () => {
    let comp: EhssRateUpdateComponentType;
    let ehssRateServiceStub: any;

    beforeEach(() => {
      route = {};
      ehssRateServiceStub = {
        retrieve: vi.fn(),
        find: vi.fn(),
        update: vi.fn(),
        create: vi.fn(),
      };
      ehssRateServiceStub.retrieve.mockResolvedValueOnce([]);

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
          ehssRateService: () => ehssRateServiceStub,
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
        const wrapper = shallowMount(EhssRateUpdate, { global: mountOptions });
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
        const wrapper = shallowMount(EhssRateUpdate, { global: mountOptions });
        comp = wrapper.vm;
        comp.ehssRate = ehssRateSample;
        ehssRateServiceStub.update.mockResolvedValue(ehssRateSample);

        // WHEN
        comp.save();
        await comp.$nextTick();

        // THEN
        expect(ehssRateServiceStub.update).toHaveBeenCalledWith(ehssRateSample);
        expect(comp.isSaving).toEqual(false);
      });

      it('Should call create service on save for new entity', async () => {
        // GIVEN
        const entity = {};
        ehssRateServiceStub.create.mockResolvedValue(entity);
        const wrapper = shallowMount(EhssRateUpdate, { global: mountOptions });
        comp = wrapper.vm;
        comp.ehssRate = entity;

        // WHEN
        comp.save();
        await comp.$nextTick();

        // THEN
        expect(ehssRateServiceStub.create).toHaveBeenCalledWith(entity);
        expect(comp.isSaving).toEqual(false);
      });
    });

    describe('Before route enter', () => {
      it('Should retrieve data', async () => {
        // GIVEN
        ehssRateServiceStub.find.mockResolvedValue(ehssRateSample);
        ehssRateServiceStub.retrieve.mockResolvedValue([ehssRateSample]);

        // WHEN
        route = {
          params: {
            ehssRateId: `${ehssRateSample.id}`,
          },
        };
        const wrapper = shallowMount(EhssRateUpdate, { global: mountOptions });
        comp = wrapper.vm;
        await comp.$nextTick();

        // THEN
        expect(comp.ehssRate).toMatchObject(ehssRateSample);
      });
    });

    describe('Previous state', () => {
      it('Should go previous state', async () => {
        ehssRateServiceStub.find.mockResolvedValue(ehssRateSample);
        const wrapper = shallowMount(EhssRateUpdate, { global: mountOptions });
        comp = wrapper.vm;
        await comp.$nextTick();

        comp.previousState();
        await comp.$nextTick();

        expect(routerGoMock).toHaveBeenCalledWith(-1);
      });
    });
  });
});
