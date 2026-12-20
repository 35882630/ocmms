import { afterEach, beforeEach, describe, expect, it, vi } from 'vitest';
import { type RouteLocation } from 'vue-router';

import { type MountingOptions, shallowMount } from '@vue/test-utils';
import dayjs from 'dayjs';

import AlertService from '@/shared/alert/alert.service';
import { DATE_TIME_LONG_FORMAT } from '@/shared/composables/date-format';

import AlarmPriorityUpdate from './alarm-priority-update.vue';

type AlarmPriorityUpdateComponentType = InstanceType<typeof AlarmPriorityUpdate>;

let route: Partial<RouteLocation>;
const routerGoMock = vi.fn();

vi.mock('vue-router', () => ({
  useRoute: () => route,
  useRouter: () => ({ go: routerGoMock }),
}));

const alarmPrioritySample = { id: 123 };

describe('Component Tests', () => {
  let mountOptions: MountingOptions<AlarmPriorityUpdateComponentType>['global'];
  let alertService: AlertService;

  describe('AlarmPriority Management Update Component', () => {
    let comp: AlarmPriorityUpdateComponentType;
    let alarmPriorityServiceStub: any;

    beforeEach(() => {
      route = {};
      alarmPriorityServiceStub = {
        retrieve: vi.fn(),
        find: vi.fn(),
        update: vi.fn(),
        create: vi.fn(),
      };
      alarmPriorityServiceStub.retrieve.mockResolvedValueOnce([]);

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
          alarmPriorityService: () => alarmPriorityServiceStub,
        },
      };
    });

    afterEach(() => {
      vi.resetAllMocks();
    });

    describe('load', () => {
      beforeEach(() => {
        const wrapper = shallowMount(AlarmPriorityUpdate, { global: mountOptions });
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
        const wrapper = shallowMount(AlarmPriorityUpdate, { global: mountOptions });
        comp = wrapper.vm;
        comp.alarmPriority = alarmPrioritySample;
        alarmPriorityServiceStub.update.mockResolvedValue(alarmPrioritySample);

        // WHEN
        comp.save();
        await comp.$nextTick();

        // THEN
        expect(alarmPriorityServiceStub.update).toHaveBeenCalledWith(alarmPrioritySample);
        expect(comp.isSaving).toEqual(false);
      });

      it('Should call create service on save for new entity', async () => {
        // GIVEN
        const entity = {};
        alarmPriorityServiceStub.create.mockResolvedValue(entity);
        const wrapper = shallowMount(AlarmPriorityUpdate, { global: mountOptions });
        comp = wrapper.vm;
        comp.alarmPriority = entity;

        // WHEN
        comp.save();
        await comp.$nextTick();

        // THEN
        expect(alarmPriorityServiceStub.create).toHaveBeenCalledWith(entity);
        expect(comp.isSaving).toEqual(false);
      });
    });

    describe('Before route enter', () => {
      it('Should retrieve data', async () => {
        // GIVEN
        alarmPriorityServiceStub.find.mockResolvedValue(alarmPrioritySample);
        alarmPriorityServiceStub.retrieve.mockResolvedValue([alarmPrioritySample]);

        // WHEN
        route = {
          params: {
            alarmPriorityId: `${alarmPrioritySample.id}`,
          },
        };
        const wrapper = shallowMount(AlarmPriorityUpdate, { global: mountOptions });
        comp = wrapper.vm;
        await comp.$nextTick();

        // THEN
        expect(comp.alarmPriority).toMatchObject(alarmPrioritySample);
      });
    });

    describe('Previous state', () => {
      it('Should go previous state', async () => {
        alarmPriorityServiceStub.find.mockResolvedValue(alarmPrioritySample);
        const wrapper = shallowMount(AlarmPriorityUpdate, { global: mountOptions });
        comp = wrapper.vm;
        await comp.$nextTick();

        comp.previousState();
        await comp.$nextTick();

        expect(routerGoMock).toHaveBeenCalledWith(-1);
      });
    });
  });
});
