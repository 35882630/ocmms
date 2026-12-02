import { afterEach, beforeEach, describe, expect, it, vi } from 'vitest';
import { type RouteLocation } from 'vue-router';

import { type MountingOptions, shallowMount } from '@vue/test-utils';
import dayjs from 'dayjs';

import AlertService from '@/shared/alert/alert.service';
import { DATE_TIME_LONG_FORMAT } from '@/shared/composables/date-format';

import RfidReaderTerminalUpdate from './rfid-reader-terminal-update.vue';

type RfidReaderTerminalUpdateComponentType = InstanceType<typeof RfidReaderTerminalUpdate>;

let route: Partial<RouteLocation>;
const routerGoMock = vi.fn();

vi.mock('vue-router', () => ({
  useRoute: () => route,
  useRouter: () => ({ go: routerGoMock }),
}));

const rfidReaderTerminalSample = { id: 123 };

describe('Component Tests', () => {
  let mountOptions: MountingOptions<RfidReaderTerminalUpdateComponentType>['global'];
  let alertService: AlertService;

  describe('RfidReaderTerminal Management Update Component', () => {
    let comp: RfidReaderTerminalUpdateComponentType;
    let rfidReaderTerminalServiceStub: any;

    beforeEach(() => {
      route = {};
      rfidReaderTerminalServiceStub = {
        retrieve: vi.fn(),
        find: vi.fn(),
        update: vi.fn(),
        create: vi.fn(),
      };
      rfidReaderTerminalServiceStub.retrieve.mockResolvedValueOnce([]);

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
          rfidReaderTerminalService: () => rfidReaderTerminalServiceStub,
          warehouseService: () => ({
            retrieve: vi.fn().mockResolvedValue({}),
          }),
          functionalLocationService: () => ({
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
        const wrapper = shallowMount(RfidReaderTerminalUpdate, { global: mountOptions });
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
        const wrapper = shallowMount(RfidReaderTerminalUpdate, { global: mountOptions });
        comp = wrapper.vm;
        comp.rfidReaderTerminal = rfidReaderTerminalSample;
        rfidReaderTerminalServiceStub.update.mockResolvedValue(rfidReaderTerminalSample);

        // WHEN
        comp.save();
        await comp.$nextTick();

        // THEN
        expect(rfidReaderTerminalServiceStub.update).toHaveBeenCalledWith(rfidReaderTerminalSample);
        expect(comp.isSaving).toEqual(false);
      });

      it('Should call create service on save for new entity', async () => {
        // GIVEN
        const entity = {};
        rfidReaderTerminalServiceStub.create.mockResolvedValue(entity);
        const wrapper = shallowMount(RfidReaderTerminalUpdate, { global: mountOptions });
        comp = wrapper.vm;
        comp.rfidReaderTerminal = entity;

        // WHEN
        comp.save();
        await comp.$nextTick();

        // THEN
        expect(rfidReaderTerminalServiceStub.create).toHaveBeenCalledWith(entity);
        expect(comp.isSaving).toEqual(false);
      });
    });

    describe('Before route enter', () => {
      it('Should retrieve data', async () => {
        // GIVEN
        rfidReaderTerminalServiceStub.find.mockResolvedValue(rfidReaderTerminalSample);
        rfidReaderTerminalServiceStub.retrieve.mockResolvedValue([rfidReaderTerminalSample]);

        // WHEN
        route = {
          params: {
            rfidReaderTerminalId: `${rfidReaderTerminalSample.id}`,
          },
        };
        const wrapper = shallowMount(RfidReaderTerminalUpdate, { global: mountOptions });
        comp = wrapper.vm;
        await comp.$nextTick();

        // THEN
        expect(comp.rfidReaderTerminal).toMatchObject(rfidReaderTerminalSample);
      });
    });

    describe('Previous state', () => {
      it('Should go previous state', async () => {
        rfidReaderTerminalServiceStub.find.mockResolvedValue(rfidReaderTerminalSample);
        const wrapper = shallowMount(RfidReaderTerminalUpdate, { global: mountOptions });
        comp = wrapper.vm;
        await comp.$nextTick();

        comp.previousState();
        await comp.$nextTick();

        expect(routerGoMock).toHaveBeenCalledWith(-1);
      });
    });
  });
});
