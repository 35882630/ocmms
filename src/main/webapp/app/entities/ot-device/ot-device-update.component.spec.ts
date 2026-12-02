import { afterEach, beforeEach, describe, expect, it, vi } from 'vitest';
import { type RouteLocation } from 'vue-router';

import { type MountingOptions, shallowMount } from '@vue/test-utils';

import AlertService from '@/shared/alert/alert.service';

import OtDeviceUpdate from './ot-device-update.vue';

type OtDeviceUpdateComponentType = InstanceType<typeof OtDeviceUpdate>;

let route: Partial<RouteLocation>;
const routerGoMock = vi.fn();

vi.mock('vue-router', () => ({
  useRoute: () => route,
  useRouter: () => ({ go: routerGoMock }),
}));

const otDeviceSample = { id: 123 };

describe('Component Tests', () => {
  let mountOptions: MountingOptions<OtDeviceUpdateComponentType>['global'];
  let alertService: AlertService;

  describe('OtDevice Management Update Component', () => {
    let comp: OtDeviceUpdateComponentType;
    let otDeviceServiceStub: any;

    beforeEach(() => {
      route = {};
      otDeviceServiceStub = {
        retrieve: vi.fn(),
        find: vi.fn(),
        update: vi.fn(),
        create: vi.fn(),
      };
      otDeviceServiceStub.retrieve.mockResolvedValueOnce([]);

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
          otDeviceService: () => otDeviceServiceStub,
        },
      };
    });

    afterEach(() => {
      vi.resetAllMocks();
    });

    describe('save', () => {
      it('Should call update service on save for existing entity', async () => {
        // GIVEN
        const wrapper = shallowMount(OtDeviceUpdate, { global: mountOptions });
        comp = wrapper.vm;
        comp.otDevice = otDeviceSample;
        otDeviceServiceStub.update.mockResolvedValue(otDeviceSample);

        // WHEN
        comp.save();
        await comp.$nextTick();

        // THEN
        expect(otDeviceServiceStub.update).toHaveBeenCalledWith(otDeviceSample);
        expect(comp.isSaving).toEqual(false);
      });

      it('Should call create service on save for new entity', async () => {
        // GIVEN
        const entity = {};
        otDeviceServiceStub.create.mockResolvedValue(entity);
        const wrapper = shallowMount(OtDeviceUpdate, { global: mountOptions });
        comp = wrapper.vm;
        comp.otDevice = entity;

        // WHEN
        comp.save();
        await comp.$nextTick();

        // THEN
        expect(otDeviceServiceStub.create).toHaveBeenCalledWith(entity);
        expect(comp.isSaving).toEqual(false);
      });
    });

    describe('Before route enter', () => {
      it('Should retrieve data', async () => {
        // GIVEN
        otDeviceServiceStub.find.mockResolvedValue(otDeviceSample);
        otDeviceServiceStub.retrieve.mockResolvedValue([otDeviceSample]);

        // WHEN
        route = {
          params: {
            otDeviceId: `${otDeviceSample.id}`,
          },
        };
        const wrapper = shallowMount(OtDeviceUpdate, { global: mountOptions });
        comp = wrapper.vm;
        await comp.$nextTick();

        // THEN
        expect(comp.otDevice).toMatchObject(otDeviceSample);
      });
    });

    describe('Previous state', () => {
      it('Should go previous state', async () => {
        otDeviceServiceStub.find.mockResolvedValue(otDeviceSample);
        const wrapper = shallowMount(OtDeviceUpdate, { global: mountOptions });
        comp = wrapper.vm;
        await comp.$nextTick();

        comp.previousState();
        await comp.$nextTick();

        expect(routerGoMock).toHaveBeenCalledWith(-1);
      });
    });
  });
});
