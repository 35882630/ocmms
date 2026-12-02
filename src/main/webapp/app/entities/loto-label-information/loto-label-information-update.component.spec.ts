import { afterEach, beforeEach, describe, expect, it, vi } from 'vitest';
import { type RouteLocation } from 'vue-router';

import { type MountingOptions, shallowMount } from '@vue/test-utils';
import dayjs from 'dayjs';

import AlertService from '@/shared/alert/alert.service';
import { DATE_TIME_LONG_FORMAT } from '@/shared/composables/date-format';

import LotoLabelInformationUpdate from './loto-label-information-update.vue';

type LotoLabelInformationUpdateComponentType = InstanceType<typeof LotoLabelInformationUpdate>;

let route: Partial<RouteLocation>;
const routerGoMock = vi.fn();

vi.mock('vue-router', () => ({
  useRoute: () => route,
  useRouter: () => ({ go: routerGoMock }),
}));

const lotoLabelInformationSample = { id: 123 };

describe('Component Tests', () => {
  let mountOptions: MountingOptions<LotoLabelInformationUpdateComponentType>['global'];
  let alertService: AlertService;

  describe('LotoLabelInformation Management Update Component', () => {
    let comp: LotoLabelInformationUpdateComponentType;
    let lotoLabelInformationServiceStub: any;

    beforeEach(() => {
      route = {};
      lotoLabelInformationServiceStub = {
        retrieve: vi.fn(),
        find: vi.fn(),
        update: vi.fn(),
        create: vi.fn(),
      };
      lotoLabelInformationServiceStub.retrieve.mockResolvedValueOnce([]);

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
          lotoLabelInformationService: () => lotoLabelInformationServiceStub,
          organizationMemberService: () => ({
            retrieve: vi.fn().mockResolvedValue({}),
          }),
          lotoGeneralInformationService: () => ({
            retrieve: vi.fn().mockResolvedValue({}),
          }),
          lotoHazardousPointService: () => ({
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
        const wrapper = shallowMount(LotoLabelInformationUpdate, { global: mountOptions });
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
        const wrapper = shallowMount(LotoLabelInformationUpdate, { global: mountOptions });
        comp = wrapper.vm;
        comp.lotoLabelInformation = lotoLabelInformationSample;
        lotoLabelInformationServiceStub.update.mockResolvedValue(lotoLabelInformationSample);

        // WHEN
        comp.save();
        await comp.$nextTick();

        // THEN
        expect(lotoLabelInformationServiceStub.update).toHaveBeenCalledWith(lotoLabelInformationSample);
        expect(comp.isSaving).toEqual(false);
      });

      it('Should call create service on save for new entity', async () => {
        // GIVEN
        const entity = {};
        lotoLabelInformationServiceStub.create.mockResolvedValue(entity);
        const wrapper = shallowMount(LotoLabelInformationUpdate, { global: mountOptions });
        comp = wrapper.vm;
        comp.lotoLabelInformation = entity;

        // WHEN
        comp.save();
        await comp.$nextTick();

        // THEN
        expect(lotoLabelInformationServiceStub.create).toHaveBeenCalledWith(entity);
        expect(comp.isSaving).toEqual(false);
      });
    });

    describe('Before route enter', () => {
      it('Should retrieve data', async () => {
        // GIVEN
        lotoLabelInformationServiceStub.find.mockResolvedValue(lotoLabelInformationSample);
        lotoLabelInformationServiceStub.retrieve.mockResolvedValue([lotoLabelInformationSample]);

        // WHEN
        route = {
          params: {
            lotoLabelInformationId: `${lotoLabelInformationSample.id}`,
          },
        };
        const wrapper = shallowMount(LotoLabelInformationUpdate, { global: mountOptions });
        comp = wrapper.vm;
        await comp.$nextTick();

        // THEN
        expect(comp.lotoLabelInformation).toMatchObject(lotoLabelInformationSample);
      });
    });

    describe('Previous state', () => {
      it('Should go previous state', async () => {
        lotoLabelInformationServiceStub.find.mockResolvedValue(lotoLabelInformationSample);
        const wrapper = shallowMount(LotoLabelInformationUpdate, { global: mountOptions });
        comp = wrapper.vm;
        await comp.$nextTick();

        comp.previousState();
        await comp.$nextTick();

        expect(routerGoMock).toHaveBeenCalledWith(-1);
      });
    });
  });
});
