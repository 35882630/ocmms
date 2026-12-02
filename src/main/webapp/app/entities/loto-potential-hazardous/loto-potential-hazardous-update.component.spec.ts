import { afterEach, beforeEach, describe, expect, it, vi } from 'vitest';
import { type RouteLocation } from 'vue-router';

import { type MountingOptions, shallowMount } from '@vue/test-utils';

import AlertService from '@/shared/alert/alert.service';

import LotoPotentialHazardousUpdate from './loto-potential-hazardous-update.vue';

type LotoPotentialHazardousUpdateComponentType = InstanceType<typeof LotoPotentialHazardousUpdate>;

let route: Partial<RouteLocation>;
const routerGoMock = vi.fn();

vi.mock('vue-router', () => ({
  useRoute: () => route,
  useRouter: () => ({ go: routerGoMock }),
}));

const lotoPotentialHazardousSample = { id: 123 };

describe('Component Tests', () => {
  let mountOptions: MountingOptions<LotoPotentialHazardousUpdateComponentType>['global'];
  let alertService: AlertService;

  describe('LotoPotentialHazardous Management Update Component', () => {
    let comp: LotoPotentialHazardousUpdateComponentType;
    let lotoPotentialHazardousServiceStub: any;

    beforeEach(() => {
      route = {};
      lotoPotentialHazardousServiceStub = {
        retrieve: vi.fn(),
        find: vi.fn(),
        update: vi.fn(),
        create: vi.fn(),
      };
      lotoPotentialHazardousServiceStub.retrieve.mockResolvedValueOnce([]);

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
          lotoPotentialHazardousService: () => lotoPotentialHazardousServiceStub,
        },
      };
    });

    afterEach(() => {
      vi.resetAllMocks();
    });

    describe('save', () => {
      it('Should call update service on save for existing entity', async () => {
        // GIVEN
        const wrapper = shallowMount(LotoPotentialHazardousUpdate, { global: mountOptions });
        comp = wrapper.vm;
        comp.lotoPotentialHazardous = lotoPotentialHazardousSample;
        lotoPotentialHazardousServiceStub.update.mockResolvedValue(lotoPotentialHazardousSample);

        // WHEN
        comp.save();
        await comp.$nextTick();

        // THEN
        expect(lotoPotentialHazardousServiceStub.update).toHaveBeenCalledWith(lotoPotentialHazardousSample);
        expect(comp.isSaving).toEqual(false);
      });

      it('Should call create service on save for new entity', async () => {
        // GIVEN
        const entity = {};
        lotoPotentialHazardousServiceStub.create.mockResolvedValue(entity);
        const wrapper = shallowMount(LotoPotentialHazardousUpdate, { global: mountOptions });
        comp = wrapper.vm;
        comp.lotoPotentialHazardous = entity;

        // WHEN
        comp.save();
        await comp.$nextTick();

        // THEN
        expect(lotoPotentialHazardousServiceStub.create).toHaveBeenCalledWith(entity);
        expect(comp.isSaving).toEqual(false);
      });
    });

    describe('Before route enter', () => {
      it('Should retrieve data', async () => {
        // GIVEN
        lotoPotentialHazardousServiceStub.find.mockResolvedValue(lotoPotentialHazardousSample);
        lotoPotentialHazardousServiceStub.retrieve.mockResolvedValue([lotoPotentialHazardousSample]);

        // WHEN
        route = {
          params: {
            lotoPotentialHazardousId: `${lotoPotentialHazardousSample.id}`,
          },
        };
        const wrapper = shallowMount(LotoPotentialHazardousUpdate, { global: mountOptions });
        comp = wrapper.vm;
        await comp.$nextTick();

        // THEN
        expect(comp.lotoPotentialHazardous).toMatchObject(lotoPotentialHazardousSample);
      });
    });

    describe('Previous state', () => {
      it('Should go previous state', async () => {
        lotoPotentialHazardousServiceStub.find.mockResolvedValue(lotoPotentialHazardousSample);
        const wrapper = shallowMount(LotoPotentialHazardousUpdate, { global: mountOptions });
        comp = wrapper.vm;
        await comp.$nextTick();

        comp.previousState();
        await comp.$nextTick();

        expect(routerGoMock).toHaveBeenCalledWith(-1);
      });
    });
  });
});
