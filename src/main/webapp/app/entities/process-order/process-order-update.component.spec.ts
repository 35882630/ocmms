import { afterEach, beforeEach, describe, expect, it, vi } from 'vitest';
import { type RouteLocation } from 'vue-router';

import { type MountingOptions, shallowMount } from '@vue/test-utils';
import dayjs from 'dayjs';

import AlertService from '@/shared/alert/alert.service';
import { DATE_TIME_LONG_FORMAT } from '@/shared/composables/date-format';

import ProcessOrderUpdate from './process-order-update.vue';

type ProcessOrderUpdateComponentType = InstanceType<typeof ProcessOrderUpdate>;

let route: Partial<RouteLocation>;
const routerGoMock = vi.fn();

vi.mock('vue-router', () => ({
  useRoute: () => route,
  useRouter: () => ({ go: routerGoMock }),
}));

const processOrderSample = { id: 123 };

describe('Component Tests', () => {
  let mountOptions: MountingOptions<ProcessOrderUpdateComponentType>['global'];
  let alertService: AlertService;

  describe('ProcessOrder Management Update Component', () => {
    let comp: ProcessOrderUpdateComponentType;
    let processOrderServiceStub: any;

    beforeEach(() => {
      route = {};
      processOrderServiceStub = {
        retrieve: vi.fn(),
        find: vi.fn(),
        update: vi.fn(),
        create: vi.fn(),
      };
      processOrderServiceStub.retrieve.mockResolvedValueOnce([]);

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
          processOrderService: () => processOrderServiceStub,
          unitOfMeasureService: () => ({
            retrieve: vi.fn().mockResolvedValue({}),
          }),
          organizationService: () => ({
            retrieve: vi.fn().mockResolvedValue({}),
          }),
          productLabelTemplateService: () => ({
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
        const wrapper = shallowMount(ProcessOrderUpdate, { global: mountOptions });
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
        const wrapper = shallowMount(ProcessOrderUpdate, { global: mountOptions });
        comp = wrapper.vm;
        comp.processOrder = processOrderSample;
        processOrderServiceStub.update.mockResolvedValue(processOrderSample);

        // WHEN
        comp.save();
        await comp.$nextTick();

        // THEN
        expect(processOrderServiceStub.update).toHaveBeenCalledWith(processOrderSample);
        expect(comp.isSaving).toEqual(false);
      });

      it('Should call create service on save for new entity', async () => {
        // GIVEN
        const entity = {};
        processOrderServiceStub.create.mockResolvedValue(entity);
        const wrapper = shallowMount(ProcessOrderUpdate, { global: mountOptions });
        comp = wrapper.vm;
        comp.processOrder = entity;

        // WHEN
        comp.save();
        await comp.$nextTick();

        // THEN
        expect(processOrderServiceStub.create).toHaveBeenCalledWith(entity);
        expect(comp.isSaving).toEqual(false);
      });
    });

    describe('Before route enter', () => {
      it('Should retrieve data', async () => {
        // GIVEN
        processOrderServiceStub.find.mockResolvedValue(processOrderSample);
        processOrderServiceStub.retrieve.mockResolvedValue([processOrderSample]);

        // WHEN
        route = {
          params: {
            processOrderId: `${processOrderSample.id}`,
          },
        };
        const wrapper = shallowMount(ProcessOrderUpdate, { global: mountOptions });
        comp = wrapper.vm;
        await comp.$nextTick();

        // THEN
        expect(comp.processOrder).toMatchObject(processOrderSample);
      });
    });

    describe('Previous state', () => {
      it('Should go previous state', async () => {
        processOrderServiceStub.find.mockResolvedValue(processOrderSample);
        const wrapper = shallowMount(ProcessOrderUpdate, { global: mountOptions });
        comp = wrapper.vm;
        await comp.$nextTick();

        comp.previousState();
        await comp.$nextTick();

        expect(routerGoMock).toHaveBeenCalledWith(-1);
      });
    });
  });
});
