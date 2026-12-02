import { afterEach, beforeEach, describe, expect, it, vi } from 'vitest';
import { type RouteLocation } from 'vue-router';

import { type MountingOptions, shallowMount } from '@vue/test-utils';
import dayjs from 'dayjs';

import AlertService from '@/shared/alert/alert.service';
import { DATE_TIME_LONG_FORMAT } from '@/shared/composables/date-format';

import ObservationHazardousUpdate from './observation-hazardous-update.vue';

type ObservationHazardousUpdateComponentType = InstanceType<typeof ObservationHazardousUpdate>;

let route: Partial<RouteLocation>;
const routerGoMock = vi.fn();

vi.mock('vue-router', () => ({
  useRoute: () => route,
  useRouter: () => ({ go: routerGoMock }),
}));

const observationHazardousSample = { id: 123 };

describe('Component Tests', () => {
  let mountOptions: MountingOptions<ObservationHazardousUpdateComponentType>['global'];
  let alertService: AlertService;

  describe('ObservationHazardous Management Update Component', () => {
    let comp: ObservationHazardousUpdateComponentType;
    let observationHazardousServiceStub: any;

    beforeEach(() => {
      route = {};
      observationHazardousServiceStub = {
        retrieve: vi.fn(),
        find: vi.fn(),
        update: vi.fn(),
        create: vi.fn(),
      };
      observationHazardousServiceStub.retrieve.mockResolvedValueOnce([]);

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
          observationHazardousService: () => observationHazardousServiceStub,
          organizationMemberService: () => ({
            retrieve: vi.fn().mockResolvedValue({}),
          }),
          functionalLocationService: () => ({
            retrieve: vi.fn().mockResolvedValue({}),
          }),
          equipmentService: () => ({
            retrieve: vi.fn().mockResolvedValue({}),
          }),
          abcIndicatorService: () => ({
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
        const wrapper = shallowMount(ObservationHazardousUpdate, { global: mountOptions });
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
        const wrapper = shallowMount(ObservationHazardousUpdate, { global: mountOptions });
        comp = wrapper.vm;
        comp.observationHazardous = observationHazardousSample;
        observationHazardousServiceStub.update.mockResolvedValue(observationHazardousSample);

        // WHEN
        comp.save();
        await comp.$nextTick();

        // THEN
        expect(observationHazardousServiceStub.update).toHaveBeenCalledWith(observationHazardousSample);
        expect(comp.isSaving).toEqual(false);
      });

      it('Should call create service on save for new entity', async () => {
        // GIVEN
        const entity = {};
        observationHazardousServiceStub.create.mockResolvedValue(entity);
        const wrapper = shallowMount(ObservationHazardousUpdate, { global: mountOptions });
        comp = wrapper.vm;
        comp.observationHazardous = entity;

        // WHEN
        comp.save();
        await comp.$nextTick();

        // THEN
        expect(observationHazardousServiceStub.create).toHaveBeenCalledWith(entity);
        expect(comp.isSaving).toEqual(false);
      });
    });

    describe('Before route enter', () => {
      it('Should retrieve data', async () => {
        // GIVEN
        observationHazardousServiceStub.find.mockResolvedValue(observationHazardousSample);
        observationHazardousServiceStub.retrieve.mockResolvedValue([observationHazardousSample]);

        // WHEN
        route = {
          params: {
            observationHazardousId: `${observationHazardousSample.id}`,
          },
        };
        const wrapper = shallowMount(ObservationHazardousUpdate, { global: mountOptions });
        comp = wrapper.vm;
        await comp.$nextTick();

        // THEN
        expect(comp.observationHazardous).toMatchObject(observationHazardousSample);
      });
    });

    describe('Previous state', () => {
      it('Should go previous state', async () => {
        observationHazardousServiceStub.find.mockResolvedValue(observationHazardousSample);
        const wrapper = shallowMount(ObservationHazardousUpdate, { global: mountOptions });
        comp = wrapper.vm;
        await comp.$nextTick();

        comp.previousState();
        await comp.$nextTick();

        expect(routerGoMock).toHaveBeenCalledWith(-1);
      });
    });
  });
});
