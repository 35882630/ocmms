import { afterEach, beforeEach, describe, expect, it, vi } from 'vitest';
import { type RouteLocation } from 'vue-router';

import { type MountingOptions, shallowMount } from '@vue/test-utils';
import dayjs from 'dayjs';

import AlertService from '@/shared/alert/alert.service';
import { DATE_TIME_LONG_FORMAT } from '@/shared/composables/date-format';

import OnStreamFactorUpdate from './on-stream-factor-update.vue';

type OnStreamFactorUpdateComponentType = InstanceType<typeof OnStreamFactorUpdate>;

let route: Partial<RouteLocation>;
const routerGoMock = vi.fn();

vi.mock('vue-router', () => ({
  useRoute: () => route,
  useRouter: () => ({ go: routerGoMock }),
}));

const onStreamFactorSample = { id: 123 };

describe('Component Tests', () => {
  let mountOptions: MountingOptions<OnStreamFactorUpdateComponentType>['global'];
  let alertService: AlertService;

  describe('OnStreamFactor Management Update Component', () => {
    let comp: OnStreamFactorUpdateComponentType;
    let onStreamFactorServiceStub: any;

    beforeEach(() => {
      route = {};
      onStreamFactorServiceStub = {
        retrieve: vi.fn(),
        find: vi.fn(),
        update: vi.fn(),
        create: vi.fn(),
      };
      onStreamFactorServiceStub.retrieve.mockResolvedValueOnce([]);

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
          onStreamFactorService: () => onStreamFactorServiceStub,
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
        const wrapper = shallowMount(OnStreamFactorUpdate, { global: mountOptions });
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
        const wrapper = shallowMount(OnStreamFactorUpdate, { global: mountOptions });
        comp = wrapper.vm;
        comp.onStreamFactor = onStreamFactorSample;
        onStreamFactorServiceStub.update.mockResolvedValue(onStreamFactorSample);

        // WHEN
        comp.save();
        await comp.$nextTick();

        // THEN
        expect(onStreamFactorServiceStub.update).toHaveBeenCalledWith(onStreamFactorSample);
        expect(comp.isSaving).toEqual(false);
      });

      it('Should call create service on save for new entity', async () => {
        // GIVEN
        const entity = {};
        onStreamFactorServiceStub.create.mockResolvedValue(entity);
        const wrapper = shallowMount(OnStreamFactorUpdate, { global: mountOptions });
        comp = wrapper.vm;
        comp.onStreamFactor = entity;

        // WHEN
        comp.save();
        await comp.$nextTick();

        // THEN
        expect(onStreamFactorServiceStub.create).toHaveBeenCalledWith(entity);
        expect(comp.isSaving).toEqual(false);
      });
    });

    describe('Before route enter', () => {
      it('Should retrieve data', async () => {
        // GIVEN
        onStreamFactorServiceStub.find.mockResolvedValue(onStreamFactorSample);
        onStreamFactorServiceStub.retrieve.mockResolvedValue([onStreamFactorSample]);

        // WHEN
        route = {
          params: {
            onStreamFactorId: `${onStreamFactorSample.id}`,
          },
        };
        const wrapper = shallowMount(OnStreamFactorUpdate, { global: mountOptions });
        comp = wrapper.vm;
        await comp.$nextTick();

        // THEN
        expect(comp.onStreamFactor).toMatchObject(onStreamFactorSample);
      });
    });

    describe('Previous state', () => {
      it('Should go previous state', async () => {
        onStreamFactorServiceStub.find.mockResolvedValue(onStreamFactorSample);
        const wrapper = shallowMount(OnStreamFactorUpdate, { global: mountOptions });
        comp = wrapper.vm;
        await comp.$nextTick();

        comp.previousState();
        await comp.$nextTick();

        expect(routerGoMock).toHaveBeenCalledWith(-1);
      });
    });
  });
});
