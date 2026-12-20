import { afterEach, beforeEach, describe, expect, it, vi } from 'vitest';
import { type RouteLocation } from 'vue-router';

import { type MountingOptions, shallowMount } from '@vue/test-utils';
import dayjs from 'dayjs';

import AlertService from '@/shared/alert/alert.service';
import { DATE_TIME_LONG_FORMAT } from '@/shared/composables/date-format';

import PlantLocationUpdate from './plant-location-update.vue';

type PlantLocationUpdateComponentType = InstanceType<typeof PlantLocationUpdate>;

let route: Partial<RouteLocation>;
const routerGoMock = vi.fn();

vi.mock('vue-router', () => ({
  useRoute: () => route,
  useRouter: () => ({ go: routerGoMock }),
}));

const plantLocationSample = { id: 123 };

describe('Component Tests', () => {
  let mountOptions: MountingOptions<PlantLocationUpdateComponentType>['global'];
  let alertService: AlertService;

  describe('PlantLocation Management Update Component', () => {
    let comp: PlantLocationUpdateComponentType;
    let plantLocationServiceStub: any;

    beforeEach(() => {
      route = {};
      plantLocationServiceStub = {
        retrieve: vi.fn(),
        find: vi.fn(),
        update: vi.fn(),
        create: vi.fn(),
      };
      plantLocationServiceStub.retrieve.mockResolvedValueOnce([]);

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
          plantLocationService: () => plantLocationServiceStub,
          organizationService: () => ({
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
        const wrapper = shallowMount(PlantLocationUpdate, { global: mountOptions });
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
        const wrapper = shallowMount(PlantLocationUpdate, { global: mountOptions });
        comp = wrapper.vm;
        comp.plantLocation = plantLocationSample;
        plantLocationServiceStub.update.mockResolvedValue(plantLocationSample);

        // WHEN
        comp.save();
        await comp.$nextTick();

        // THEN
        expect(plantLocationServiceStub.update).toHaveBeenCalledWith(plantLocationSample);
        expect(comp.isSaving).toEqual(false);
      });

      it('Should call create service on save for new entity', async () => {
        // GIVEN
        const entity = {};
        plantLocationServiceStub.create.mockResolvedValue(entity);
        const wrapper = shallowMount(PlantLocationUpdate, { global: mountOptions });
        comp = wrapper.vm;
        comp.plantLocation = entity;

        // WHEN
        comp.save();
        await comp.$nextTick();

        // THEN
        expect(plantLocationServiceStub.create).toHaveBeenCalledWith(entity);
        expect(comp.isSaving).toEqual(false);
      });
    });

    describe('Before route enter', () => {
      it('Should retrieve data', async () => {
        // GIVEN
        plantLocationServiceStub.find.mockResolvedValue(plantLocationSample);
        plantLocationServiceStub.retrieve.mockResolvedValue([plantLocationSample]);

        // WHEN
        route = {
          params: {
            plantLocationId: `${plantLocationSample.id}`,
          },
        };
        const wrapper = shallowMount(PlantLocationUpdate, { global: mountOptions });
        comp = wrapper.vm;
        await comp.$nextTick();

        // THEN
        expect(comp.plantLocation).toMatchObject(plantLocationSample);
      });
    });

    describe('Previous state', () => {
      it('Should go previous state', async () => {
        plantLocationServiceStub.find.mockResolvedValue(plantLocationSample);
        const wrapper = shallowMount(PlantLocationUpdate, { global: mountOptions });
        comp = wrapper.vm;
        await comp.$nextTick();

        comp.previousState();
        await comp.$nextTick();

        expect(routerGoMock).toHaveBeenCalledWith(-1);
      });
    });
  });
});
