import { beforeEach, describe, expect, it, vi } from 'vitest';

import { type MountingOptions, shallowMount } from '@vue/test-utils';

import AlertService from '@/shared/alert/alert.service';

import MaterialStockBalance from './material-stock-balance.vue';

type MaterialStockBalanceComponentType = InstanceType<typeof MaterialStockBalance>;

const bModalStub = {
  render: () => {},
  methods: {
    hide: () => {},
    show: () => {},
  },
};

describe('Component Tests', () => {
  let alertService: AlertService;

  describe('MaterialStockBalance Management Component', () => {
    let materialStockBalanceServiceStub: any;
    let mountOptions: MountingOptions<MaterialStockBalanceComponentType>['global'];

    beforeEach(() => {
      materialStockBalanceServiceStub = {
        retrieve: vi.fn(),
        delete: vi.fn(),
      };
      materialStockBalanceServiceStub.retrieve.mockResolvedValue({ headers: {} });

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
          materialStockBalanceService: () => materialStockBalanceServiceStub,
        },
      };
    });

    describe('Mount', () => {
      it('Should call load all on init', async () => {
        // GIVEN
        materialStockBalanceServiceStub.retrieve.mockResolvedValue({ headers: {}, data: [{ id: 123 }] });

        // WHEN
        const wrapper = shallowMount(MaterialStockBalance, { global: mountOptions });
        const comp = wrapper.vm;
        await comp.$nextTick();

        // THEN
        expect(materialStockBalanceServiceStub.retrieve).toHaveBeenCalledOnce();
        expect(comp.materialStockBalances[0]).toEqual(expect.objectContaining({ id: 123 }));
      });
    });
    describe('Handles', () => {
      let comp: MaterialStockBalanceComponentType;

      beforeEach(async () => {
        const wrapper = shallowMount(MaterialStockBalance, { global: mountOptions });
        comp = wrapper.vm;
        await comp.$nextTick();
        materialStockBalanceServiceStub.retrieve.mockReset();
        materialStockBalanceServiceStub.retrieve.mockResolvedValue({ headers: {}, data: [] });
      });

      it('Should call delete service on confirmDelete', async () => {
        // GIVEN
        materialStockBalanceServiceStub.delete.mockResolvedValue({});

        // WHEN
        comp.prepareRemove({ id: 123 });

        comp.removeMaterialStockBalance();
        await comp.$nextTick(); // clear components

        // THEN
        expect(materialStockBalanceServiceStub.delete).toHaveBeenCalled();

        // THEN
        await comp.$nextTick(); // handle component clear watch
        expect(materialStockBalanceServiceStub.retrieve).toHaveBeenCalledTimes(1);
      });
    });
  });
});
