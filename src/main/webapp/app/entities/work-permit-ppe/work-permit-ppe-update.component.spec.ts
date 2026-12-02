import { afterEach, beforeEach, describe, expect, it, vi } from 'vitest';
import { type RouteLocation } from 'vue-router';

import { type MountingOptions, shallowMount } from '@vue/test-utils';
import dayjs from 'dayjs';

import AlertService from '@/shared/alert/alert.service';
import { DATE_TIME_LONG_FORMAT } from '@/shared/composables/date-format';

import WorkPermitPpeUpdate from './work-permit-ppe-update.vue';

type WorkPermitPpeUpdateComponentType = InstanceType<typeof WorkPermitPpeUpdate>;

let route: Partial<RouteLocation>;
const routerGoMock = vi.fn();

vi.mock('vue-router', () => ({
  useRoute: () => route,
  useRouter: () => ({ go: routerGoMock }),
}));

const workPermitPpeSample = { id: 123 };

describe('Component Tests', () => {
  let mountOptions: MountingOptions<WorkPermitPpeUpdateComponentType>['global'];
  let alertService: AlertService;

  describe('WorkPermitPpe Management Update Component', () => {
    let comp: WorkPermitPpeUpdateComponentType;
    let workPermitPpeServiceStub: any;

    beforeEach(() => {
      route = {};
      workPermitPpeServiceStub = {
        retrieve: vi.fn(),
        find: vi.fn(),
        update: vi.fn(),
        create: vi.fn(),
      };
      workPermitPpeServiceStub.retrieve.mockResolvedValueOnce([]);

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
          workPermitPpeService: () => workPermitPpeServiceStub,
          workPermitService: () => ({
            retrieve: vi.fn().mockResolvedValue({}),
          }),
          ppeTypeService: () => ({
            retrieve: vi.fn().mockResolvedValue({}),
          }),
          organizationMemberService: () => ({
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
        const wrapper = shallowMount(WorkPermitPpeUpdate, { global: mountOptions });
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
        const wrapper = shallowMount(WorkPermitPpeUpdate, { global: mountOptions });
        comp = wrapper.vm;
        comp.workPermitPpe = workPermitPpeSample;
        workPermitPpeServiceStub.update.mockResolvedValue(workPermitPpeSample);

        // WHEN
        comp.save();
        await comp.$nextTick();

        // THEN
        expect(workPermitPpeServiceStub.update).toHaveBeenCalledWith(workPermitPpeSample);
        expect(comp.isSaving).toEqual(false);
      });

      it('Should call create service on save for new entity', async () => {
        // GIVEN
        const entity = {};
        workPermitPpeServiceStub.create.mockResolvedValue(entity);
        const wrapper = shallowMount(WorkPermitPpeUpdate, { global: mountOptions });
        comp = wrapper.vm;
        comp.workPermitPpe = entity;

        // WHEN
        comp.save();
        await comp.$nextTick();

        // THEN
        expect(workPermitPpeServiceStub.create).toHaveBeenCalledWith(entity);
        expect(comp.isSaving).toEqual(false);
      });
    });

    describe('Before route enter', () => {
      it('Should retrieve data', async () => {
        // GIVEN
        workPermitPpeServiceStub.find.mockResolvedValue(workPermitPpeSample);
        workPermitPpeServiceStub.retrieve.mockResolvedValue([workPermitPpeSample]);

        // WHEN
        route = {
          params: {
            workPermitPpeId: `${workPermitPpeSample.id}`,
          },
        };
        const wrapper = shallowMount(WorkPermitPpeUpdate, { global: mountOptions });
        comp = wrapper.vm;
        await comp.$nextTick();

        // THEN
        expect(comp.workPermitPpe).toMatchObject(workPermitPpeSample);
      });
    });

    describe('Previous state', () => {
      it('Should go previous state', async () => {
        workPermitPpeServiceStub.find.mockResolvedValue(workPermitPpeSample);
        const wrapper = shallowMount(WorkPermitPpeUpdate, { global: mountOptions });
        comp = wrapper.vm;
        await comp.$nextTick();

        comp.previousState();
        await comp.$nextTick();

        expect(routerGoMock).toHaveBeenCalledWith(-1);
      });
    });
  });
});
