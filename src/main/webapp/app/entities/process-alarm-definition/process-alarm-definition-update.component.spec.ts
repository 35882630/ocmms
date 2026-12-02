import { afterEach, beforeEach, describe, expect, it, vi } from 'vitest';
import { type RouteLocation } from 'vue-router';

import { type MountingOptions, shallowMount } from '@vue/test-utils';

import AlertService from '@/shared/alert/alert.service';

import ProcessAlarmDefinitionUpdate from './process-alarm-definition-update.vue';

type ProcessAlarmDefinitionUpdateComponentType = InstanceType<typeof ProcessAlarmDefinitionUpdate>;

let route: Partial<RouteLocation>;
const routerGoMock = vi.fn();

vi.mock('vue-router', () => ({
  useRoute: () => route,
  useRouter: () => ({ go: routerGoMock }),
}));

const processAlarmDefinitionSample = { id: 123 };

describe('Component Tests', () => {
  let mountOptions: MountingOptions<ProcessAlarmDefinitionUpdateComponentType>['global'];
  let alertService: AlertService;

  describe('ProcessAlarmDefinition Management Update Component', () => {
    let comp: ProcessAlarmDefinitionUpdateComponentType;
    let processAlarmDefinitionServiceStub: any;

    beforeEach(() => {
      route = {};
      processAlarmDefinitionServiceStub = {
        retrieve: vi.fn(),
        find: vi.fn(),
        update: vi.fn(),
        create: vi.fn(),
      };
      processAlarmDefinitionServiceStub.retrieve.mockResolvedValueOnce([]);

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
          processAlarmDefinitionService: () => processAlarmDefinitionServiceStub,
          otDeviceService: () => ({
            retrieve: vi.fn().mockResolvedValue({}),
          }),
          equipmentService: () => ({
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
        const wrapper = shallowMount(ProcessAlarmDefinitionUpdate, { global: mountOptions });
        comp = wrapper.vm;
        comp.processAlarmDefinition = processAlarmDefinitionSample;
        processAlarmDefinitionServiceStub.update.mockResolvedValue(processAlarmDefinitionSample);

        // WHEN
        comp.save();
        await comp.$nextTick();

        // THEN
        expect(processAlarmDefinitionServiceStub.update).toHaveBeenCalledWith(processAlarmDefinitionSample);
        expect(comp.isSaving).toEqual(false);
      });

      it('Should call create service on save for new entity', async () => {
        // GIVEN
        const entity = {};
        processAlarmDefinitionServiceStub.create.mockResolvedValue(entity);
        const wrapper = shallowMount(ProcessAlarmDefinitionUpdate, { global: mountOptions });
        comp = wrapper.vm;
        comp.processAlarmDefinition = entity;

        // WHEN
        comp.save();
        await comp.$nextTick();

        // THEN
        expect(processAlarmDefinitionServiceStub.create).toHaveBeenCalledWith(entity);
        expect(comp.isSaving).toEqual(false);
      });
    });

    describe('Before route enter', () => {
      it('Should retrieve data', async () => {
        // GIVEN
        processAlarmDefinitionServiceStub.find.mockResolvedValue(processAlarmDefinitionSample);
        processAlarmDefinitionServiceStub.retrieve.mockResolvedValue([processAlarmDefinitionSample]);

        // WHEN
        route = {
          params: {
            processAlarmDefinitionId: `${processAlarmDefinitionSample.id}`,
          },
        };
        const wrapper = shallowMount(ProcessAlarmDefinitionUpdate, { global: mountOptions });
        comp = wrapper.vm;
        await comp.$nextTick();

        // THEN
        expect(comp.processAlarmDefinition).toMatchObject(processAlarmDefinitionSample);
      });
    });

    describe('Previous state', () => {
      it('Should go previous state', async () => {
        processAlarmDefinitionServiceStub.find.mockResolvedValue(processAlarmDefinitionSample);
        const wrapper = shallowMount(ProcessAlarmDefinitionUpdate, { global: mountOptions });
        comp = wrapper.vm;
        await comp.$nextTick();

        comp.previousState();
        await comp.$nextTick();

        expect(routerGoMock).toHaveBeenCalledWith(-1);
      });
    });
  });
});
