import { beforeEach, describe, expect, it, vi } from 'vitest';

import { type MountingOptions, shallowMount } from '@vue/test-utils';

import AlertService from '@/shared/alert/alert.service';

import MaterialStockReconciliation from './material-stock-reconciliation.vue';

type MaterialStockReconciliationComponentType = InstanceType<typeof MaterialStockReconciliation>;

const bModalStub = {
  render: () => {},
  methods: {
    hide: () => {},
    show: () => {},
  },
};

describe('Component Tests', () => {
  let alertService: AlertService;

  describe('MaterialStockReconciliation Management Component', () => {
    let materialStockReconciliationServiceStub: any;
    let mountOptions: MountingOptions<MaterialStockReconciliationComponentType>['global'];

    beforeEach(() => {
      materialStockReconciliationServiceStub = {
        retrieve: vi.fn(),
        delete: vi.fn(),
      };
      materialStockReconciliationServiceStub.retrieve.mockResolvedValue({ headers: {} });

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
          materialStockReconciliationService: () => materialStockReconciliationServiceStub,
        },
      };
    });

    describe('Mount', () => {
      it('Should call load all on init', async () => {
        // GIVEN
        materialStockReconciliationServiceStub.retrieve.mockResolvedValue({ headers: {}, data: [{ id: 123 }] });

        // WHEN
        const wrapper = shallowMount(MaterialStockReconciliation, { global: mountOptions });
        const comp = wrapper.vm;
        await comp.$nextTick();

        // THEN
        expect(materialStockReconciliationServiceStub.retrieve).toHaveBeenCalledOnce();
        expect(comp.materialStockReconciliations[0]).toEqual(expect.objectContaining({ id: 123 }));
      });
    });
    describe('Handles', () => {
      let comp: MaterialStockReconciliationComponentType;

      beforeEach(async () => {
        const wrapper = shallowMount(MaterialStockReconciliation, { global: mountOptions });
        comp = wrapper.vm;
        await comp.$nextTick();
        materialStockReconciliationServiceStub.retrieve.mockReset();
        materialStockReconciliationServiceStub.retrieve.mockResolvedValue({ headers: {}, data: [] });
      });

      it('Should call delete service on confirmDelete', async () => {
        // GIVEN
        materialStockReconciliationServiceStub.delete.mockResolvedValue({});

        // WHEN
        comp.prepareRemove({ id: 123 });

        comp.removeMaterialStockReconciliation();
        await comp.$nextTick(); // clear components

        // THEN
        expect(materialStockReconciliationServiceStub.delete).toHaveBeenCalled();

        // THEN
        await comp.$nextTick(); // handle component clear watch
        expect(materialStockReconciliationServiceStub.retrieve).toHaveBeenCalledTimes(1);
      });
    });
  });
});
