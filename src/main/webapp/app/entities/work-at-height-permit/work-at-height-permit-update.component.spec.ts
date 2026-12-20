import { afterEach, beforeEach, describe, expect, it, vi } from 'vitest';
import { type RouteLocation } from 'vue-router';

import { type MountingOptions, shallowMount } from '@vue/test-utils';
import dayjs from 'dayjs';

import AlertService from '@/shared/alert/alert.service';
import { DATE_TIME_LONG_FORMAT } from '@/shared/composables/date-format';

import WorkAtHeightPermitUpdate from './work-at-height-permit-update.vue';

type WorkAtHeightPermitUpdateComponentType = InstanceType<typeof WorkAtHeightPermitUpdate>;

let route: Partial<RouteLocation>;
const routerGoMock = vi.fn();

vi.mock('vue-router', () => ({
  useRoute: () => route,
  useRouter: () => ({ go: routerGoMock }),
}));

const workAtHeightPermitSample = { id: 123 };

describe('Component Tests', () => {
  let mountOptions: MountingOptions<WorkAtHeightPermitUpdateComponentType>['global'];
  let alertService: AlertService;

  describe('WorkAtHeightPermit Management Update Component', () => {
    let comp: WorkAtHeightPermitUpdateComponentType;
    let workAtHeightPermitServiceStub: any;

    beforeEach(() => {
      route = {};
      workAtHeightPermitServiceStub = {
        retrieve: vi.fn(),
        find: vi.fn(),
        update: vi.fn(),
        create: vi.fn(),
      };
      workAtHeightPermitServiceStub.retrieve.mockResolvedValueOnce([]);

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
          workAtHeightPermitService: () => workAtHeightPermitServiceStub,
          workPermitService: () => ({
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
        const wrapper = shallowMount(WorkAtHeightPermitUpdate, { global: mountOptions });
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
        const wrapper = shallowMount(WorkAtHeightPermitUpdate, { global: mountOptions });
        comp = wrapper.vm;
        comp.workAtHeightPermit = workAtHeightPermitSample;
        workAtHeightPermitServiceStub.update.mockResolvedValue(workAtHeightPermitSample);

        // WHEN
        comp.save();
        await comp.$nextTick();

        // THEN
        expect(workAtHeightPermitServiceStub.update).toHaveBeenCalledWith(workAtHeightPermitSample);
        expect(comp.isSaving).toEqual(false);
      });

      it('Should call create service on save for new entity', async () => {
        // GIVEN
        const entity = {};
        workAtHeightPermitServiceStub.create.mockResolvedValue(entity);
        const wrapper = shallowMount(WorkAtHeightPermitUpdate, { global: mountOptions });
        comp = wrapper.vm;
        comp.workAtHeightPermit = entity;

        // WHEN
        comp.save();
        await comp.$nextTick();

        // THEN
        expect(workAtHeightPermitServiceStub.create).toHaveBeenCalledWith(entity);
        expect(comp.isSaving).toEqual(false);
      });
    });

    describe('Before route enter', () => {
      it('Should retrieve data', async () => {
        // GIVEN
        workAtHeightPermitServiceStub.find.mockResolvedValue(workAtHeightPermitSample);
        workAtHeightPermitServiceStub.retrieve.mockResolvedValue([workAtHeightPermitSample]);

        // WHEN
        route = {
          params: {
            workAtHeightPermitId: `${workAtHeightPermitSample.id}`,
          },
        };
        const wrapper = shallowMount(WorkAtHeightPermitUpdate, { global: mountOptions });
        comp = wrapper.vm;
        await comp.$nextTick();

        // THEN
        expect(comp.workAtHeightPermit).toMatchObject(workAtHeightPermitSample);
      });
    });

    describe('Previous state', () => {
      it('Should go previous state', async () => {
        workAtHeightPermitServiceStub.find.mockResolvedValue(workAtHeightPermitSample);
        const wrapper = shallowMount(WorkAtHeightPermitUpdate, { global: mountOptions });
        comp = wrapper.vm;
        await comp.$nextTick();

        comp.previousState();
        await comp.$nextTick();

        expect(routerGoMock).toHaveBeenCalledWith(-1);
      });
    });
  });
});
