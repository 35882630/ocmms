import { afterEach, beforeEach, describe, expect, it, vi } from 'vitest';
import { type RouteLocation } from 'vue-router';

import { type MountingOptions, shallowMount } from '@vue/test-utils';
import dayjs from 'dayjs';

import AlertService from '@/shared/alert/alert.service';
import { DATE_TIME_LONG_FORMAT } from '@/shared/composables/date-format';

import IncidentCategoryUpdate from './incident-category-update.vue';

type IncidentCategoryUpdateComponentType = InstanceType<typeof IncidentCategoryUpdate>;

let route: Partial<RouteLocation>;
const routerGoMock = vi.fn();

vi.mock('vue-router', () => ({
  useRoute: () => route,
  useRouter: () => ({ go: routerGoMock }),
}));

const incidentCategorySample = { id: 123 };

describe('Component Tests', () => {
  let mountOptions: MountingOptions<IncidentCategoryUpdateComponentType>['global'];
  let alertService: AlertService;

  describe('IncidentCategory Management Update Component', () => {
    let comp: IncidentCategoryUpdateComponentType;
    let incidentCategoryServiceStub: any;

    beforeEach(() => {
      route = {};
      incidentCategoryServiceStub = {
        retrieve: vi.fn(),
        find: vi.fn(),
        update: vi.fn(),
        create: vi.fn(),
      };
      incidentCategoryServiceStub.retrieve.mockResolvedValueOnce([]);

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
          incidentCategoryService: () => incidentCategoryServiceStub,
        },
      };
    });

    afterEach(() => {
      vi.resetAllMocks();
    });

    describe('load', () => {
      beforeEach(() => {
        const wrapper = shallowMount(IncidentCategoryUpdate, { global: mountOptions });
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
        const wrapper = shallowMount(IncidentCategoryUpdate, { global: mountOptions });
        comp = wrapper.vm;
        comp.incidentCategory = incidentCategorySample;
        incidentCategoryServiceStub.update.mockResolvedValue(incidentCategorySample);

        // WHEN
        comp.save();
        await comp.$nextTick();

        // THEN
        expect(incidentCategoryServiceStub.update).toHaveBeenCalledWith(incidentCategorySample);
        expect(comp.isSaving).toEqual(false);
      });

      it('Should call create service on save for new entity', async () => {
        // GIVEN
        const entity = {};
        incidentCategoryServiceStub.create.mockResolvedValue(entity);
        const wrapper = shallowMount(IncidentCategoryUpdate, { global: mountOptions });
        comp = wrapper.vm;
        comp.incidentCategory = entity;

        // WHEN
        comp.save();
        await comp.$nextTick();

        // THEN
        expect(incidentCategoryServiceStub.create).toHaveBeenCalledWith(entity);
        expect(comp.isSaving).toEqual(false);
      });
    });

    describe('Before route enter', () => {
      it('Should retrieve data', async () => {
        // GIVEN
        incidentCategoryServiceStub.find.mockResolvedValue(incidentCategorySample);
        incidentCategoryServiceStub.retrieve.mockResolvedValue([incidentCategorySample]);

        // WHEN
        route = {
          params: {
            incidentCategoryId: `${incidentCategorySample.id}`,
          },
        };
        const wrapper = shallowMount(IncidentCategoryUpdate, { global: mountOptions });
        comp = wrapper.vm;
        await comp.$nextTick();

        // THEN
        expect(comp.incidentCategory).toMatchObject(incidentCategorySample);
      });
    });

    describe('Previous state', () => {
      it('Should go previous state', async () => {
        incidentCategoryServiceStub.find.mockResolvedValue(incidentCategorySample);
        const wrapper = shallowMount(IncidentCategoryUpdate, { global: mountOptions });
        comp = wrapper.vm;
        await comp.$nextTick();

        comp.previousState();
        await comp.$nextTick();

        expect(routerGoMock).toHaveBeenCalledWith(-1);
      });
    });
  });
});
