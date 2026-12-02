import { afterEach, beforeEach, describe, expect, it, vi } from 'vitest';
import { type RouteLocation } from 'vue-router';

import { type MountingOptions, shallowMount } from '@vue/test-utils';

import AlertService from '@/shared/alert/alert.service';

import ElectricalWorkPermitUpdate from './electrical-work-permit-update.vue';

type ElectricalWorkPermitUpdateComponentType = InstanceType<typeof ElectricalWorkPermitUpdate>;

let route: Partial<RouteLocation>;
const routerGoMock = vi.fn();

vi.mock('vue-router', () => ({
  useRoute: () => route,
  useRouter: () => ({ go: routerGoMock }),
}));

const electricalWorkPermitSample = { id: 123 };

describe('Component Tests', () => {
  let mountOptions: MountingOptions<ElectricalWorkPermitUpdateComponentType>['global'];
  let alertService: AlertService;

  describe('ElectricalWorkPermit Management Update Component', () => {
    let comp: ElectricalWorkPermitUpdateComponentType;
    let electricalWorkPermitServiceStub: any;

    beforeEach(() => {
      route = {};
      electricalWorkPermitServiceStub = {
        retrieve: vi.fn(),
        find: vi.fn(),
        update: vi.fn(),
        create: vi.fn(),
      };
      electricalWorkPermitServiceStub.retrieve.mockResolvedValueOnce([]);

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
          electricalWorkPermitService: () => electricalWorkPermitServiceStub,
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
        const wrapper = shallowMount(ElectricalWorkPermitUpdate, { global: mountOptions });
        comp = wrapper.vm;
        comp.electricalWorkPermit = electricalWorkPermitSample;
        electricalWorkPermitServiceStub.update.mockResolvedValue(electricalWorkPermitSample);

        // WHEN
        comp.save();
        await comp.$nextTick();

        // THEN
        expect(electricalWorkPermitServiceStub.update).toHaveBeenCalledWith(electricalWorkPermitSample);
        expect(comp.isSaving).toEqual(false);
      });

      it('Should call create service on save for new entity', async () => {
        // GIVEN
        const entity = {};
        electricalWorkPermitServiceStub.create.mockResolvedValue(entity);
        const wrapper = shallowMount(ElectricalWorkPermitUpdate, { global: mountOptions });
        comp = wrapper.vm;
        comp.electricalWorkPermit = entity;

        // WHEN
        comp.save();
        await comp.$nextTick();

        // THEN
        expect(electricalWorkPermitServiceStub.create).toHaveBeenCalledWith(entity);
        expect(comp.isSaving).toEqual(false);
      });
    });

    describe('Before route enter', () => {
      it('Should retrieve data', async () => {
        // GIVEN
        electricalWorkPermitServiceStub.find.mockResolvedValue(electricalWorkPermitSample);
        electricalWorkPermitServiceStub.retrieve.mockResolvedValue([electricalWorkPermitSample]);

        // WHEN
        route = {
          params: {
            electricalWorkPermitId: `${electricalWorkPermitSample.id}`,
          },
        };
        const wrapper = shallowMount(ElectricalWorkPermitUpdate, { global: mountOptions });
        comp = wrapper.vm;
        await comp.$nextTick();

        // THEN
        expect(comp.electricalWorkPermit).toMatchObject(electricalWorkPermitSample);
      });
    });

    describe('Previous state', () => {
      it('Should go previous state', async () => {
        electricalWorkPermitServiceStub.find.mockResolvedValue(electricalWorkPermitSample);
        const wrapper = shallowMount(ElectricalWorkPermitUpdate, { global: mountOptions });
        comp = wrapper.vm;
        await comp.$nextTick();

        comp.previousState();
        await comp.$nextTick();

        expect(routerGoMock).toHaveBeenCalledWith(-1);
      });
    });
  });
});
