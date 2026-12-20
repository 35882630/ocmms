import { afterEach, beforeEach, describe, expect, it, vi } from 'vitest';
import { type RouteLocation } from 'vue-router';

import { type MountingOptions, shallowMount } from '@vue/test-utils';
import dayjs from 'dayjs';

import AlertService from '@/shared/alert/alert.service';
import { DATE_TIME_LONG_FORMAT } from '@/shared/composables/date-format';

import OtDataSourceUpdate from './ot-data-source-update.vue';

type OtDataSourceUpdateComponentType = InstanceType<typeof OtDataSourceUpdate>;

let route: Partial<RouteLocation>;
const routerGoMock = vi.fn();

vi.mock('vue-router', () => ({
  useRoute: () => route,
  useRouter: () => ({ go: routerGoMock }),
}));

const otDataSourceSample = { id: 123 };

describe('Component Tests', () => {
  let mountOptions: MountingOptions<OtDataSourceUpdateComponentType>['global'];
  let alertService: AlertService;

  describe('OtDataSource Management Update Component', () => {
    let comp: OtDataSourceUpdateComponentType;
    let otDataSourceServiceStub: any;

    beforeEach(() => {
      route = {};
      otDataSourceServiceStub = {
        retrieve: vi.fn(),
        find: vi.fn(),
        update: vi.fn(),
        create: vi.fn(),
      };
      otDataSourceServiceStub.retrieve.mockResolvedValueOnce([]);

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
          otDataSourceService: () => otDataSourceServiceStub,
          otDeviceService: () => ({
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
        const wrapper = shallowMount(OtDataSourceUpdate, { global: mountOptions });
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
        const wrapper = shallowMount(OtDataSourceUpdate, { global: mountOptions });
        comp = wrapper.vm;
        comp.otDataSource = otDataSourceSample;
        otDataSourceServiceStub.update.mockResolvedValue(otDataSourceSample);

        // WHEN
        comp.save();
        await comp.$nextTick();

        // THEN
        expect(otDataSourceServiceStub.update).toHaveBeenCalledWith(otDataSourceSample);
        expect(comp.isSaving).toEqual(false);
      });

      it('Should call create service on save for new entity', async () => {
        // GIVEN
        const entity = {};
        otDataSourceServiceStub.create.mockResolvedValue(entity);
        const wrapper = shallowMount(OtDataSourceUpdate, { global: mountOptions });
        comp = wrapper.vm;
        comp.otDataSource = entity;

        // WHEN
        comp.save();
        await comp.$nextTick();

        // THEN
        expect(otDataSourceServiceStub.create).toHaveBeenCalledWith(entity);
        expect(comp.isSaving).toEqual(false);
      });
    });

    describe('Before route enter', () => {
      it('Should retrieve data', async () => {
        // GIVEN
        otDataSourceServiceStub.find.mockResolvedValue(otDataSourceSample);
        otDataSourceServiceStub.retrieve.mockResolvedValue([otDataSourceSample]);

        // WHEN
        route = {
          params: {
            otDataSourceId: `${otDataSourceSample.id}`,
          },
        };
        const wrapper = shallowMount(OtDataSourceUpdate, { global: mountOptions });
        comp = wrapper.vm;
        await comp.$nextTick();

        // THEN
        expect(comp.otDataSource).toMatchObject(otDataSourceSample);
      });
    });

    describe('Previous state', () => {
      it('Should go previous state', async () => {
        otDataSourceServiceStub.find.mockResolvedValue(otDataSourceSample);
        const wrapper = shallowMount(OtDataSourceUpdate, { global: mountOptions });
        comp = wrapper.vm;
        await comp.$nextTick();

        comp.previousState();
        await comp.$nextTick();

        expect(routerGoMock).toHaveBeenCalledWith(-1);
      });
    });
  });
});
