import { afterEach, beforeEach, describe, expect, it, vi } from 'vitest';
import { type RouteLocation } from 'vue-router';

import { type MountingOptions, shallowMount } from '@vue/test-utils';

import AlertService from '@/shared/alert/alert.service';

import HotWorkPermitUpdate from './hot-work-permit-update.vue';

type HotWorkPermitUpdateComponentType = InstanceType<typeof HotWorkPermitUpdate>;

let route: Partial<RouteLocation>;
const routerGoMock = vi.fn();

vi.mock('vue-router', () => ({
  useRoute: () => route,
  useRouter: () => ({ go: routerGoMock }),
}));

const hotWorkPermitSample = { id: 123 };

describe('Component Tests', () => {
  let mountOptions: MountingOptions<HotWorkPermitUpdateComponentType>['global'];
  let alertService: AlertService;

  describe('HotWorkPermit Management Update Component', () => {
    let comp: HotWorkPermitUpdateComponentType;
    let hotWorkPermitServiceStub: any;

    beforeEach(() => {
      route = {};
      hotWorkPermitServiceStub = {
        retrieve: vi.fn(),
        find: vi.fn(),
        update: vi.fn(),
        create: vi.fn(),
      };
      hotWorkPermitServiceStub.retrieve.mockResolvedValueOnce([]);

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
          hotWorkPermitService: () => hotWorkPermitServiceStub,
          workPermitService: () => ({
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
        const wrapper = shallowMount(HotWorkPermitUpdate, { global: mountOptions });
        comp = wrapper.vm;
        comp.hotWorkPermit = hotWorkPermitSample;
        hotWorkPermitServiceStub.update.mockResolvedValue(hotWorkPermitSample);

        // WHEN
        comp.save();
        await comp.$nextTick();

        // THEN
        expect(hotWorkPermitServiceStub.update).toHaveBeenCalledWith(hotWorkPermitSample);
        expect(comp.isSaving).toEqual(false);
      });

      it('Should call create service on save for new entity', async () => {
        // GIVEN
        const entity = {};
        hotWorkPermitServiceStub.create.mockResolvedValue(entity);
        const wrapper = shallowMount(HotWorkPermitUpdate, { global: mountOptions });
        comp = wrapper.vm;
        comp.hotWorkPermit = entity;

        // WHEN
        comp.save();
        await comp.$nextTick();

        // THEN
        expect(hotWorkPermitServiceStub.create).toHaveBeenCalledWith(entity);
        expect(comp.isSaving).toEqual(false);
      });
    });

    describe('Before route enter', () => {
      it('Should retrieve data', async () => {
        // GIVEN
        hotWorkPermitServiceStub.find.mockResolvedValue(hotWorkPermitSample);
        hotWorkPermitServiceStub.retrieve.mockResolvedValue([hotWorkPermitSample]);

        // WHEN
        route = {
          params: {
            hotWorkPermitId: `${hotWorkPermitSample.id}`,
          },
        };
        const wrapper = shallowMount(HotWorkPermitUpdate, { global: mountOptions });
        comp = wrapper.vm;
        await comp.$nextTick();

        // THEN
        expect(comp.hotWorkPermit).toMatchObject(hotWorkPermitSample);
      });
    });

    describe('Previous state', () => {
      it('Should go previous state', async () => {
        hotWorkPermitServiceStub.find.mockResolvedValue(hotWorkPermitSample);
        const wrapper = shallowMount(HotWorkPermitUpdate, { global: mountOptions });
        comp = wrapper.vm;
        await comp.$nextTick();

        comp.previousState();
        await comp.$nextTick();

        expect(routerGoMock).toHaveBeenCalledWith(-1);
      });
    });
  });
});
