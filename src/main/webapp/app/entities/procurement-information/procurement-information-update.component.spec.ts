import { afterEach, beforeEach, describe, expect, it, vi } from 'vitest';
import { type RouteLocation } from 'vue-router';

import { type MountingOptions, shallowMount } from '@vue/test-utils';
import dayjs from 'dayjs';

import AlertService from '@/shared/alert/alert.service';
import { DATE_TIME_LONG_FORMAT } from '@/shared/composables/date-format';

import ProcurementInformationUpdate from './procurement-information-update.vue';

type ProcurementInformationUpdateComponentType = InstanceType<typeof ProcurementInformationUpdate>;

let route: Partial<RouteLocation>;
const routerGoMock = vi.fn();

vi.mock('vue-router', () => ({
  useRoute: () => route,
  useRouter: () => ({ go: routerGoMock }),
}));

const procurementInformationSample = { id: 123 };

describe('Component Tests', () => {
  let mountOptions: MountingOptions<ProcurementInformationUpdateComponentType>['global'];
  let alertService: AlertService;

  describe('ProcurementInformation Management Update Component', () => {
    let comp: ProcurementInformationUpdateComponentType;
    let procurementInformationServiceStub: any;

    beforeEach(() => {
      route = {};
      procurementInformationServiceStub = {
        retrieve: vi.fn(),
        find: vi.fn(),
        update: vi.fn(),
        create: vi.fn(),
      };
      procurementInformationServiceStub.retrieve.mockResolvedValueOnce([]);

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
          procurementInformationService: () => procurementInformationServiceStub,
          organizationMemberService: () => ({
            retrieve: vi.fn().mockResolvedValue({}),
          }),
          materialInventoryService: () => ({
            retrieve: vi.fn().mockResolvedValue({}),
          }),
          currencyService: () => ({
            retrieve: vi.fn().mockResolvedValue({}),
          }),
          purchaseRequestPriorityService: () => ({
            retrieve: vi.fn().mockResolvedValue({}),
          }),
          purchaseRequestCategoryService: () => ({
            retrieve: vi.fn().mockResolvedValue({}),
          }),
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
        const wrapper = shallowMount(ProcurementInformationUpdate, { global: mountOptions });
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
        const wrapper = shallowMount(ProcurementInformationUpdate, { global: mountOptions });
        comp = wrapper.vm;
        comp.procurementInformation = procurementInformationSample;
        procurementInformationServiceStub.update.mockResolvedValue(procurementInformationSample);

        // WHEN
        comp.save();
        await comp.$nextTick();

        // THEN
        expect(procurementInformationServiceStub.update).toHaveBeenCalledWith(procurementInformationSample);
        expect(comp.isSaving).toEqual(false);
      });

      it('Should call create service on save for new entity', async () => {
        // GIVEN
        const entity = {};
        procurementInformationServiceStub.create.mockResolvedValue(entity);
        const wrapper = shallowMount(ProcurementInformationUpdate, { global: mountOptions });
        comp = wrapper.vm;
        comp.procurementInformation = entity;

        // WHEN
        comp.save();
        await comp.$nextTick();

        // THEN
        expect(procurementInformationServiceStub.create).toHaveBeenCalledWith(entity);
        expect(comp.isSaving).toEqual(false);
      });
    });

    describe('Before route enter', () => {
      it('Should retrieve data', async () => {
        // GIVEN
        procurementInformationServiceStub.find.mockResolvedValue(procurementInformationSample);
        procurementInformationServiceStub.retrieve.mockResolvedValue([procurementInformationSample]);

        // WHEN
        route = {
          params: {
            procurementInformationId: `${procurementInformationSample.id}`,
          },
        };
        const wrapper = shallowMount(ProcurementInformationUpdate, { global: mountOptions });
        comp = wrapper.vm;
        await comp.$nextTick();

        // THEN
        expect(comp.procurementInformation).toMatchObject(procurementInformationSample);
      });
    });

    describe('Previous state', () => {
      it('Should go previous state', async () => {
        procurementInformationServiceStub.find.mockResolvedValue(procurementInformationSample);
        const wrapper = shallowMount(ProcurementInformationUpdate, { global: mountOptions });
        comp = wrapper.vm;
        await comp.$nextTick();

        comp.previousState();
        await comp.$nextTick();

        expect(routerGoMock).toHaveBeenCalledWith(-1);
      });
    });
  });
});
