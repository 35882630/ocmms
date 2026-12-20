import { afterEach, beforeEach, describe, expect, it, vi } from 'vitest';
import { type RouteLocation } from 'vue-router';

import { type MountingOptions, shallowMount } from '@vue/test-utils';
import dayjs from 'dayjs';

import AlertService from '@/shared/alert/alert.service';
import { DATE_TIME_LONG_FORMAT } from '@/shared/composables/date-format';

import ReportTemplateUpdate from './report-template-update.vue';

type ReportTemplateUpdateComponentType = InstanceType<typeof ReportTemplateUpdate>;

let route: Partial<RouteLocation>;
const routerGoMock = vi.fn();

vi.mock('vue-router', () => ({
  useRoute: () => route,
  useRouter: () => ({ go: routerGoMock }),
}));

const reportTemplateSample = { id: 123 };

describe('Component Tests', () => {
  let mountOptions: MountingOptions<ReportTemplateUpdateComponentType>['global'];
  let alertService: AlertService;

  describe('ReportTemplate Management Update Component', () => {
    let comp: ReportTemplateUpdateComponentType;
    let reportTemplateServiceStub: any;

    beforeEach(() => {
      route = {};
      reportTemplateServiceStub = {
        retrieve: vi.fn(),
        find: vi.fn(),
        update: vi.fn(),
        create: vi.fn(),
      };
      reportTemplateServiceStub.retrieve.mockResolvedValueOnce([]);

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
          reportTemplateService: () => reportTemplateServiceStub,
          mailTemplateService: () => ({
            retrieve: vi.fn().mockResolvedValue({}),
          }),
          reportDefineService: () => ({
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
        const wrapper = shallowMount(ReportTemplateUpdate, { global: mountOptions });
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
        const wrapper = shallowMount(ReportTemplateUpdate, { global: mountOptions });
        comp = wrapper.vm;
        comp.reportTemplate = reportTemplateSample;
        reportTemplateServiceStub.update.mockResolvedValue(reportTemplateSample);

        // WHEN
        comp.save();
        await comp.$nextTick();

        // THEN
        expect(reportTemplateServiceStub.update).toHaveBeenCalledWith(reportTemplateSample);
        expect(comp.isSaving).toEqual(false);
      });

      it('Should call create service on save for new entity', async () => {
        // GIVEN
        const entity = {};
        reportTemplateServiceStub.create.mockResolvedValue(entity);
        const wrapper = shallowMount(ReportTemplateUpdate, { global: mountOptions });
        comp = wrapper.vm;
        comp.reportTemplate = entity;

        // WHEN
        comp.save();
        await comp.$nextTick();

        // THEN
        expect(reportTemplateServiceStub.create).toHaveBeenCalledWith(entity);
        expect(comp.isSaving).toEqual(false);
      });
    });

    describe('Before route enter', () => {
      it('Should retrieve data', async () => {
        // GIVEN
        reportTemplateServiceStub.find.mockResolvedValue(reportTemplateSample);
        reportTemplateServiceStub.retrieve.mockResolvedValue([reportTemplateSample]);

        // WHEN
        route = {
          params: {
            reportTemplateId: `${reportTemplateSample.id}`,
          },
        };
        const wrapper = shallowMount(ReportTemplateUpdate, { global: mountOptions });
        comp = wrapper.vm;
        await comp.$nextTick();

        // THEN
        expect(comp.reportTemplate).toMatchObject(reportTemplateSample);
      });
    });

    describe('Previous state', () => {
      it('Should go previous state', async () => {
        reportTemplateServiceStub.find.mockResolvedValue(reportTemplateSample);
        const wrapper = shallowMount(ReportTemplateUpdate, { global: mountOptions });
        comp = wrapper.vm;
        await comp.$nextTick();

        comp.previousState();
        await comp.$nextTick();

        expect(routerGoMock).toHaveBeenCalledWith(-1);
      });
    });
  });
});
