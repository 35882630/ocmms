import { afterEach, beforeEach, describe, expect, it, vi } from 'vitest';
import { type RouteLocation } from 'vue-router';

import { type MountingOptions, shallowMount } from '@vue/test-utils';
import dayjs from 'dayjs';

import AlertService from '@/shared/alert/alert.service';
import { DATE_TIME_LONG_FORMAT } from '@/shared/composables/date-format';

import QualityIssueUpdate from './quality-issue-update.vue';

type QualityIssueUpdateComponentType = InstanceType<typeof QualityIssueUpdate>;

let route: Partial<RouteLocation>;
const routerGoMock = vi.fn();

vi.mock('vue-router', () => ({
  useRoute: () => route,
  useRouter: () => ({ go: routerGoMock }),
}));

const qualityIssueSample = { id: 123 };

describe('Component Tests', () => {
  let mountOptions: MountingOptions<QualityIssueUpdateComponentType>['global'];
  let alertService: AlertService;

  describe('QualityIssue Management Update Component', () => {
    let comp: QualityIssueUpdateComponentType;
    let qualityIssueServiceStub: any;

    beforeEach(() => {
      route = {};
      qualityIssueServiceStub = {
        retrieve: vi.fn(),
        find: vi.fn(),
        update: vi.fn(),
        create: vi.fn(),
      };
      qualityIssueServiceStub.retrieve.mockResolvedValueOnce([]);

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
          qualityIssueService: () => qualityIssueServiceStub,
          unitOfMeasureService: () => ({
            retrieve: vi.fn().mockResolvedValue({}),
          }),
          dashboardSubTopicService: () => ({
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
        const wrapper = shallowMount(QualityIssueUpdate, { global: mountOptions });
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
        const wrapper = shallowMount(QualityIssueUpdate, { global: mountOptions });
        comp = wrapper.vm;
        comp.qualityIssue = qualityIssueSample;
        qualityIssueServiceStub.update.mockResolvedValue(qualityIssueSample);

        // WHEN
        comp.save();
        await comp.$nextTick();

        // THEN
        expect(qualityIssueServiceStub.update).toHaveBeenCalledWith(qualityIssueSample);
        expect(comp.isSaving).toEqual(false);
      });

      it('Should call create service on save for new entity', async () => {
        // GIVEN
        const entity = {};
        qualityIssueServiceStub.create.mockResolvedValue(entity);
        const wrapper = shallowMount(QualityIssueUpdate, { global: mountOptions });
        comp = wrapper.vm;
        comp.qualityIssue = entity;

        // WHEN
        comp.save();
        await comp.$nextTick();

        // THEN
        expect(qualityIssueServiceStub.create).toHaveBeenCalledWith(entity);
        expect(comp.isSaving).toEqual(false);
      });
    });

    describe('Before route enter', () => {
      it('Should retrieve data', async () => {
        // GIVEN
        qualityIssueServiceStub.find.mockResolvedValue(qualityIssueSample);
        qualityIssueServiceStub.retrieve.mockResolvedValue([qualityIssueSample]);

        // WHEN
        route = {
          params: {
            qualityIssueId: `${qualityIssueSample.id}`,
          },
        };
        const wrapper = shallowMount(QualityIssueUpdate, { global: mountOptions });
        comp = wrapper.vm;
        await comp.$nextTick();

        // THEN
        expect(comp.qualityIssue).toMatchObject(qualityIssueSample);
      });
    });

    describe('Previous state', () => {
      it('Should go previous state', async () => {
        qualityIssueServiceStub.find.mockResolvedValue(qualityIssueSample);
        const wrapper = shallowMount(QualityIssueUpdate, { global: mountOptions });
        comp = wrapper.vm;
        await comp.$nextTick();

        comp.previousState();
        await comp.$nextTick();

        expect(routerGoMock).toHaveBeenCalledWith(-1);
      });
    });
  });
});
