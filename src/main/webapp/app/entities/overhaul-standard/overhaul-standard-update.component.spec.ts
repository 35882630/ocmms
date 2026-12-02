import { afterEach, beforeEach, describe, expect, it, vi } from 'vitest';
import { type RouteLocation } from 'vue-router';

import { type MountingOptions, shallowMount } from '@vue/test-utils';
import dayjs from 'dayjs';

import AlertService from '@/shared/alert/alert.service';
import { DATE_TIME_LONG_FORMAT } from '@/shared/composables/date-format';

import OverhaulStandardUpdate from './overhaul-standard-update.vue';

type OverhaulStandardUpdateComponentType = InstanceType<typeof OverhaulStandardUpdate>;

let route: Partial<RouteLocation>;
const routerGoMock = vi.fn();

vi.mock('vue-router', () => ({
  useRoute: () => route,
  useRouter: () => ({ go: routerGoMock }),
}));

const overhaulStandardSample = { id: 123 };

describe('Component Tests', () => {
  let mountOptions: MountingOptions<OverhaulStandardUpdateComponentType>['global'];
  let alertService: AlertService;

  describe('OverhaulStandard Management Update Component', () => {
    let comp: OverhaulStandardUpdateComponentType;
    let overhaulStandardServiceStub: any;

    beforeEach(() => {
      route = {};
      overhaulStandardServiceStub = {
        retrieve: vi.fn(),
        find: vi.fn(),
        update: vi.fn(),
        create: vi.fn(),
      };
      overhaulStandardServiceStub.retrieve.mockResolvedValueOnce([]);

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
          overhaulStandardService: () => overhaulStandardServiceStub,
        },
      };
    });

    afterEach(() => {
      vi.resetAllMocks();
    });

    describe('load', () => {
      beforeEach(() => {
        const wrapper = shallowMount(OverhaulStandardUpdate, { global: mountOptions });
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
        const wrapper = shallowMount(OverhaulStandardUpdate, { global: mountOptions });
        comp = wrapper.vm;
        comp.overhaulStandard = overhaulStandardSample;
        overhaulStandardServiceStub.update.mockResolvedValue(overhaulStandardSample);

        // WHEN
        comp.save();
        await comp.$nextTick();

        // THEN
        expect(overhaulStandardServiceStub.update).toHaveBeenCalledWith(overhaulStandardSample);
        expect(comp.isSaving).toEqual(false);
      });

      it('Should call create service on save for new entity', async () => {
        // GIVEN
        const entity = {};
        overhaulStandardServiceStub.create.mockResolvedValue(entity);
        const wrapper = shallowMount(OverhaulStandardUpdate, { global: mountOptions });
        comp = wrapper.vm;
        comp.overhaulStandard = entity;

        // WHEN
        comp.save();
        await comp.$nextTick();

        // THEN
        expect(overhaulStandardServiceStub.create).toHaveBeenCalledWith(entity);
        expect(comp.isSaving).toEqual(false);
      });
    });

    describe('Before route enter', () => {
      it('Should retrieve data', async () => {
        // GIVEN
        overhaulStandardServiceStub.find.mockResolvedValue(overhaulStandardSample);
        overhaulStandardServiceStub.retrieve.mockResolvedValue([overhaulStandardSample]);

        // WHEN
        route = {
          params: {
            overhaulStandardId: `${overhaulStandardSample.id}`,
          },
        };
        const wrapper = shallowMount(OverhaulStandardUpdate, { global: mountOptions });
        comp = wrapper.vm;
        await comp.$nextTick();

        // THEN
        expect(comp.overhaulStandard).toMatchObject(overhaulStandardSample);
      });
    });

    describe('Previous state', () => {
      it('Should go previous state', async () => {
        overhaulStandardServiceStub.find.mockResolvedValue(overhaulStandardSample);
        const wrapper = shallowMount(OverhaulStandardUpdate, { global: mountOptions });
        comp = wrapper.vm;
        await comp.$nextTick();

        comp.previousState();
        await comp.$nextTick();

        expect(routerGoMock).toHaveBeenCalledWith(-1);
      });
    });
  });
});
