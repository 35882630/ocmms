import { afterEach, beforeEach, describe, expect, it, vi } from 'vitest';
import { type RouteLocation } from 'vue-router';

import { type MountingOptions, shallowMount } from '@vue/test-utils';

import AlertService from '@/shared/alert/alert.service';

import OverhaulStandardStepUpdate from './overhaul-standard-step-update.vue';

type OverhaulStandardStepUpdateComponentType = InstanceType<typeof OverhaulStandardStepUpdate>;

let route: Partial<RouteLocation>;
const routerGoMock = vi.fn();

vi.mock('vue-router', () => ({
  useRoute: () => route,
  useRouter: () => ({ go: routerGoMock }),
}));

const overhaulStandardStepSample = { id: 123 };

describe('Component Tests', () => {
  let mountOptions: MountingOptions<OverhaulStandardStepUpdateComponentType>['global'];
  let alertService: AlertService;

  describe('OverhaulStandardStep Management Update Component', () => {
    let comp: OverhaulStandardStepUpdateComponentType;
    let overhaulStandardStepServiceStub: any;

    beforeEach(() => {
      route = {};
      overhaulStandardStepServiceStub = {
        retrieve: vi.fn(),
        find: vi.fn(),
        update: vi.fn(),
        create: vi.fn(),
      };
      overhaulStandardStepServiceStub.retrieve.mockResolvedValueOnce([]);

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
          overhaulStandardStepService: () => overhaulStandardStepServiceStub,
          overhaulStandardService: () => ({
            retrieve: vi.fn().mockResolvedValue({}),
          }),
        },
      };
    });

    afterEach(() => {
      vi.resetAllMocks();
    });

    describe('save', () => {
      it('Should call update service on save for existing entity', async () => {
        // GIVEN
        const wrapper = shallowMount(OverhaulStandardStepUpdate, { global: mountOptions });
        comp = wrapper.vm;
        comp.overhaulStandardStep = overhaulStandardStepSample;
        overhaulStandardStepServiceStub.update.mockResolvedValue(overhaulStandardStepSample);

        // WHEN
        comp.save();
        await comp.$nextTick();

        // THEN
        expect(overhaulStandardStepServiceStub.update).toHaveBeenCalledWith(overhaulStandardStepSample);
        expect(comp.isSaving).toEqual(false);
      });

      it('Should call create service on save for new entity', async () => {
        // GIVEN
        const entity = {};
        overhaulStandardStepServiceStub.create.mockResolvedValue(entity);
        const wrapper = shallowMount(OverhaulStandardStepUpdate, { global: mountOptions });
        comp = wrapper.vm;
        comp.overhaulStandardStep = entity;

        // WHEN
        comp.save();
        await comp.$nextTick();

        // THEN
        expect(overhaulStandardStepServiceStub.create).toHaveBeenCalledWith(entity);
        expect(comp.isSaving).toEqual(false);
      });
    });

    describe('Before route enter', () => {
      it('Should retrieve data', async () => {
        // GIVEN
        overhaulStandardStepServiceStub.find.mockResolvedValue(overhaulStandardStepSample);
        overhaulStandardStepServiceStub.retrieve.mockResolvedValue([overhaulStandardStepSample]);

        // WHEN
        route = {
          params: {
            overhaulStandardStepId: `${overhaulStandardStepSample.id}`,
          },
        };
        const wrapper = shallowMount(OverhaulStandardStepUpdate, { global: mountOptions });
        comp = wrapper.vm;
        await comp.$nextTick();

        // THEN
        expect(comp.overhaulStandardStep).toMatchObject(overhaulStandardStepSample);
      });
    });

    describe('Previous state', () => {
      it('Should go previous state', async () => {
        overhaulStandardStepServiceStub.find.mockResolvedValue(overhaulStandardStepSample);
        const wrapper = shallowMount(OverhaulStandardStepUpdate, { global: mountOptions });
        comp = wrapper.vm;
        await comp.$nextTick();

        comp.previousState();
        await comp.$nextTick();

        expect(routerGoMock).toHaveBeenCalledWith(-1);
      });
    });
  });
});
