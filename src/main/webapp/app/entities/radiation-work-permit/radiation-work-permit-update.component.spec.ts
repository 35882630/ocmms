import { afterEach, beforeEach, describe, expect, it, vi } from 'vitest';
import { type RouteLocation } from 'vue-router';

import { type MountingOptions, shallowMount } from '@vue/test-utils';

import AlertService from '@/shared/alert/alert.service';

import RadiationWorkPermitUpdate from './radiation-work-permit-update.vue';

type RadiationWorkPermitUpdateComponentType = InstanceType<typeof RadiationWorkPermitUpdate>;

let route: Partial<RouteLocation>;
const routerGoMock = vi.fn();

vi.mock('vue-router', () => ({
  useRoute: () => route,
  useRouter: () => ({ go: routerGoMock }),
}));

const radiationWorkPermitSample = { id: 123 };

describe('Component Tests', () => {
  let mountOptions: MountingOptions<RadiationWorkPermitUpdateComponentType>['global'];
  let alertService: AlertService;

  describe('RadiationWorkPermit Management Update Component', () => {
    let comp: RadiationWorkPermitUpdateComponentType;
    let radiationWorkPermitServiceStub: any;

    beforeEach(() => {
      route = {};
      radiationWorkPermitServiceStub = {
        retrieve: vi.fn(),
        find: vi.fn(),
        update: vi.fn(),
        create: vi.fn(),
      };
      radiationWorkPermitServiceStub.retrieve.mockResolvedValueOnce([]);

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
          radiationWorkPermitService: () => radiationWorkPermitServiceStub,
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
        const wrapper = shallowMount(RadiationWorkPermitUpdate, { global: mountOptions });
        comp = wrapper.vm;
        comp.radiationWorkPermit = radiationWorkPermitSample;
        radiationWorkPermitServiceStub.update.mockResolvedValue(radiationWorkPermitSample);

        // WHEN
        comp.save();
        await comp.$nextTick();

        // THEN
        expect(radiationWorkPermitServiceStub.update).toHaveBeenCalledWith(radiationWorkPermitSample);
        expect(comp.isSaving).toEqual(false);
      });

      it('Should call create service on save for new entity', async () => {
        // GIVEN
        const entity = {};
        radiationWorkPermitServiceStub.create.mockResolvedValue(entity);
        const wrapper = shallowMount(RadiationWorkPermitUpdate, { global: mountOptions });
        comp = wrapper.vm;
        comp.radiationWorkPermit = entity;

        // WHEN
        comp.save();
        await comp.$nextTick();

        // THEN
        expect(radiationWorkPermitServiceStub.create).toHaveBeenCalledWith(entity);
        expect(comp.isSaving).toEqual(false);
      });
    });

    describe('Before route enter', () => {
      it('Should retrieve data', async () => {
        // GIVEN
        radiationWorkPermitServiceStub.find.mockResolvedValue(radiationWorkPermitSample);
        radiationWorkPermitServiceStub.retrieve.mockResolvedValue([radiationWorkPermitSample]);

        // WHEN
        route = {
          params: {
            radiationWorkPermitId: `${radiationWorkPermitSample.id}`,
          },
        };
        const wrapper = shallowMount(RadiationWorkPermitUpdate, { global: mountOptions });
        comp = wrapper.vm;
        await comp.$nextTick();

        // THEN
        expect(comp.radiationWorkPermit).toMatchObject(radiationWorkPermitSample);
      });
    });

    describe('Previous state', () => {
      it('Should go previous state', async () => {
        radiationWorkPermitServiceStub.find.mockResolvedValue(radiationWorkPermitSample);
        const wrapper = shallowMount(RadiationWorkPermitUpdate, { global: mountOptions });
        comp = wrapper.vm;
        await comp.$nextTick();

        comp.previousState();
        await comp.$nextTick();

        expect(routerGoMock).toHaveBeenCalledWith(-1);
      });
    });
  });
});
