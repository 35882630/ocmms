import { afterEach, beforeEach, describe, expect, it, vi } from 'vitest';
import { type RouteLocation } from 'vue-router';

import { type MountingOptions, shallowMount } from '@vue/test-utils';

import AlertService from '@/shared/alert/alert.service';

import MaterialInventoryUpdate from './material-inventory-update.vue';

type MaterialInventoryUpdateComponentType = InstanceType<typeof MaterialInventoryUpdate>;

let route: Partial<RouteLocation>;
const routerGoMock = vi.fn();

vi.mock('vue-router', () => ({
  useRoute: () => route,
  useRouter: () => ({ go: routerGoMock }),
}));

const materialInventorySample = { id: 123 };

describe('Component Tests', () => {
  let mountOptions: MountingOptions<MaterialInventoryUpdateComponentType>['global'];
  let alertService: AlertService;

  describe('MaterialInventory Management Update Component', () => {
    let comp: MaterialInventoryUpdateComponentType;
    let materialInventoryServiceStub: any;

    beforeEach(() => {
      route = {};
      materialInventoryServiceStub = {
        retrieve: vi.fn(),
        find: vi.fn(),
        update: vi.fn(),
        create: vi.fn(),
      };
      materialInventoryServiceStub.retrieve.mockResolvedValueOnce([]);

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
          materialInventoryService: () => materialInventoryServiceStub,
          organizationMemberService: () => ({
            retrieve: vi.fn().mockResolvedValue({}),
          }),
          abcIndicatorService: () => ({
            retrieve: vi.fn().mockResolvedValue({}),
          }),
          unitOfMeasureService: () => ({
            retrieve: vi.fn().mockResolvedValue({}),
          }),
          materialTypeService: () => ({
            retrieve: vi.fn().mockResolvedValue({}),
          }),
          materialDisciplineService: () => ({
            retrieve: vi.fn().mockResolvedValue({}),
          }),
          materialCategoryService: () => ({
            retrieve: vi.fn().mockResolvedValue({}),
          }),
          instockTypeService: () => ({
            retrieve: vi.fn().mockResolvedValue({}),
          }),
          unspscCodeService: () => ({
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
        const wrapper = shallowMount(MaterialInventoryUpdate, { global: mountOptions });
        comp = wrapper.vm;
        comp.materialInventory = materialInventorySample;
        materialInventoryServiceStub.update.mockResolvedValue(materialInventorySample);

        // WHEN
        comp.save();
        await comp.$nextTick();

        // THEN
        expect(materialInventoryServiceStub.update).toHaveBeenCalledWith(materialInventorySample);
        expect(comp.isSaving).toEqual(false);
      });

      it('Should call create service on save for new entity', async () => {
        // GIVEN
        const entity = {};
        materialInventoryServiceStub.create.mockResolvedValue(entity);
        const wrapper = shallowMount(MaterialInventoryUpdate, { global: mountOptions });
        comp = wrapper.vm;
        comp.materialInventory = entity;

        // WHEN
        comp.save();
        await comp.$nextTick();

        // THEN
        expect(materialInventoryServiceStub.create).toHaveBeenCalledWith(entity);
        expect(comp.isSaving).toEqual(false);
      });
    });

    describe('Before route enter', () => {
      it('Should retrieve data', async () => {
        // GIVEN
        materialInventoryServiceStub.find.mockResolvedValue(materialInventorySample);
        materialInventoryServiceStub.retrieve.mockResolvedValue([materialInventorySample]);

        // WHEN
        route = {
          params: {
            materialInventoryId: `${materialInventorySample.id}`,
          },
        };
        const wrapper = shallowMount(MaterialInventoryUpdate, { global: mountOptions });
        comp = wrapper.vm;
        await comp.$nextTick();

        // THEN
        expect(comp.materialInventory).toMatchObject(materialInventorySample);
      });
    });

    describe('Previous state', () => {
      it('Should go previous state', async () => {
        materialInventoryServiceStub.find.mockResolvedValue(materialInventorySample);
        const wrapper = shallowMount(MaterialInventoryUpdate, { global: mountOptions });
        comp = wrapper.vm;
        await comp.$nextTick();

        comp.previousState();
        await comp.$nextTick();

        expect(routerGoMock).toHaveBeenCalledWith(-1);
      });
    });
  });
});
