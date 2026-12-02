import { afterEach, beforeEach, describe, expect, it, vi } from 'vitest';
import { type RouteLocation } from 'vue-router';

import { type MountingOptions, shallowMount } from '@vue/test-utils';
import dayjs from 'dayjs';

import AlertService from '@/shared/alert/alert.service';
import { DATE_TIME_LONG_FORMAT } from '@/shared/composables/date-format';

import InspectionStandardUpdate from './inspection-standard-update.vue';

type InspectionStandardUpdateComponentType = InstanceType<typeof InspectionStandardUpdate>;

let route: Partial<RouteLocation>;
const routerGoMock = vi.fn();

vi.mock('vue-router', () => ({
  useRoute: () => route,
  useRouter: () => ({ go: routerGoMock }),
}));

const inspectionStandardSample = { id: 123 };

describe('Component Tests', () => {
  let mountOptions: MountingOptions<InspectionStandardUpdateComponentType>['global'];
  let alertService: AlertService;

  describe('InspectionStandard Management Update Component', () => {
    let comp: InspectionStandardUpdateComponentType;
    let inspectionStandardServiceStub: any;

    beforeEach(() => {
      route = {};
      inspectionStandardServiceStub = {
        retrieve: vi.fn(),
        find: vi.fn(),
        update: vi.fn(),
        create: vi.fn(),
      };
      inspectionStandardServiceStub.retrieve.mockResolvedValueOnce([]);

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
          inspectionStandardService: () => inspectionStandardServiceStub,
        },
      };
    });

    afterEach(() => {
      vi.resetAllMocks();
    });

    describe('load', () => {
      beforeEach(() => {
        const wrapper = shallowMount(InspectionStandardUpdate, { global: mountOptions });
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
        const wrapper = shallowMount(InspectionStandardUpdate, { global: mountOptions });
        comp = wrapper.vm;
        comp.inspectionStandard = inspectionStandardSample;
        inspectionStandardServiceStub.update.mockResolvedValue(inspectionStandardSample);

        // WHEN
        comp.save();
        await comp.$nextTick();

        // THEN
        expect(inspectionStandardServiceStub.update).toHaveBeenCalledWith(inspectionStandardSample);
        expect(comp.isSaving).toEqual(false);
      });

      it('Should call create service on save for new entity', async () => {
        // GIVEN
        const entity = {};
        inspectionStandardServiceStub.create.mockResolvedValue(entity);
        const wrapper = shallowMount(InspectionStandardUpdate, { global: mountOptions });
        comp = wrapper.vm;
        comp.inspectionStandard = entity;

        // WHEN
        comp.save();
        await comp.$nextTick();

        // THEN
        expect(inspectionStandardServiceStub.create).toHaveBeenCalledWith(entity);
        expect(comp.isSaving).toEqual(false);
      });
    });

    describe('Before route enter', () => {
      it('Should retrieve data', async () => {
        // GIVEN
        inspectionStandardServiceStub.find.mockResolvedValue(inspectionStandardSample);
        inspectionStandardServiceStub.retrieve.mockResolvedValue([inspectionStandardSample]);

        // WHEN
        route = {
          params: {
            inspectionStandardId: `${inspectionStandardSample.id}`,
          },
        };
        const wrapper = shallowMount(InspectionStandardUpdate, { global: mountOptions });
        comp = wrapper.vm;
        await comp.$nextTick();

        // THEN
        expect(comp.inspectionStandard).toMatchObject(inspectionStandardSample);
      });
    });

    describe('Previous state', () => {
      it('Should go previous state', async () => {
        inspectionStandardServiceStub.find.mockResolvedValue(inspectionStandardSample);
        const wrapper = shallowMount(InspectionStandardUpdate, { global: mountOptions });
        comp = wrapper.vm;
        await comp.$nextTick();

        comp.previousState();
        await comp.$nextTick();

        expect(routerGoMock).toHaveBeenCalledWith(-1);
      });
    });
  });
});
