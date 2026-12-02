import { afterEach, beforeEach, describe, expect, it, vi } from 'vitest';
import { type RouteLocation } from 'vue-router';

import { type MountingOptions, shallowMount } from '@vue/test-utils';
import dayjs from 'dayjs';

import AlertService from '@/shared/alert/alert.service';
import { DATE_TIME_LONG_FORMAT } from '@/shared/composables/date-format';

import WorkHourSummaryUpdate from './work-hour-summary-update.vue';

type WorkHourSummaryUpdateComponentType = InstanceType<typeof WorkHourSummaryUpdate>;

let route: Partial<RouteLocation>;
const routerGoMock = vi.fn();

vi.mock('vue-router', () => ({
  useRoute: () => route,
  useRouter: () => ({ go: routerGoMock }),
}));

const workHourSummarySample = { id: 123 };

describe('Component Tests', () => {
  let mountOptions: MountingOptions<WorkHourSummaryUpdateComponentType>['global'];
  let alertService: AlertService;

  describe('WorkHourSummary Management Update Component', () => {
    let comp: WorkHourSummaryUpdateComponentType;
    let workHourSummaryServiceStub: any;

    beforeEach(() => {
      route = {};
      workHourSummaryServiceStub = {
        retrieve: vi.fn(),
        find: vi.fn(),
        update: vi.fn(),
        create: vi.fn(),
      };
      workHourSummaryServiceStub.retrieve.mockResolvedValueOnce([]);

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
          workHourSummaryService: () => workHourSummaryServiceStub,
          organizationMemberService: () => ({
            retrieve: vi.fn().mockResolvedValue({}),
          }),
          plantSectionService: () => ({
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
        const wrapper = shallowMount(WorkHourSummaryUpdate, { global: mountOptions });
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
        const wrapper = shallowMount(WorkHourSummaryUpdate, { global: mountOptions });
        comp = wrapper.vm;
        comp.workHourSummary = workHourSummarySample;
        workHourSummaryServiceStub.update.mockResolvedValue(workHourSummarySample);

        // WHEN
        comp.save();
        await comp.$nextTick();

        // THEN
        expect(workHourSummaryServiceStub.update).toHaveBeenCalledWith(workHourSummarySample);
        expect(comp.isSaving).toEqual(false);
      });

      it('Should call create service on save for new entity', async () => {
        // GIVEN
        const entity = {};
        workHourSummaryServiceStub.create.mockResolvedValue(entity);
        const wrapper = shallowMount(WorkHourSummaryUpdate, { global: mountOptions });
        comp = wrapper.vm;
        comp.workHourSummary = entity;

        // WHEN
        comp.save();
        await comp.$nextTick();

        // THEN
        expect(workHourSummaryServiceStub.create).toHaveBeenCalledWith(entity);
        expect(comp.isSaving).toEqual(false);
      });
    });

    describe('Before route enter', () => {
      it('Should retrieve data', async () => {
        // GIVEN
        workHourSummaryServiceStub.find.mockResolvedValue(workHourSummarySample);
        workHourSummaryServiceStub.retrieve.mockResolvedValue([workHourSummarySample]);

        // WHEN
        route = {
          params: {
            workHourSummaryId: `${workHourSummarySample.id}`,
          },
        };
        const wrapper = shallowMount(WorkHourSummaryUpdate, { global: mountOptions });
        comp = wrapper.vm;
        await comp.$nextTick();

        // THEN
        expect(comp.workHourSummary).toMatchObject(workHourSummarySample);
      });
    });

    describe('Previous state', () => {
      it('Should go previous state', async () => {
        workHourSummaryServiceStub.find.mockResolvedValue(workHourSummarySample);
        const wrapper = shallowMount(WorkHourSummaryUpdate, { global: mountOptions });
        comp = wrapper.vm;
        await comp.$nextTick();

        comp.previousState();
        await comp.$nextTick();

        expect(routerGoMock).toHaveBeenCalledWith(-1);
      });
    });
  });
});
