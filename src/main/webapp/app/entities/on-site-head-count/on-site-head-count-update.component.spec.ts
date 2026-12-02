import { afterEach, beforeEach, describe, expect, it, vi } from 'vitest';
import { type RouteLocation } from 'vue-router';

import { type MountingOptions, shallowMount } from '@vue/test-utils';

import AlertService from '@/shared/alert/alert.service';

import OnSiteHeadCountUpdate from './on-site-head-count-update.vue';

type OnSiteHeadCountUpdateComponentType = InstanceType<typeof OnSiteHeadCountUpdate>;

let route: Partial<RouteLocation>;
const routerGoMock = vi.fn();

vi.mock('vue-router', () => ({
  useRoute: () => route,
  useRouter: () => ({ go: routerGoMock }),
}));

const onSiteHeadCountSample = { id: 123 };

describe('Component Tests', () => {
  let mountOptions: MountingOptions<OnSiteHeadCountUpdateComponentType>['global'];
  let alertService: AlertService;

  describe('OnSiteHeadCount Management Update Component', () => {
    let comp: OnSiteHeadCountUpdateComponentType;
    let onSiteHeadCountServiceStub: any;

    beforeEach(() => {
      route = {};
      onSiteHeadCountServiceStub = {
        retrieve: vi.fn(),
        find: vi.fn(),
        update: vi.fn(),
        create: vi.fn(),
      };
      onSiteHeadCountServiceStub.retrieve.mockResolvedValueOnce([]);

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
          onSiteHeadCountService: () => onSiteHeadCountServiceStub,
        },
      };
    });

    afterEach(() => {
      vi.resetAllMocks();
    });

    describe('save', () => {
      it('Should call update service on save for existing entity', async () => {
        // GIVEN
        const wrapper = shallowMount(OnSiteHeadCountUpdate, { global: mountOptions });
        comp = wrapper.vm;
        comp.onSiteHeadCount = onSiteHeadCountSample;
        onSiteHeadCountServiceStub.update.mockResolvedValue(onSiteHeadCountSample);

        // WHEN
        comp.save();
        await comp.$nextTick();

        // THEN
        expect(onSiteHeadCountServiceStub.update).toHaveBeenCalledWith(onSiteHeadCountSample);
        expect(comp.isSaving).toEqual(false);
      });

      it('Should call create service on save for new entity', async () => {
        // GIVEN
        const entity = {};
        onSiteHeadCountServiceStub.create.mockResolvedValue(entity);
        const wrapper = shallowMount(OnSiteHeadCountUpdate, { global: mountOptions });
        comp = wrapper.vm;
        comp.onSiteHeadCount = entity;

        // WHEN
        comp.save();
        await comp.$nextTick();

        // THEN
        expect(onSiteHeadCountServiceStub.create).toHaveBeenCalledWith(entity);
        expect(comp.isSaving).toEqual(false);
      });
    });

    describe('Before route enter', () => {
      it('Should retrieve data', async () => {
        // GIVEN
        onSiteHeadCountServiceStub.find.mockResolvedValue(onSiteHeadCountSample);
        onSiteHeadCountServiceStub.retrieve.mockResolvedValue([onSiteHeadCountSample]);

        // WHEN
        route = {
          params: {
            onSiteHeadCountId: `${onSiteHeadCountSample.id}`,
          },
        };
        const wrapper = shallowMount(OnSiteHeadCountUpdate, { global: mountOptions });
        comp = wrapper.vm;
        await comp.$nextTick();

        // THEN
        expect(comp.onSiteHeadCount).toMatchObject(onSiteHeadCountSample);
      });
    });

    describe('Previous state', () => {
      it('Should go previous state', async () => {
        onSiteHeadCountServiceStub.find.mockResolvedValue(onSiteHeadCountSample);
        const wrapper = shallowMount(OnSiteHeadCountUpdate, { global: mountOptions });
        comp = wrapper.vm;
        await comp.$nextTick();

        comp.previousState();
        await comp.$nextTick();

        expect(routerGoMock).toHaveBeenCalledWith(-1);
      });
    });
  });
});
