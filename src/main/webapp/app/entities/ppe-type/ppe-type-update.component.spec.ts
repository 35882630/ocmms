import { afterEach, beforeEach, describe, expect, it, vi } from 'vitest';
import { type RouteLocation } from 'vue-router';

import { type MountingOptions, shallowMount } from '@vue/test-utils';
import dayjs from 'dayjs';

import AlertService from '@/shared/alert/alert.service';
import { DATE_TIME_LONG_FORMAT } from '@/shared/composables/date-format';

import PpeTypeUpdate from './ppe-type-update.vue';

type PpeTypeUpdateComponentType = InstanceType<typeof PpeTypeUpdate>;

let route: Partial<RouteLocation>;
const routerGoMock = vi.fn();

vi.mock('vue-router', () => ({
  useRoute: () => route,
  useRouter: () => ({ go: routerGoMock }),
}));

const ppeTypeSample = { id: 123 };

describe('Component Tests', () => {
  let mountOptions: MountingOptions<PpeTypeUpdateComponentType>['global'];
  let alertService: AlertService;

  describe('PpeType Management Update Component', () => {
    let comp: PpeTypeUpdateComponentType;
    let ppeTypeServiceStub: any;

    beforeEach(() => {
      route = {};
      ppeTypeServiceStub = {
        retrieve: vi.fn(),
        find: vi.fn(),
        update: vi.fn(),
        create: vi.fn(),
      };
      ppeTypeServiceStub.retrieve.mockResolvedValueOnce([]);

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
          ppeTypeService: () => ppeTypeServiceStub,
        },
      };
    });

    afterEach(() => {
      vi.resetAllMocks();
    });

    describe('load', () => {
      beforeEach(() => {
        const wrapper = shallowMount(PpeTypeUpdate, { global: mountOptions });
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
        const wrapper = shallowMount(PpeTypeUpdate, { global: mountOptions });
        comp = wrapper.vm;
        comp.ppeType = ppeTypeSample;
        ppeTypeServiceStub.update.mockResolvedValue(ppeTypeSample);

        // WHEN
        comp.save();
        await comp.$nextTick();

        // THEN
        expect(ppeTypeServiceStub.update).toHaveBeenCalledWith(ppeTypeSample);
        expect(comp.isSaving).toEqual(false);
      });

      it('Should call create service on save for new entity', async () => {
        // GIVEN
        const entity = {};
        ppeTypeServiceStub.create.mockResolvedValue(entity);
        const wrapper = shallowMount(PpeTypeUpdate, { global: mountOptions });
        comp = wrapper.vm;
        comp.ppeType = entity;

        // WHEN
        comp.save();
        await comp.$nextTick();

        // THEN
        expect(ppeTypeServiceStub.create).toHaveBeenCalledWith(entity);
        expect(comp.isSaving).toEqual(false);
      });
    });

    describe('Before route enter', () => {
      it('Should retrieve data', async () => {
        // GIVEN
        ppeTypeServiceStub.find.mockResolvedValue(ppeTypeSample);
        ppeTypeServiceStub.retrieve.mockResolvedValue([ppeTypeSample]);

        // WHEN
        route = {
          params: {
            ppeTypeId: `${ppeTypeSample.id}`,
          },
        };
        const wrapper = shallowMount(PpeTypeUpdate, { global: mountOptions });
        comp = wrapper.vm;
        await comp.$nextTick();

        // THEN
        expect(comp.ppeType).toMatchObject(ppeTypeSample);
      });
    });

    describe('Previous state', () => {
      it('Should go previous state', async () => {
        ppeTypeServiceStub.find.mockResolvedValue(ppeTypeSample);
        const wrapper = shallowMount(PpeTypeUpdate, { global: mountOptions });
        comp = wrapper.vm;
        await comp.$nextTick();

        comp.previousState();
        await comp.$nextTick();

        expect(routerGoMock).toHaveBeenCalledWith(-1);
      });
    });
  });
});
