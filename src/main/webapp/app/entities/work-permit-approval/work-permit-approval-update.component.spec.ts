import { afterEach, beforeEach, describe, expect, it, vi } from 'vitest';
import { type RouteLocation } from 'vue-router';

import { type MountingOptions, shallowMount } from '@vue/test-utils';
import dayjs from 'dayjs';

import AlertService from '@/shared/alert/alert.service';
import { DATE_TIME_LONG_FORMAT } from '@/shared/composables/date-format';

import WorkPermitApprovalUpdate from './work-permit-approval-update.vue';

type WorkPermitApprovalUpdateComponentType = InstanceType<typeof WorkPermitApprovalUpdate>;

let route: Partial<RouteLocation>;
const routerGoMock = vi.fn();

vi.mock('vue-router', () => ({
  useRoute: () => route,
  useRouter: () => ({ go: routerGoMock }),
}));

const workPermitApprovalSample = { id: 123 };

describe('Component Tests', () => {
  let mountOptions: MountingOptions<WorkPermitApprovalUpdateComponentType>['global'];
  let alertService: AlertService;

  describe('WorkPermitApproval Management Update Component', () => {
    let comp: WorkPermitApprovalUpdateComponentType;
    let workPermitApprovalServiceStub: any;

    beforeEach(() => {
      route = {};
      workPermitApprovalServiceStub = {
        retrieve: vi.fn(),
        find: vi.fn(),
        update: vi.fn(),
        create: vi.fn(),
      };
      workPermitApprovalServiceStub.retrieve.mockResolvedValueOnce([]);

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
          workPermitApprovalService: () => workPermitApprovalServiceStub,
          workPermitService: () => ({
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
        const wrapper = shallowMount(WorkPermitApprovalUpdate, { global: mountOptions });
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
        const wrapper = shallowMount(WorkPermitApprovalUpdate, { global: mountOptions });
        comp = wrapper.vm;
        comp.workPermitApproval = workPermitApprovalSample;
        workPermitApprovalServiceStub.update.mockResolvedValue(workPermitApprovalSample);

        // WHEN
        comp.save();
        await comp.$nextTick();

        // THEN
        expect(workPermitApprovalServiceStub.update).toHaveBeenCalledWith(workPermitApprovalSample);
        expect(comp.isSaving).toEqual(false);
      });

      it('Should call create service on save for new entity', async () => {
        // GIVEN
        const entity = {};
        workPermitApprovalServiceStub.create.mockResolvedValue(entity);
        const wrapper = shallowMount(WorkPermitApprovalUpdate, { global: mountOptions });
        comp = wrapper.vm;
        comp.workPermitApproval = entity;

        // WHEN
        comp.save();
        await comp.$nextTick();

        // THEN
        expect(workPermitApprovalServiceStub.create).toHaveBeenCalledWith(entity);
        expect(comp.isSaving).toEqual(false);
      });
    });

    describe('Before route enter', () => {
      it('Should retrieve data', async () => {
        // GIVEN
        workPermitApprovalServiceStub.find.mockResolvedValue(workPermitApprovalSample);
        workPermitApprovalServiceStub.retrieve.mockResolvedValue([workPermitApprovalSample]);

        // WHEN
        route = {
          params: {
            workPermitApprovalId: `${workPermitApprovalSample.id}`,
          },
        };
        const wrapper = shallowMount(WorkPermitApprovalUpdate, { global: mountOptions });
        comp = wrapper.vm;
        await comp.$nextTick();

        // THEN
        expect(comp.workPermitApproval).toMatchObject(workPermitApprovalSample);
      });
    });

    describe('Previous state', () => {
      it('Should go previous state', async () => {
        workPermitApprovalServiceStub.find.mockResolvedValue(workPermitApprovalSample);
        const wrapper = shallowMount(WorkPermitApprovalUpdate, { global: mountOptions });
        comp = wrapper.vm;
        await comp.$nextTick();

        comp.previousState();
        await comp.$nextTick();

        expect(routerGoMock).toHaveBeenCalledWith(-1);
      });
    });
  });
});
