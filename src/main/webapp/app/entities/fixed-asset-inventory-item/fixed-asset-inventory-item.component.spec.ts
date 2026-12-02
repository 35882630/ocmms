import { beforeEach, describe, expect, it, vi } from 'vitest';

import { type MountingOptions, shallowMount } from '@vue/test-utils';

import AlertService from '@/shared/alert/alert.service';

import FixedAssetInventoryItem from './fixed-asset-inventory-item.vue';

type FixedAssetInventoryItemComponentType = InstanceType<typeof FixedAssetInventoryItem>;

const bModalStub = {
  render: () => {},
  methods: {
    hide: () => {},
    show: () => {},
  },
};

describe('Component Tests', () => {
  let alertService: AlertService;

  describe('FixedAssetInventoryItem Management Component', () => {
    let fixedAssetInventoryItemServiceStub: any;
    let mountOptions: MountingOptions<FixedAssetInventoryItemComponentType>['global'];

    beforeEach(() => {
      fixedAssetInventoryItemServiceStub = {
        retrieve: vi.fn(),
        delete: vi.fn(),
      };
      fixedAssetInventoryItemServiceStub.retrieve.mockResolvedValue({ headers: {} });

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
          fixedAssetInventoryItemService: () => fixedAssetInventoryItemServiceStub,
        },
      };
    });

    describe('Mount', () => {
      it('Should call load all on init', async () => {
        // GIVEN
        fixedAssetInventoryItemServiceStub.retrieve.mockResolvedValue({ headers: {}, data: [{ id: 123 }] });

        // WHEN
        const wrapper = shallowMount(FixedAssetInventoryItem, { global: mountOptions });
        const comp = wrapper.vm;
        await comp.$nextTick();

        // THEN
        expect(fixedAssetInventoryItemServiceStub.retrieve).toHaveBeenCalledOnce();
        expect(comp.fixedAssetInventoryItems[0]).toEqual(expect.objectContaining({ id: 123 }));
      });
    });
    describe('Handles', () => {
      let comp: FixedAssetInventoryItemComponentType;

      beforeEach(async () => {
        const wrapper = shallowMount(FixedAssetInventoryItem, { global: mountOptions });
        comp = wrapper.vm;
        await comp.$nextTick();
        fixedAssetInventoryItemServiceStub.retrieve.mockReset();
        fixedAssetInventoryItemServiceStub.retrieve.mockResolvedValue({ headers: {}, data: [] });
      });

      it('Should call delete service on confirmDelete', async () => {
        // GIVEN
        fixedAssetInventoryItemServiceStub.delete.mockResolvedValue({});

        // WHEN
        comp.prepareRemove({ id: 123 });

        comp.removeFixedAssetInventoryItem();
        await comp.$nextTick(); // clear components

        // THEN
        expect(fixedAssetInventoryItemServiceStub.delete).toHaveBeenCalled();

        // THEN
        await comp.$nextTick(); // handle component clear watch
        expect(fixedAssetInventoryItemServiceStub.retrieve).toHaveBeenCalledTimes(1);
      });
    });
  });
});
