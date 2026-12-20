import { afterEach, beforeEach, describe, expect, it, vi } from 'vitest';
import { type RouteLocation } from 'vue-router';

import { type MountingOptions, shallowMount } from '@vue/test-utils';
import dayjs from 'dayjs';

import AlertService from '@/shared/alert/alert.service';
import { DATE_TIME_LONG_FORMAT } from '@/shared/composables/date-format';

import ConfinedSpacePermitUpdate from './confined-space-permit-update.vue';

type ConfinedSpacePermitUpdateComponentType = InstanceType<typeof ConfinedSpacePermitUpdate>;

let route: Partial<RouteLocation>;
const routerGoMock = vi.fn();

vi.mock('vue-router', () => ({
  useRoute: () => route,
  useRouter: () => ({ go: routerGoMock }),
}));

const confinedSpacePermitSample = { id: 123 };

describe('Component Tests', () => {
  let mountOptions: MountingOptions<ConfinedSpacePermitUpdateComponentType>['global'];
  let alertService: AlertService;

  describe('ConfinedSpacePermit Management Update Component', () => {
    let comp: ConfinedSpacePermitUpdateComponentType;
    let confinedSpacePermitServiceStub: any;

    beforeEach(() => {
      route = {};
      confinedSpacePermitServiceStub = {
        retrieve: vi.fn(),
        find: vi.fn(),
        update: vi.fn(),
        create: vi.fn(),
      };
      confinedSpacePermitServiceStub.retrieve.mockResolvedValueOnce([]);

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
          confinedSpacePermitService: () => confinedSpacePermitServiceStub,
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
        const wrapper = shallowMount(ConfinedSpacePermitUpdate, { global: mountOptions });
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
        const wrapper = shallowMount(ConfinedSpacePermitUpdate, { global: mountOptions });
        comp = wrapper.vm;
        comp.confinedSpacePermit = confinedSpacePermitSample;
        confinedSpacePermitServiceStub.update.mockResolvedValue(confinedSpacePermitSample);

        // WHEN
        comp.save();
        await comp.$nextTick();

        // THEN
        expect(confinedSpacePermitServiceStub.update).toHaveBeenCalledWith(confinedSpacePermitSample);
        expect(comp.isSaving).toEqual(false);
      });

      it('Should call create service on save for new entity', async () => {
        // GIVEN
        const entity = {};
        confinedSpacePermitServiceStub.create.mockResolvedValue(entity);
        const wrapper = shallowMount(ConfinedSpacePermitUpdate, { global: mountOptions });
        comp = wrapper.vm;
        comp.confinedSpacePermit = entity;

        // WHEN
        comp.save();
        await comp.$nextTick();

        // THEN
        expect(confinedSpacePermitServiceStub.create).toHaveBeenCalledWith(entity);
        expect(comp.isSaving).toEqual(false);
      });
    });

    describe('Before route enter', () => {
      it('Should retrieve data', async () => {
        // GIVEN
        confinedSpacePermitServiceStub.find.mockResolvedValue(confinedSpacePermitSample);
        confinedSpacePermitServiceStub.retrieve.mockResolvedValue([confinedSpacePermitSample]);

        // WHEN
        route = {
          params: {
            confinedSpacePermitId: `${confinedSpacePermitSample.id}`,
          },
        };
        const wrapper = shallowMount(ConfinedSpacePermitUpdate, { global: mountOptions });
        comp = wrapper.vm;
        await comp.$nextTick();

        // THEN
        expect(comp.confinedSpacePermit).toMatchObject(confinedSpacePermitSample);
      });
    });

    describe('Previous state', () => {
      it('Should go previous state', async () => {
        confinedSpacePermitServiceStub.find.mockResolvedValue(confinedSpacePermitSample);
        const wrapper = shallowMount(ConfinedSpacePermitUpdate, { global: mountOptions });
        comp = wrapper.vm;
        await comp.$nextTick();

        comp.previousState();
        await comp.$nextTick();

        expect(routerGoMock).toHaveBeenCalledWith(-1);
      });
    });
  });
});
