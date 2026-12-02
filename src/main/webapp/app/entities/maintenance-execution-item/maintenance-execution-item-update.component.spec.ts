import { afterEach, beforeEach, describe, expect, it, vi } from 'vitest';
import { type RouteLocation } from 'vue-router';

import { type MountingOptions, shallowMount } from '@vue/test-utils';

import AlertService from '@/shared/alert/alert.service';

import MaintenanceExecutionItemUpdate from './maintenance-execution-item-update.vue';

type MaintenanceExecutionItemUpdateComponentType = InstanceType<typeof MaintenanceExecutionItemUpdate>;

let route: Partial<RouteLocation>;
const routerGoMock = vi.fn();

vi.mock('vue-router', () => ({
  useRoute: () => route,
  useRouter: () => ({ go: routerGoMock }),
}));

const maintenanceExecutionItemSample = { id: 123 };

describe('Component Tests', () => {
  let mountOptions: MountingOptions<MaintenanceExecutionItemUpdateComponentType>['global'];
  let alertService: AlertService;

  describe('MaintenanceExecutionItem Management Update Component', () => {
    let comp: MaintenanceExecutionItemUpdateComponentType;
    let maintenanceExecutionItemServiceStub: any;

    beforeEach(() => {
      route = {};
      maintenanceExecutionItemServiceStub = {
        retrieve: vi.fn(),
        find: vi.fn(),
        update: vi.fn(),
        create: vi.fn(),
      };
      maintenanceExecutionItemServiceStub.retrieve.mockResolvedValueOnce([]);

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
          maintenanceExecutionItemService: () => maintenanceExecutionItemServiceStub,
          maintenanceExecutionService: () => ({
            retrieve: vi.fn().mockResolvedValue({}),
          }),
          inspectionStandardItemService: () => ({
            retrieve: vi.fn().mockResolvedValue({}),
          }),
          maintenanceStandardItemService: () => ({
            retrieve: vi.fn().mockResolvedValue({}),
          }),
          overhaulStandardStepService: () => ({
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
        const wrapper = shallowMount(MaintenanceExecutionItemUpdate, { global: mountOptions });
        comp = wrapper.vm;
        comp.maintenanceExecutionItem = maintenanceExecutionItemSample;
        maintenanceExecutionItemServiceStub.update.mockResolvedValue(maintenanceExecutionItemSample);

        // WHEN
        comp.save();
        await comp.$nextTick();

        // THEN
        expect(maintenanceExecutionItemServiceStub.update).toHaveBeenCalledWith(maintenanceExecutionItemSample);
        expect(comp.isSaving).toEqual(false);
      });

      it('Should call create service on save for new entity', async () => {
        // GIVEN
        const entity = {};
        maintenanceExecutionItemServiceStub.create.mockResolvedValue(entity);
        const wrapper = shallowMount(MaintenanceExecutionItemUpdate, { global: mountOptions });
        comp = wrapper.vm;
        comp.maintenanceExecutionItem = entity;

        // WHEN
        comp.save();
        await comp.$nextTick();

        // THEN
        expect(maintenanceExecutionItemServiceStub.create).toHaveBeenCalledWith(entity);
        expect(comp.isSaving).toEqual(false);
      });
    });

    describe('Before route enter', () => {
      it('Should retrieve data', async () => {
        // GIVEN
        maintenanceExecutionItemServiceStub.find.mockResolvedValue(maintenanceExecutionItemSample);
        maintenanceExecutionItemServiceStub.retrieve.mockResolvedValue([maintenanceExecutionItemSample]);

        // WHEN
        route = {
          params: {
            maintenanceExecutionItemId: `${maintenanceExecutionItemSample.id}`,
          },
        };
        const wrapper = shallowMount(MaintenanceExecutionItemUpdate, { global: mountOptions });
        comp = wrapper.vm;
        await comp.$nextTick();

        // THEN
        expect(comp.maintenanceExecutionItem).toMatchObject(maintenanceExecutionItemSample);
      });
    });

    describe('Previous state', () => {
      it('Should go previous state', async () => {
        maintenanceExecutionItemServiceStub.find.mockResolvedValue(maintenanceExecutionItemSample);
        const wrapper = shallowMount(MaintenanceExecutionItemUpdate, { global: mountOptions });
        comp = wrapper.vm;
        await comp.$nextTick();

        comp.previousState();
        await comp.$nextTick();

        expect(routerGoMock).toHaveBeenCalledWith(-1);
      });
    });
  });
});
