import { afterEach, beforeEach, describe, expect, it, vi } from 'vitest';
import { type RouteLocation } from 'vue-router';

import { type MountingOptions, shallowMount } from '@vue/test-utils';

import AlertService from '@/shared/alert/alert.service';

import LowTemperatureWorkPermitUpdate from './low-temperature-work-permit-update.vue';

type LowTemperatureWorkPermitUpdateComponentType = InstanceType<typeof LowTemperatureWorkPermitUpdate>;

let route: Partial<RouteLocation>;
const routerGoMock = vi.fn();

vi.mock('vue-router', () => ({
  useRoute: () => route,
  useRouter: () => ({ go: routerGoMock }),
}));

const lowTemperatureWorkPermitSample = { id: 123 };

describe('Component Tests', () => {
  let mountOptions: MountingOptions<LowTemperatureWorkPermitUpdateComponentType>['global'];
  let alertService: AlertService;

  describe('LowTemperatureWorkPermit Management Update Component', () => {
    let comp: LowTemperatureWorkPermitUpdateComponentType;
    let lowTemperatureWorkPermitServiceStub: any;

    beforeEach(() => {
      route = {};
      lowTemperatureWorkPermitServiceStub = {
        retrieve: vi.fn(),
        find: vi.fn(),
        update: vi.fn(),
        create: vi.fn(),
      };
      lowTemperatureWorkPermitServiceStub.retrieve.mockResolvedValueOnce([]);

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
          lowTemperatureWorkPermitService: () => lowTemperatureWorkPermitServiceStub,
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
        const wrapper = shallowMount(LowTemperatureWorkPermitUpdate, { global: mountOptions });
        comp = wrapper.vm;
        comp.lowTemperatureWorkPermit = lowTemperatureWorkPermitSample;
        lowTemperatureWorkPermitServiceStub.update.mockResolvedValue(lowTemperatureWorkPermitSample);

        // WHEN
        comp.save();
        await comp.$nextTick();

        // THEN
        expect(lowTemperatureWorkPermitServiceStub.update).toHaveBeenCalledWith(lowTemperatureWorkPermitSample);
        expect(comp.isSaving).toEqual(false);
      });

      it('Should call create service on save for new entity', async () => {
        // GIVEN
        const entity = {};
        lowTemperatureWorkPermitServiceStub.create.mockResolvedValue(entity);
        const wrapper = shallowMount(LowTemperatureWorkPermitUpdate, { global: mountOptions });
        comp = wrapper.vm;
        comp.lowTemperatureWorkPermit = entity;

        // WHEN
        comp.save();
        await comp.$nextTick();

        // THEN
        expect(lowTemperatureWorkPermitServiceStub.create).toHaveBeenCalledWith(entity);
        expect(comp.isSaving).toEqual(false);
      });
    });

    describe('Before route enter', () => {
      it('Should retrieve data', async () => {
        // GIVEN
        lowTemperatureWorkPermitServiceStub.find.mockResolvedValue(lowTemperatureWorkPermitSample);
        lowTemperatureWorkPermitServiceStub.retrieve.mockResolvedValue([lowTemperatureWorkPermitSample]);

        // WHEN
        route = {
          params: {
            lowTemperatureWorkPermitId: `${lowTemperatureWorkPermitSample.id}`,
          },
        };
        const wrapper = shallowMount(LowTemperatureWorkPermitUpdate, { global: mountOptions });
        comp = wrapper.vm;
        await comp.$nextTick();

        // THEN
        expect(comp.lowTemperatureWorkPermit).toMatchObject(lowTemperatureWorkPermitSample);
      });
    });

    describe('Previous state', () => {
      it('Should go previous state', async () => {
        lowTemperatureWorkPermitServiceStub.find.mockResolvedValue(lowTemperatureWorkPermitSample);
        const wrapper = shallowMount(LowTemperatureWorkPermitUpdate, { global: mountOptions });
        comp = wrapper.vm;
        await comp.$nextTick();

        comp.previousState();
        await comp.$nextTick();

        expect(routerGoMock).toHaveBeenCalledWith(-1);
      });
    });
  });
});
