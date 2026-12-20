import { afterEach, beforeEach, describe, expect, it, vi } from 'vitest';
import { type RouteLocation } from 'vue-router';

import { type MountingOptions, shallowMount } from '@vue/test-utils';
import dayjs from 'dayjs';

import AlertService from '@/shared/alert/alert.service';
import { DATE_TIME_LONG_FORMAT } from '@/shared/composables/date-format';

import ObservationStatusUpdate from './observation-status-update.vue';

type ObservationStatusUpdateComponentType = InstanceType<typeof ObservationStatusUpdate>;

let route: Partial<RouteLocation>;
const routerGoMock = vi.fn();

vi.mock('vue-router', () => ({
  useRoute: () => route,
  useRouter: () => ({ go: routerGoMock }),
}));

const observationStatusSample = { id: 123 };

describe('Component Tests', () => {
  let mountOptions: MountingOptions<ObservationStatusUpdateComponentType>['global'];
  let alertService: AlertService;

  describe('ObservationStatus Management Update Component', () => {
    let comp: ObservationStatusUpdateComponentType;
    let observationStatusServiceStub: any;

    beforeEach(() => {
      route = {};
      observationStatusServiceStub = {
        retrieve: vi.fn(),
        find: vi.fn(),
        update: vi.fn(),
        create: vi.fn(),
      };
      observationStatusServiceStub.retrieve.mockResolvedValueOnce([]);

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
          observationStatusService: () => observationStatusServiceStub,
        },
      };
    });

    afterEach(() => {
      vi.resetAllMocks();
    });

    describe('load', () => {
      beforeEach(() => {
        const wrapper = shallowMount(ObservationStatusUpdate, { global: mountOptions });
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
        const wrapper = shallowMount(ObservationStatusUpdate, { global: mountOptions });
        comp = wrapper.vm;
        comp.observationStatus = observationStatusSample;
        observationStatusServiceStub.update.mockResolvedValue(observationStatusSample);

        // WHEN
        comp.save();
        await comp.$nextTick();

        // THEN
        expect(observationStatusServiceStub.update).toHaveBeenCalledWith(observationStatusSample);
        expect(comp.isSaving).toEqual(false);
      });

      it('Should call create service on save for new entity', async () => {
        // GIVEN
        const entity = {};
        observationStatusServiceStub.create.mockResolvedValue(entity);
        const wrapper = shallowMount(ObservationStatusUpdate, { global: mountOptions });
        comp = wrapper.vm;
        comp.observationStatus = entity;

        // WHEN
        comp.save();
        await comp.$nextTick();

        // THEN
        expect(observationStatusServiceStub.create).toHaveBeenCalledWith(entity);
        expect(comp.isSaving).toEqual(false);
      });
    });

    describe('Before route enter', () => {
      it('Should retrieve data', async () => {
        // GIVEN
        observationStatusServiceStub.find.mockResolvedValue(observationStatusSample);
        observationStatusServiceStub.retrieve.mockResolvedValue([observationStatusSample]);

        // WHEN
        route = {
          params: {
            observationStatusId: `${observationStatusSample.id}`,
          },
        };
        const wrapper = shallowMount(ObservationStatusUpdate, { global: mountOptions });
        comp = wrapper.vm;
        await comp.$nextTick();

        // THEN
        expect(comp.observationStatus).toMatchObject(observationStatusSample);
      });
    });

    describe('Previous state', () => {
      it('Should go previous state', async () => {
        observationStatusServiceStub.find.mockResolvedValue(observationStatusSample);
        const wrapper = shallowMount(ObservationStatusUpdate, { global: mountOptions });
        comp = wrapper.vm;
        await comp.$nextTick();

        comp.previousState();
        await comp.$nextTick();

        expect(routerGoMock).toHaveBeenCalledWith(-1);
      });
    });
  });
});
