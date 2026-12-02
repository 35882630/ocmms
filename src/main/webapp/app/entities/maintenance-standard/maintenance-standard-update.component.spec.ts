import { afterEach, beforeEach, describe, expect, it, vi } from 'vitest';
import { type RouteLocation } from 'vue-router';

import { type MountingOptions, shallowMount } from '@vue/test-utils';
import dayjs from 'dayjs';

import AlertService from '@/shared/alert/alert.service';
import { DATE_TIME_LONG_FORMAT } from '@/shared/composables/date-format';

import MaintenanceStandardUpdate from './maintenance-standard-update.vue';

type MaintenanceStandardUpdateComponentType = InstanceType<typeof MaintenanceStandardUpdate>;

let route: Partial<RouteLocation>;
const routerGoMock = vi.fn();

vi.mock('vue-router', () => ({
  useRoute: () => route,
  useRouter: () => ({ go: routerGoMock }),
}));

const maintenanceStandardSample = { id: 123 };

describe('Component Tests', () => {
  let mountOptions: MountingOptions<MaintenanceStandardUpdateComponentType>['global'];
  let alertService: AlertService;

  describe('MaintenanceStandard Management Update Component', () => {
    let comp: MaintenanceStandardUpdateComponentType;
    let maintenanceStandardServiceStub: any;

    beforeEach(() => {
      route = {};
      maintenanceStandardServiceStub = {
        retrieve: vi.fn(),
        find: vi.fn(),
        update: vi.fn(),
        create: vi.fn(),
      };
      maintenanceStandardServiceStub.retrieve.mockResolvedValueOnce([]);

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
          maintenanceStandardService: () => maintenanceStandardServiceStub,
        },
      };
    });

    afterEach(() => {
      vi.resetAllMocks();
    });

    describe('load', () => {
      beforeEach(() => {
        const wrapper = shallowMount(MaintenanceStandardUpdate, { global: mountOptions });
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
        const wrapper = shallowMount(MaintenanceStandardUpdate, { global: mountOptions });
        comp = wrapper.vm;
        comp.maintenanceStandard = maintenanceStandardSample;
        maintenanceStandardServiceStub.update.mockResolvedValue(maintenanceStandardSample);

        // WHEN
        comp.save();
        await comp.$nextTick();

        // THEN
        expect(maintenanceStandardServiceStub.update).toHaveBeenCalledWith(maintenanceStandardSample);
        expect(comp.isSaving).toEqual(false);
      });

      it('Should call create service on save for new entity', async () => {
        // GIVEN
        const entity = {};
        maintenanceStandardServiceStub.create.mockResolvedValue(entity);
        const wrapper = shallowMount(MaintenanceStandardUpdate, { global: mountOptions });
        comp = wrapper.vm;
        comp.maintenanceStandard = entity;

        // WHEN
        comp.save();
        await comp.$nextTick();

        // THEN
        expect(maintenanceStandardServiceStub.create).toHaveBeenCalledWith(entity);
        expect(comp.isSaving).toEqual(false);
      });
    });

    describe('Before route enter', () => {
      it('Should retrieve data', async () => {
        // GIVEN
        maintenanceStandardServiceStub.find.mockResolvedValue(maintenanceStandardSample);
        maintenanceStandardServiceStub.retrieve.mockResolvedValue([maintenanceStandardSample]);

        // WHEN
        route = {
          params: {
            maintenanceStandardId: `${maintenanceStandardSample.id}`,
          },
        };
        const wrapper = shallowMount(MaintenanceStandardUpdate, { global: mountOptions });
        comp = wrapper.vm;
        await comp.$nextTick();

        // THEN
        expect(comp.maintenanceStandard).toMatchObject(maintenanceStandardSample);
      });
    });

    describe('Previous state', () => {
      it('Should go previous state', async () => {
        maintenanceStandardServiceStub.find.mockResolvedValue(maintenanceStandardSample);
        const wrapper = shallowMount(MaintenanceStandardUpdate, { global: mountOptions });
        comp = wrapper.vm;
        await comp.$nextTick();

        comp.previousState();
        await comp.$nextTick();

        expect(routerGoMock).toHaveBeenCalledWith(-1);
      });
    });
  });
});
