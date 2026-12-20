import { afterEach, beforeEach, describe, expect, it, vi } from 'vitest';
import { type RouteLocation } from 'vue-router';

import { type MountingOptions, shallowMount } from '@vue/test-utils';
import dayjs from 'dayjs';

import AlertService from '@/shared/alert/alert.service';
import { DATE_TIME_LONG_FORMAT } from '@/shared/composables/date-format';

import MaterialInstockUpdate from './material-instock-update.vue';

type MaterialInstockUpdateComponentType = InstanceType<typeof MaterialInstockUpdate>;

let route: Partial<RouteLocation>;
const routerGoMock = vi.fn();

vi.mock('vue-router', () => ({
  useRoute: () => route,
  useRouter: () => ({ go: routerGoMock }),
}));

const materialInstockSample = { id: 123 };

describe('Component Tests', () => {
  let mountOptions: MountingOptions<MaterialInstockUpdateComponentType>['global'];
  let alertService: AlertService;

  describe('MaterialInstock Management Update Component', () => {
    let comp: MaterialInstockUpdateComponentType;
    let materialInstockServiceStub: any;

    beforeEach(() => {
      route = {};
      materialInstockServiceStub = {
        retrieve: vi.fn(),
        find: vi.fn(),
        update: vi.fn(),
        create: vi.fn(),
      };
      materialInstockServiceStub.retrieve.mockResolvedValueOnce([]);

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
          materialInstockService: () => materialInstockServiceStub,
          organizationMemberService: () => ({
            retrieve: vi.fn().mockResolvedValue({}),
          }),
          procurementInformationService: () => ({
            retrieve: vi.fn().mockResolvedValue({}),
          }),
          materialInventoryService: () => ({
            retrieve: vi.fn().mockResolvedValue({}),
          }),
          stockLocationService: () => ({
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
        const wrapper = shallowMount(MaterialInstockUpdate, { global: mountOptions });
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
        const wrapper = shallowMount(MaterialInstockUpdate, { global: mountOptions });
        comp = wrapper.vm;
        comp.materialInstock = materialInstockSample;
        materialInstockServiceStub.update.mockResolvedValue(materialInstockSample);

        // WHEN
        comp.save();
        await comp.$nextTick();

        // THEN
        expect(materialInstockServiceStub.update).toHaveBeenCalledWith(materialInstockSample);
        expect(comp.isSaving).toEqual(false);
      });

      it('Should call create service on save for new entity', async () => {
        // GIVEN
        const entity = {};
        materialInstockServiceStub.create.mockResolvedValue(entity);
        const wrapper = shallowMount(MaterialInstockUpdate, { global: mountOptions });
        comp = wrapper.vm;
        comp.materialInstock = entity;

        // WHEN
        comp.save();
        await comp.$nextTick();

        // THEN
        expect(materialInstockServiceStub.create).toHaveBeenCalledWith(entity);
        expect(comp.isSaving).toEqual(false);
      });
    });

    describe('Before route enter', () => {
      it('Should retrieve data', async () => {
        // GIVEN
        materialInstockServiceStub.find.mockResolvedValue(materialInstockSample);
        materialInstockServiceStub.retrieve.mockResolvedValue([materialInstockSample]);

        // WHEN
        route = {
          params: {
            materialInstockId: `${materialInstockSample.id}`,
          },
        };
        const wrapper = shallowMount(MaterialInstockUpdate, { global: mountOptions });
        comp = wrapper.vm;
        await comp.$nextTick();

        // THEN
        expect(comp.materialInstock).toMatchObject(materialInstockSample);
      });
    });

    describe('Previous state', () => {
      it('Should go previous state', async () => {
        materialInstockServiceStub.find.mockResolvedValue(materialInstockSample);
        const wrapper = shallowMount(MaterialInstockUpdate, { global: mountOptions });
        comp = wrapper.vm;
        await comp.$nextTick();

        comp.previousState();
        await comp.$nextTick();

        expect(routerGoMock).toHaveBeenCalledWith(-1);
      });
    });
  });
});
