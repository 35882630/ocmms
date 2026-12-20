import { beforeEach, describe, expect, it, vi } from 'vitest';

import { type MountingOptions, shallowMount } from '@vue/test-utils';

import AlertService from '@/shared/alert/alert.service';

import StockLocation from './stock-location.vue';

type StockLocationComponentType = InstanceType<typeof StockLocation>;

const bModalStub = {
  render: () => {},
  methods: {
    hide: () => {},
    show: () => {},
  },
};

describe('Component Tests', () => {
  let alertService: AlertService;

  describe('StockLocation Management Component', () => {
    let stockLocationServiceStub: any;
    let mountOptions: MountingOptions<StockLocationComponentType>['global'];

    beforeEach(() => {
      stockLocationServiceStub = {
        retrieve: vi.fn(),
        delete: vi.fn(),
      };
      stockLocationServiceStub.retrieve.mockResolvedValue({ headers: {} });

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
          stockLocationService: () => stockLocationServiceStub,
        },
      };
    });

    describe('Mount', () => {
      it('Should call load all on init', async () => {
        // GIVEN
        stockLocationServiceStub.retrieve.mockResolvedValue({ headers: {}, data: [{ id: 123 }] });

        // WHEN
        const wrapper = shallowMount(StockLocation, { global: mountOptions });
        const comp = wrapper.vm;
        await comp.$nextTick();

        // THEN
        expect(stockLocationServiceStub.retrieve).toHaveBeenCalledOnce();
        expect(comp.stockLocations[0]).toEqual(expect.objectContaining({ id: 123 }));
      });
    });
    describe('Handles', () => {
      let comp: StockLocationComponentType;

      beforeEach(async () => {
        const wrapper = shallowMount(StockLocation, { global: mountOptions });
        comp = wrapper.vm;
        await comp.$nextTick();
        stockLocationServiceStub.retrieve.mockReset();
        stockLocationServiceStub.retrieve.mockResolvedValue({ headers: {}, data: [] });
      });

      it('Should call delete service on confirmDelete', async () => {
        // GIVEN
        stockLocationServiceStub.delete.mockResolvedValue({});

        // WHEN
        comp.prepareRemove({ id: 123 });

        comp.removeStockLocation();
        await comp.$nextTick(); // clear components

        // THEN
        expect(stockLocationServiceStub.delete).toHaveBeenCalled();

        // THEN
        await comp.$nextTick(); // handle component clear watch
        expect(stockLocationServiceStub.retrieve).toHaveBeenCalledTimes(1);
      });
    });
  });
});
