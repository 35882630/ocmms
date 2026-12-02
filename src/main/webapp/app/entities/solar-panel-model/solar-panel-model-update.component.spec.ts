import { afterEach, beforeEach, describe, expect, it, vi } from 'vitest';
import { type RouteLocation } from 'vue-router';

import { type MountingOptions, shallowMount } from '@vue/test-utils';

import AlertService from '@/shared/alert/alert.service';

import SolarPanelModelUpdate from './solar-panel-model-update.vue';

type SolarPanelModelUpdateComponentType = InstanceType<typeof SolarPanelModelUpdate>;

let route: Partial<RouteLocation>;
const routerGoMock = vi.fn();

vi.mock('vue-router', () => ({
  useRoute: () => route,
  useRouter: () => ({ go: routerGoMock }),
}));

const solarPanelModelSample = { id: 123 };

describe('Component Tests', () => {
  let mountOptions: MountingOptions<SolarPanelModelUpdateComponentType>['global'];
  let alertService: AlertService;

  describe('SolarPanelModel Management Update Component', () => {
    let comp: SolarPanelModelUpdateComponentType;
    let solarPanelModelServiceStub: any;

    beforeEach(() => {
      route = {};
      solarPanelModelServiceStub = {
        retrieve: vi.fn(),
        find: vi.fn(),
        update: vi.fn(),
        create: vi.fn(),
      };
      solarPanelModelServiceStub.retrieve.mockResolvedValueOnce([]);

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
          solarPanelModelService: () => solarPanelModelServiceStub,
        },
      };
    });

    afterEach(() => {
      vi.resetAllMocks();
    });

    describe('save', () => {
      it('Should call update service on save for existing entity', async () => {
        // GIVEN
        const wrapper = shallowMount(SolarPanelModelUpdate, { global: mountOptions });
        comp = wrapper.vm;
        comp.solarPanelModel = solarPanelModelSample;
        solarPanelModelServiceStub.update.mockResolvedValue(solarPanelModelSample);

        // WHEN
        comp.save();
        await comp.$nextTick();

        // THEN
        expect(solarPanelModelServiceStub.update).toHaveBeenCalledWith(solarPanelModelSample);
        expect(comp.isSaving).toEqual(false);
      });

      it('Should call create service on save for new entity', async () => {
        // GIVEN
        const entity = {};
        solarPanelModelServiceStub.create.mockResolvedValue(entity);
        const wrapper = shallowMount(SolarPanelModelUpdate, { global: mountOptions });
        comp = wrapper.vm;
        comp.solarPanelModel = entity;

        // WHEN
        comp.save();
        await comp.$nextTick();

        // THEN
        expect(solarPanelModelServiceStub.create).toHaveBeenCalledWith(entity);
        expect(comp.isSaving).toEqual(false);
      });
    });

    describe('Before route enter', () => {
      it('Should retrieve data', async () => {
        // GIVEN
        solarPanelModelServiceStub.find.mockResolvedValue(solarPanelModelSample);
        solarPanelModelServiceStub.retrieve.mockResolvedValue([solarPanelModelSample]);

        // WHEN
        route = {
          params: {
            solarPanelModelId: `${solarPanelModelSample.id}`,
          },
        };
        const wrapper = shallowMount(SolarPanelModelUpdate, { global: mountOptions });
        comp = wrapper.vm;
        await comp.$nextTick();

        // THEN
        expect(comp.solarPanelModel).toMatchObject(solarPanelModelSample);
      });
    });

    describe('Previous state', () => {
      it('Should go previous state', async () => {
        solarPanelModelServiceStub.find.mockResolvedValue(solarPanelModelSample);
        const wrapper = shallowMount(SolarPanelModelUpdate, { global: mountOptions });
        comp = wrapper.vm;
        await comp.$nextTick();

        comp.previousState();
        await comp.$nextTick();

        expect(routerGoMock).toHaveBeenCalledWith(-1);
      });
    });
  });
});
