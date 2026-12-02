import { afterEach, beforeEach, describe, expect, it, vi } from 'vitest';
import { type RouteLocation } from 'vue-router';

import { type MountingOptions, shallowMount } from '@vue/test-utils';

import AlertService from '@/shared/alert/alert.service';

import UnspscCodeUpdate from './unspsc-code-update.vue';

type UnspscCodeUpdateComponentType = InstanceType<typeof UnspscCodeUpdate>;

let route: Partial<RouteLocation>;
const routerGoMock = vi.fn();

vi.mock('vue-router', () => ({
  useRoute: () => route,
  useRouter: () => ({ go: routerGoMock }),
}));

const unspscCodeSample = { id: 123 };

describe('Component Tests', () => {
  let mountOptions: MountingOptions<UnspscCodeUpdateComponentType>['global'];
  let alertService: AlertService;

  describe('UnspscCode Management Update Component', () => {
    let comp: UnspscCodeUpdateComponentType;
    let unspscCodeServiceStub: any;

    beforeEach(() => {
      route = {};
      unspscCodeServiceStub = {
        retrieve: vi.fn(),
        find: vi.fn(),
        update: vi.fn(),
        create: vi.fn(),
      };
      unspscCodeServiceStub.retrieve.mockResolvedValueOnce([]);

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
          unspscCodeService: () => unspscCodeServiceStub,
        },
      };
    });

    afterEach(() => {
      vi.resetAllMocks();
    });

    describe('save', () => {
      it('Should call update service on save for existing entity', async () => {
        // GIVEN
        const wrapper = shallowMount(UnspscCodeUpdate, { global: mountOptions });
        comp = wrapper.vm;
        comp.unspscCode = unspscCodeSample;
        unspscCodeServiceStub.update.mockResolvedValue(unspscCodeSample);

        // WHEN
        comp.save();
        await comp.$nextTick();

        // THEN
        expect(unspscCodeServiceStub.update).toHaveBeenCalledWith(unspscCodeSample);
        expect(comp.isSaving).toEqual(false);
      });

      it('Should call create service on save for new entity', async () => {
        // GIVEN
        const entity = {};
        unspscCodeServiceStub.create.mockResolvedValue(entity);
        const wrapper = shallowMount(UnspscCodeUpdate, { global: mountOptions });
        comp = wrapper.vm;
        comp.unspscCode = entity;

        // WHEN
        comp.save();
        await comp.$nextTick();

        // THEN
        expect(unspscCodeServiceStub.create).toHaveBeenCalledWith(entity);
        expect(comp.isSaving).toEqual(false);
      });
    });

    describe('Before route enter', () => {
      it('Should retrieve data', async () => {
        // GIVEN
        unspscCodeServiceStub.find.mockResolvedValue(unspscCodeSample);
        unspscCodeServiceStub.retrieve.mockResolvedValue([unspscCodeSample]);

        // WHEN
        route = {
          params: {
            unspscCodeId: `${unspscCodeSample.id}`,
          },
        };
        const wrapper = shallowMount(UnspscCodeUpdate, { global: mountOptions });
        comp = wrapper.vm;
        await comp.$nextTick();

        // THEN
        expect(comp.unspscCode).toMatchObject(unspscCodeSample);
      });
    });

    describe('Previous state', () => {
      it('Should go previous state', async () => {
        unspscCodeServiceStub.find.mockResolvedValue(unspscCodeSample);
        const wrapper = shallowMount(UnspscCodeUpdate, { global: mountOptions });
        comp = wrapper.vm;
        await comp.$nextTick();

        comp.previousState();
        await comp.$nextTick();

        expect(routerGoMock).toHaveBeenCalledWith(-1);
      });
    });
  });
});
