import { afterEach, beforeEach, describe, expect, it, vi } from 'vitest';
import { type RouteLocation } from 'vue-router';

import { type MountingOptions, shallowMount } from '@vue/test-utils';
import dayjs from 'dayjs';

import AlertService from '@/shared/alert/alert.service';
import { DATE_TIME_LONG_FORMAT } from '@/shared/composables/date-format';

import WorkPermitRiskAnalysisUpdate from './work-permit-risk-analysis-update.vue';

type WorkPermitRiskAnalysisUpdateComponentType = InstanceType<typeof WorkPermitRiskAnalysisUpdate>;

let route: Partial<RouteLocation>;
const routerGoMock = vi.fn();

vi.mock('vue-router', () => ({
  useRoute: () => route,
  useRouter: () => ({ go: routerGoMock }),
}));

const workPermitRiskAnalysisSample = { id: 123 };

describe('Component Tests', () => {
  let mountOptions: MountingOptions<WorkPermitRiskAnalysisUpdateComponentType>['global'];
  let alertService: AlertService;

  describe('WorkPermitRiskAnalysis Management Update Component', () => {
    let comp: WorkPermitRiskAnalysisUpdateComponentType;
    let workPermitRiskAnalysisServiceStub: any;

    beforeEach(() => {
      route = {};
      workPermitRiskAnalysisServiceStub = {
        retrieve: vi.fn(),
        find: vi.fn(),
        update: vi.fn(),
        create: vi.fn(),
      };
      workPermitRiskAnalysisServiceStub.retrieve.mockResolvedValueOnce([]);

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
          workPermitRiskAnalysisService: () => workPermitRiskAnalysisServiceStub,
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
        const wrapper = shallowMount(WorkPermitRiskAnalysisUpdate, { global: mountOptions });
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
        const wrapper = shallowMount(WorkPermitRiskAnalysisUpdate, { global: mountOptions });
        comp = wrapper.vm;
        comp.workPermitRiskAnalysis = workPermitRiskAnalysisSample;
        workPermitRiskAnalysisServiceStub.update.mockResolvedValue(workPermitRiskAnalysisSample);

        // WHEN
        comp.save();
        await comp.$nextTick();

        // THEN
        expect(workPermitRiskAnalysisServiceStub.update).toHaveBeenCalledWith(workPermitRiskAnalysisSample);
        expect(comp.isSaving).toEqual(false);
      });

      it('Should call create service on save for new entity', async () => {
        // GIVEN
        const entity = {};
        workPermitRiskAnalysisServiceStub.create.mockResolvedValue(entity);
        const wrapper = shallowMount(WorkPermitRiskAnalysisUpdate, { global: mountOptions });
        comp = wrapper.vm;
        comp.workPermitRiskAnalysis = entity;

        // WHEN
        comp.save();
        await comp.$nextTick();

        // THEN
        expect(workPermitRiskAnalysisServiceStub.create).toHaveBeenCalledWith(entity);
        expect(comp.isSaving).toEqual(false);
      });
    });

    describe('Before route enter', () => {
      it('Should retrieve data', async () => {
        // GIVEN
        workPermitRiskAnalysisServiceStub.find.mockResolvedValue(workPermitRiskAnalysisSample);
        workPermitRiskAnalysisServiceStub.retrieve.mockResolvedValue([workPermitRiskAnalysisSample]);

        // WHEN
        route = {
          params: {
            workPermitRiskAnalysisId: `${workPermitRiskAnalysisSample.id}`,
          },
        };
        const wrapper = shallowMount(WorkPermitRiskAnalysisUpdate, { global: mountOptions });
        comp = wrapper.vm;
        await comp.$nextTick();

        // THEN
        expect(comp.workPermitRiskAnalysis).toMatchObject(workPermitRiskAnalysisSample);
      });
    });

    describe('Previous state', () => {
      it('Should go previous state', async () => {
        workPermitRiskAnalysisServiceStub.find.mockResolvedValue(workPermitRiskAnalysisSample);
        const wrapper = shallowMount(WorkPermitRiskAnalysisUpdate, { global: mountOptions });
        comp = wrapper.vm;
        await comp.$nextTick();

        comp.previousState();
        await comp.$nextTick();

        expect(routerGoMock).toHaveBeenCalledWith(-1);
      });
    });
  });
});
