import { beforeEach, describe, expect, it, vi } from 'vitest';

import { type MountingOptions, shallowMount } from '@vue/test-utils';

import AlertService from '@/shared/alert/alert.service';

import FixedAssetInventory from './fixed-asset-inventory.vue';

type FixedAssetInventoryComponentType = InstanceType<typeof FixedAssetInventory>;

const bModalStub = {
  render: () => {},
  methods: {
    hide: () => {},
    show: () => {},
  },
};

describe('Component Tests', () => {
  let alertService: AlertService;

  describe('FixedAssetInventory Management Component', () => {
    let fixedAssetInventoryServiceStub: any;
    let mountOptions: MountingOptions<FixedAssetInventoryComponentType>['global'];

    beforeEach(() => {
      fixedAssetInventoryServiceStub = {
        retrieve: vi.fn(),
        delete: vi.fn(),
      };
      fixedAssetInventoryServiceStub.retrieve.mockResolvedValue({ headers: {} });

      alertService = new AlertService({
        i18n: { t: vi.fn() } as any,
        toast: {
          create: vi.fn(),
        } as any,
      });

      mountOptions = {
        stubs: {
          bModal: bModalStub as any,
          'font-awesome-icon': true,
          'b-badge': true,
          'b-button': true,
          'router-link': true,
        },
        directives: {
          'b-modal': {},
        },
        provide: {
          alertService,
          fixedAssetInventoryService: () => fixedAssetInventoryServiceStub,
        },
      };
    });

    describe('Mount', () => {
      it('Should call load all on init', async () => {
        // GIVEN
        fixedAssetInventoryServiceStub.retrieve.mockResolvedValue({ headers: {}, data: [{ id: 123 }] });

        // WHEN
        const wrapper = shallowMount(FixedAssetInventory, { global: mountOptions });
        const comp = wrapper.vm;
        await comp.$nextTick();

        // THEN
        expect(fixedAssetInventoryServiceStub.retrieve).toHaveBeenCalledOnce();
        expect(comp.fixedAssetInventories[0]).toEqual(expect.objectContaining({ id: 123 }));
      });
    });
    describe('Handles', () => {
      let comp: FixedAssetInventoryComponentType;

      beforeEach(async () => {
        const wrapper = shallowMount(FixedAssetInventory, { global: mountOptions });
        comp = wrapper.vm;
        await comp.$nextTick();
        fixedAssetInventoryServiceStub.retrieve.mockReset();
        fixedAssetInventoryServiceStub.retrieve.mockResolvedValue({ headers: {}, data: [] });
      });

      it('Should call delete service on confirmDelete', async () => {
        // GIVEN
        fixedAssetInventoryServiceStub.delete.mockResolvedValue({});

        // WHEN
        comp.prepareRemove({ id: 123 });

        comp.removeFixedAssetInventory();
        await comp.$nextTick(); // clear components

        // THEN
        expect(fixedAssetInventoryServiceStub.delete).toHaveBeenCalled();

        // THEN
        await comp.$nextTick(); // handle component clear watch
        expect(fixedAssetInventoryServiceStub.retrieve).toHaveBeenCalledTimes(1);
      });
    });
  });
});
