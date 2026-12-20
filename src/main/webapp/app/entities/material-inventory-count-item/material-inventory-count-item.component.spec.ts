import { beforeEach, describe, expect, it, vi } from 'vitest';

import { type MountingOptions, shallowMount } from '@vue/test-utils';

import AlertService from '@/shared/alert/alert.service';

import MaterialInventoryCountItem from './material-inventory-count-item.vue';

type MaterialInventoryCountItemComponentType = InstanceType<typeof MaterialInventoryCountItem>;

const bModalStub = {
  render: () => {},
  methods: {
    hide: () => {},
    show: () => {},
  },
};

describe('Component Tests', () => {
  let alertService: AlertService;

  describe('MaterialInventoryCountItem Management Component', () => {
    let materialInventoryCountItemServiceStub: any;
    let mountOptions: MountingOptions<MaterialInventoryCountItemComponentType>['global'];

    beforeEach(() => {
      materialInventoryCountItemServiceStub = {
        retrieve: vi.fn(),
        delete: vi.fn(),
      };
      materialInventoryCountItemServiceStub.retrieve.mockResolvedValue({ headers: {} });

      alertService = new AlertService({
        i18n: { t: vi.fn() } as any,
        toast: {
          create: vi.fn(),
        } as any,
      });

      mountOptions = {
        stubs: {
          jhiItemCount: true,
          bPagination: true,
          bModal: bModalStub as any,
          'font-awesome-icon': true,
          'b-badge': true,
          'jhi-sort-indicator': true,
          'b-button': true,
          'router-link': true,
        },
        directives: {
          'b-modal': {},
        },
        provide: {
          alertService,
          materialInventoryCountItemService: () => materialInventoryCountItemServiceStub,
        },
      };
    });

    describe('Mount', () => {
      it('Should call load all on init', async () => {
        // GIVEN
        materialInventoryCountItemServiceStub.retrieve.mockResolvedValue({ headers: {}, data: [{ id: 123 }] });

        // WHEN
        const wrapper = shallowMount(MaterialInventoryCountItem, { global: mountOptions });
        const comp = wrapper.vm;
        await comp.$nextTick();

        // THEN
        expect(materialInventoryCountItemServiceStub.retrieve).toHaveBeenCalledOnce();
        expect(comp.materialInventoryCountItems[0]).toEqual(expect.objectContaining({ id: 123 }));
      });

      it('should calculate the sort attribute for an id', async () => {
        // WHEN
        const wrapper = shallowMount(MaterialInventoryCountItem, { global: mountOptions });
        const comp = wrapper.vm;
        await comp.$nextTick();

        // THEN
        expect(materialInventoryCountItemServiceStub.retrieve.mock.lastCall?.[0]).toMatchObject({
          sort: ['id,asc'],
        });
      });
    });
    describe('Handles', () => {
      let comp: MaterialInventoryCountItemComponentType;

      beforeEach(async () => {
        const wrapper = shallowMount(MaterialInventoryCountItem, { global: mountOptions });
        comp = wrapper.vm;
        await comp.$nextTick();
        materialInventoryCountItemServiceStub.retrieve.mockReset();
        materialInventoryCountItemServiceStub.retrieve.mockResolvedValue({ headers: {}, data: [] });
      });

      it('should load a page', async () => {
        // GIVEN
        materialInventoryCountItemServiceStub.retrieve.mockResolvedValue({ headers: {}, data: [{ id: 123 }] });

        // WHEN
        comp.page = 2;
        await comp.$nextTick();

        // THEN
        expect(materialInventoryCountItemServiceStub.retrieve).toHaveBeenCalled();
        expect(comp.materialInventoryCountItems[0]).toEqual(expect.objectContaining({ id: 123 }));
      });

      it('should not load a page if the page is the same as the previous page', () => {
        // WHEN
        comp.page = 1;

        // THEN
        expect(materialInventoryCountItemServiceStub.retrieve).not.toHaveBeenCalled();
      });

      it('should re-initialize the page', async () => {
        // GIVEN
        comp.page = 2;
        await comp.$nextTick();
        materialInventoryCountItemServiceStub.retrieve.mockReset();
        materialInventoryCountItemServiceStub.retrieve.mockResolvedValue({ headers: {}, data: [{ id: 123 }] });

        // WHEN
        comp.clear();
        await comp.$nextTick();

        // THEN
        expect(comp.page).toEqual(1);
        expect(materialInventoryCountItemServiceStub.retrieve).toHaveBeenCalledTimes(1);
        expect(comp.materialInventoryCountItems[0]).toEqual(expect.objectContaining({ id: 123 }));
      });

      it('should calculate the sort attribute for a non-id attribute', async () => {
        // WHEN
        comp.propOrder = 'name';
        await comp.$nextTick();

        // THEN
        expect(materialInventoryCountItemServiceStub.retrieve.mock.lastCall?.[0]).toMatchObject({
          sort: ['name,asc', 'id'],
        });
      });

      it('Should call delete service on confirmDelete', async () => {
        // GIVEN
        materialInventoryCountItemServiceStub.delete.mockResolvedValue({});

        // WHEN
        comp.prepareRemove({ id: 123 });

        comp.removeMaterialInventoryCountItem();
        await comp.$nextTick(); // clear components

        // THEN
        expect(materialInventoryCountItemServiceStub.delete).toHaveBeenCalled();

        // THEN
        await comp.$nextTick(); // handle component clear watch
        expect(materialInventoryCountItemServiceStub.retrieve).toHaveBeenCalledTimes(1);
      });
    });
  });
});
