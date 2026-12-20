import { afterEach, beforeEach, describe, expect, it, vi } from 'vitest';
import { type RouteLocation } from 'vue-router';

import { type MountingOptions, shallowMount } from '@vue/test-utils';
import dayjs from 'dayjs';

import AlertService from '@/shared/alert/alert.service';
import { DATE_TIME_LONG_FORMAT } from '@/shared/composables/date-format';

import MaterialDisciplineUpdate from './material-discipline-update.vue';

type MaterialDisciplineUpdateComponentType = InstanceType<typeof MaterialDisciplineUpdate>;

let route: Partial<RouteLocation>;
const routerGoMock = vi.fn();

vi.mock('vue-router', () => ({
  useRoute: () => route,
  useRouter: () => ({ go: routerGoMock }),
}));

const materialDisciplineSample = { id: 123 };

describe('Component Tests', () => {
  let mountOptions: MountingOptions<MaterialDisciplineUpdateComponentType>['global'];
  let alertService: AlertService;

  describe('MaterialDiscipline Management Update Component', () => {
    let comp: MaterialDisciplineUpdateComponentType;
    let materialDisciplineServiceStub: any;

    beforeEach(() => {
      route = {};
      materialDisciplineServiceStub = {
        retrieve: vi.fn(),
        find: vi.fn(),
        update: vi.fn(),
        create: vi.fn(),
      };
      materialDisciplineServiceStub.retrieve.mockResolvedValueOnce([]);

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
          materialDisciplineService: () => materialDisciplineServiceStub,
        },
      };
    });

    afterEach(() => {
      vi.resetAllMocks();
    });

    describe('load', () => {
      beforeEach(() => {
        const wrapper = shallowMount(MaterialDisciplineUpdate, { global: mountOptions });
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
        const wrapper = shallowMount(MaterialDisciplineUpdate, { global: mountOptions });
        comp = wrapper.vm;
        comp.materialDiscipline = materialDisciplineSample;
        materialDisciplineServiceStub.update.mockResolvedValue(materialDisciplineSample);

        // WHEN
        comp.save();
        await comp.$nextTick();

        // THEN
        expect(materialDisciplineServiceStub.update).toHaveBeenCalledWith(materialDisciplineSample);
        expect(comp.isSaving).toEqual(false);
      });

      it('Should call create service on save for new entity', async () => {
        // GIVEN
        const entity = {};
        materialDisciplineServiceStub.create.mockResolvedValue(entity);
        const wrapper = shallowMount(MaterialDisciplineUpdate, { global: mountOptions });
        comp = wrapper.vm;
        comp.materialDiscipline = entity;

        // WHEN
        comp.save();
        await comp.$nextTick();

        // THEN
        expect(materialDisciplineServiceStub.create).toHaveBeenCalledWith(entity);
        expect(comp.isSaving).toEqual(false);
      });
    });

    describe('Before route enter', () => {
      it('Should retrieve data', async () => {
        // GIVEN
        materialDisciplineServiceStub.find.mockResolvedValue(materialDisciplineSample);
        materialDisciplineServiceStub.retrieve.mockResolvedValue([materialDisciplineSample]);

        // WHEN
        route = {
          params: {
            materialDisciplineId: `${materialDisciplineSample.id}`,
          },
        };
        const wrapper = shallowMount(MaterialDisciplineUpdate, { global: mountOptions });
        comp = wrapper.vm;
        await comp.$nextTick();

        // THEN
        expect(comp.materialDiscipline).toMatchObject(materialDisciplineSample);
      });
    });

    describe('Previous state', () => {
      it('Should go previous state', async () => {
        materialDisciplineServiceStub.find.mockResolvedValue(materialDisciplineSample);
        const wrapper = shallowMount(MaterialDisciplineUpdate, { global: mountOptions });
        comp = wrapper.vm;
        await comp.$nextTick();

        comp.previousState();
        await comp.$nextTick();

        expect(routerGoMock).toHaveBeenCalledWith(-1);
      });
    });
  });
});
