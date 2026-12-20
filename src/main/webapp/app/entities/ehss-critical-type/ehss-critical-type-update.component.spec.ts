import { afterEach, beforeEach, describe, expect, it, vi } from 'vitest';
import { type RouteLocation } from 'vue-router';

import { type MountingOptions, shallowMount } from '@vue/test-utils';
import dayjs from 'dayjs';

import AlertService from '@/shared/alert/alert.service';
import { DATE_TIME_LONG_FORMAT } from '@/shared/composables/date-format';

import EhssCriticalTypeUpdate from './ehss-critical-type-update.vue';

type EhssCriticalTypeUpdateComponentType = InstanceType<typeof EhssCriticalTypeUpdate>;

let route: Partial<RouteLocation>;
const routerGoMock = vi.fn();

vi.mock('vue-router', () => ({
  useRoute: () => route,
  useRouter: () => ({ go: routerGoMock }),
}));

const ehssCriticalTypeSample = { id: 123 };

describe('Component Tests', () => {
  let mountOptions: MountingOptions<EhssCriticalTypeUpdateComponentType>['global'];
  let alertService: AlertService;

  describe('EhssCriticalType Management Update Component', () => {
    let comp: EhssCriticalTypeUpdateComponentType;
    let ehssCriticalTypeServiceStub: any;

    beforeEach(() => {
      route = {};
      ehssCriticalTypeServiceStub = {
        retrieve: vi.fn(),
        find: vi.fn(),
        update: vi.fn(),
        create: vi.fn(),
      };
      ehssCriticalTypeServiceStub.retrieve.mockResolvedValueOnce([]);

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
          ehssCriticalTypeService: () => ehssCriticalTypeServiceStub,
        },
      };
    });

    afterEach(() => {
      vi.resetAllMocks();
    });

    describe('load', () => {
      beforeEach(() => {
        const wrapper = shallowMount(EhssCriticalTypeUpdate, { global: mountOptions });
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
        const wrapper = shallowMount(EhssCriticalTypeUpdate, { global: mountOptions });
        comp = wrapper.vm;
        comp.ehssCriticalType = ehssCriticalTypeSample;
        ehssCriticalTypeServiceStub.update.mockResolvedValue(ehssCriticalTypeSample);

        // WHEN
        comp.save();
        await comp.$nextTick();

        // THEN
        expect(ehssCriticalTypeServiceStub.update).toHaveBeenCalledWith(ehssCriticalTypeSample);
        expect(comp.isSaving).toEqual(false);
      });

      it('Should call create service on save for new entity', async () => {
        // GIVEN
        const entity = {};
        ehssCriticalTypeServiceStub.create.mockResolvedValue(entity);
        const wrapper = shallowMount(EhssCriticalTypeUpdate, { global: mountOptions });
        comp = wrapper.vm;
        comp.ehssCriticalType = entity;

        // WHEN
        comp.save();
        await comp.$nextTick();

        // THEN
        expect(ehssCriticalTypeServiceStub.create).toHaveBeenCalledWith(entity);
        expect(comp.isSaving).toEqual(false);
      });
    });

    describe('Before route enter', () => {
      it('Should retrieve data', async () => {
        // GIVEN
        ehssCriticalTypeServiceStub.find.mockResolvedValue(ehssCriticalTypeSample);
        ehssCriticalTypeServiceStub.retrieve.mockResolvedValue([ehssCriticalTypeSample]);

        // WHEN
        route = {
          params: {
            ehssCriticalTypeId: `${ehssCriticalTypeSample.id}`,
          },
        };
        const wrapper = shallowMount(EhssCriticalTypeUpdate, { global: mountOptions });
        comp = wrapper.vm;
        await comp.$nextTick();

        // THEN
        expect(comp.ehssCriticalType).toMatchObject(ehssCriticalTypeSample);
      });
    });

    describe('Previous state', () => {
      it('Should go previous state', async () => {
        ehssCriticalTypeServiceStub.find.mockResolvedValue(ehssCriticalTypeSample);
        const wrapper = shallowMount(EhssCriticalTypeUpdate, { global: mountOptions });
        comp = wrapper.vm;
        await comp.$nextTick();

        comp.previousState();
        await comp.$nextTick();

        expect(routerGoMock).toHaveBeenCalledWith(-1);
      });
    });
  });
});
