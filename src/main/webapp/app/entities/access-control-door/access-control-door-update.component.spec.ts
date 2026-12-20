import { afterEach, beforeEach, describe, expect, it, vi } from 'vitest';
import { type RouteLocation } from 'vue-router';

import { type MountingOptions, shallowMount } from '@vue/test-utils';
import dayjs from 'dayjs';

import AlertService from '@/shared/alert/alert.service';
import { DATE_TIME_LONG_FORMAT } from '@/shared/composables/date-format';

import AccessControlDoorUpdate from './access-control-door-update.vue';

type AccessControlDoorUpdateComponentType = InstanceType<typeof AccessControlDoorUpdate>;

let route: Partial<RouteLocation>;
const routerGoMock = vi.fn();

vi.mock('vue-router', () => ({
  useRoute: () => route,
  useRouter: () => ({ go: routerGoMock }),
}));

const accessControlDoorSample = { id: 123 };

describe('Component Tests', () => {
  let mountOptions: MountingOptions<AccessControlDoorUpdateComponentType>['global'];
  let alertService: AlertService;

  describe('AccessControlDoor Management Update Component', () => {
    let comp: AccessControlDoorUpdateComponentType;
    let accessControlDoorServiceStub: any;

    beforeEach(() => {
      route = {};
      accessControlDoorServiceStub = {
        retrieve: vi.fn(),
        find: vi.fn(),
        update: vi.fn(),
        create: vi.fn(),
      };
      accessControlDoorServiceStub.retrieve.mockResolvedValueOnce([]);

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
          accessControlDoorService: () => accessControlDoorServiceStub,
        },
      };
    });

    afterEach(() => {
      vi.resetAllMocks();
    });

    describe('load', () => {
      beforeEach(() => {
        const wrapper = shallowMount(AccessControlDoorUpdate, { global: mountOptions });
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
        const wrapper = shallowMount(AccessControlDoorUpdate, { global: mountOptions });
        comp = wrapper.vm;
        comp.accessControlDoor = accessControlDoorSample;
        accessControlDoorServiceStub.update.mockResolvedValue(accessControlDoorSample);

        // WHEN
        comp.save();
        await comp.$nextTick();

        // THEN
        expect(accessControlDoorServiceStub.update).toHaveBeenCalledWith(accessControlDoorSample);
        expect(comp.isSaving).toEqual(false);
      });

      it('Should call create service on save for new entity', async () => {
        // GIVEN
        const entity = {};
        accessControlDoorServiceStub.create.mockResolvedValue(entity);
        const wrapper = shallowMount(AccessControlDoorUpdate, { global: mountOptions });
        comp = wrapper.vm;
        comp.accessControlDoor = entity;

        // WHEN
        comp.save();
        await comp.$nextTick();

        // THEN
        expect(accessControlDoorServiceStub.create).toHaveBeenCalledWith(entity);
        expect(comp.isSaving).toEqual(false);
      });
    });

    describe('Before route enter', () => {
      it('Should retrieve data', async () => {
        // GIVEN
        accessControlDoorServiceStub.find.mockResolvedValue(accessControlDoorSample);
        accessControlDoorServiceStub.retrieve.mockResolvedValue([accessControlDoorSample]);

        // WHEN
        route = {
          params: {
            accessControlDoorId: `${accessControlDoorSample.id}`,
          },
        };
        const wrapper = shallowMount(AccessControlDoorUpdate, { global: mountOptions });
        comp = wrapper.vm;
        await comp.$nextTick();

        // THEN
        expect(comp.accessControlDoor).toMatchObject(accessControlDoorSample);
      });
    });

    describe('Previous state', () => {
      it('Should go previous state', async () => {
        accessControlDoorServiceStub.find.mockResolvedValue(accessControlDoorSample);
        const wrapper = shallowMount(AccessControlDoorUpdate, { global: mountOptions });
        comp = wrapper.vm;
        await comp.$nextTick();

        comp.previousState();
        await comp.$nextTick();

        expect(routerGoMock).toHaveBeenCalledWith(-1);
      });
    });
  });
});
