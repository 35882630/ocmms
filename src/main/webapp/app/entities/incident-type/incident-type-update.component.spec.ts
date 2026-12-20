import { afterEach, beforeEach, describe, expect, it, vi } from 'vitest';
import { type RouteLocation } from 'vue-router';

import { type MountingOptions, shallowMount } from '@vue/test-utils';
import dayjs from 'dayjs';

import AlertService from '@/shared/alert/alert.service';
import { DATE_TIME_LONG_FORMAT } from '@/shared/composables/date-format';

import IncidentTypeUpdate from './incident-type-update.vue';

type IncidentTypeUpdateComponentType = InstanceType<typeof IncidentTypeUpdate>;

let route: Partial<RouteLocation>;
const routerGoMock = vi.fn();

vi.mock('vue-router', () => ({
  useRoute: () => route,
  useRouter: () => ({ go: routerGoMock }),
}));

const incidentTypeSample = { id: 123 };

describe('Component Tests', () => {
  let mountOptions: MountingOptions<IncidentTypeUpdateComponentType>['global'];
  let alertService: AlertService;

  describe('IncidentType Management Update Component', () => {
    let comp: IncidentTypeUpdateComponentType;
    let incidentTypeServiceStub: any;

    beforeEach(() => {
      route = {};
      incidentTypeServiceStub = {
        retrieve: vi.fn(),
        find: vi.fn(),
        update: vi.fn(),
        create: vi.fn(),
      };
      incidentTypeServiceStub.retrieve.mockResolvedValueOnce([]);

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
          incidentTypeService: () => incidentTypeServiceStub,
        },
      };
    });

    afterEach(() => {
      vi.resetAllMocks();
    });

    describe('load', () => {
      beforeEach(() => {
        const wrapper = shallowMount(IncidentTypeUpdate, { global: mountOptions });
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
        const wrapper = shallowMount(IncidentTypeUpdate, { global: mountOptions });
        comp = wrapper.vm;
        comp.incidentType = incidentTypeSample;
        incidentTypeServiceStub.update.mockResolvedValue(incidentTypeSample);

        // WHEN
        comp.save();
        await comp.$nextTick();

        // THEN
        expect(incidentTypeServiceStub.update).toHaveBeenCalledWith(incidentTypeSample);
        expect(comp.isSaving).toEqual(false);
      });

      it('Should call create service on save for new entity', async () => {
        // GIVEN
        const entity = {};
        incidentTypeServiceStub.create.mockResolvedValue(entity);
        const wrapper = shallowMount(IncidentTypeUpdate, { global: mountOptions });
        comp = wrapper.vm;
        comp.incidentType = entity;

        // WHEN
        comp.save();
        await comp.$nextTick();

        // THEN
        expect(incidentTypeServiceStub.create).toHaveBeenCalledWith(entity);
        expect(comp.isSaving).toEqual(false);
      });
    });

    describe('Before route enter', () => {
      it('Should retrieve data', async () => {
        // GIVEN
        incidentTypeServiceStub.find.mockResolvedValue(incidentTypeSample);
        incidentTypeServiceStub.retrieve.mockResolvedValue([incidentTypeSample]);

        // WHEN
        route = {
          params: {
            incidentTypeId: `${incidentTypeSample.id}`,
          },
        };
        const wrapper = shallowMount(IncidentTypeUpdate, { global: mountOptions });
        comp = wrapper.vm;
        await comp.$nextTick();

        // THEN
        expect(comp.incidentType).toMatchObject(incidentTypeSample);
      });
    });

    describe('Previous state', () => {
      it('Should go previous state', async () => {
        incidentTypeServiceStub.find.mockResolvedValue(incidentTypeSample);
        const wrapper = shallowMount(IncidentTypeUpdate, { global: mountOptions });
        comp = wrapper.vm;
        await comp.$nextTick();

        comp.previousState();
        await comp.$nextTick();

        expect(routerGoMock).toHaveBeenCalledWith(-1);
      });
    });
  });
});
