import { afterEach, beforeEach, describe, expect, it, vi } from 'vitest';
import { type RouteLocation } from 'vue-router';

import { type MountingOptions, shallowMount } from '@vue/test-utils';
import dayjs from 'dayjs';

import AlertService from '@/shared/alert/alert.service';
import { DATE_TIME_LONG_FORMAT } from '@/shared/composables/date-format';

import MaterialOutstockUpdate from './material-outstock-update.vue';

type MaterialOutstockUpdateComponentType = InstanceType<typeof MaterialOutstockUpdate>;

let route: Partial<RouteLocation>;
const routerGoMock = vi.fn();

vi.mock('vue-router', () => ({
  useRoute: () => route,
  useRouter: () => ({ go: routerGoMock }),
}));

const materialOutstockSample = { id: 123 };

describe('Component Tests', () => {
  let mountOptions: MountingOptions<MaterialOutstockUpdateComponentType>['global'];
  let alertService: AlertService;

  describe('MaterialOutstock Management Update Component', () => {
    let comp: MaterialOutstockUpdateComponentType;
    let materialOutstockServiceStub: any;

    beforeEach(() => {
      route = {};
      materialOutstockServiceStub = {
        retrieve: vi.fn(),
        find: vi.fn(),
        update: vi.fn(),
        create: vi.fn(),
      };
      materialOutstockServiceStub.retrieve.mockResolvedValueOnce([]);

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
          materialOutstockService: () => materialOutstockServiceStub,
          organizationMemberService: () => ({
            retrieve: vi.fn().mockResolvedValue({}),
          }),
          workTaskService: () => ({
            retrieve: vi.fn().mockResolvedValue({}),
          }),
          materialInstockService: () => ({
            retrieve: vi.fn().mockResolvedValue({}),
          }),
          materialInventoryService: () => ({
            retrieve: vi.fn().mockResolvedValue({}),
          }),
          procurementInformationService: () => ({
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
        const wrapper = shallowMount(MaterialOutstockUpdate, { global: mountOptions });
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
        const wrapper = shallowMount(MaterialOutstockUpdate, { global: mountOptions });
        comp = wrapper.vm;
        comp.materialOutstock = materialOutstockSample;
        materialOutstockServiceStub.update.mockResolvedValue(materialOutstockSample);

        // WHEN
        comp.save();
        await comp.$nextTick();

        // THEN
        expect(materialOutstockServiceStub.update).toHaveBeenCalledWith(materialOutstockSample);
        expect(comp.isSaving).toEqual(false);
      });

      it('Should call create service on save for new entity', async () => {
        // GIVEN
        const entity = {};
        materialOutstockServiceStub.create.mockResolvedValue(entity);
        const wrapper = shallowMount(MaterialOutstockUpdate, { global: mountOptions });
        comp = wrapper.vm;
        comp.materialOutstock = entity;

        // WHEN
        comp.save();
        await comp.$nextTick();

        // THEN
        expect(materialOutstockServiceStub.create).toHaveBeenCalledWith(entity);
        expect(comp.isSaving).toEqual(false);
      });
    });

    describe('Before route enter', () => {
      it('Should retrieve data', async () => {
        // GIVEN
        materialOutstockServiceStub.find.mockResolvedValue(materialOutstockSample);
        materialOutstockServiceStub.retrieve.mockResolvedValue([materialOutstockSample]);

        // WHEN
        route = {
          params: {
            materialOutstockId: `${materialOutstockSample.id}`,
          },
        };
        const wrapper = shallowMount(MaterialOutstockUpdate, { global: mountOptions });
        comp = wrapper.vm;
        await comp.$nextTick();

        // THEN
        expect(comp.materialOutstock).toMatchObject(materialOutstockSample);
      });
    });

    describe('Previous state', () => {
      it('Should go previous state', async () => {
        materialOutstockServiceStub.find.mockResolvedValue(materialOutstockSample);
        const wrapper = shallowMount(MaterialOutstockUpdate, { global: mountOptions });
        comp = wrapper.vm;
        await comp.$nextTick();

        comp.previousState();
        await comp.$nextTick();

        expect(routerGoMock).toHaveBeenCalledWith(-1);
      });
    });
  });
});
