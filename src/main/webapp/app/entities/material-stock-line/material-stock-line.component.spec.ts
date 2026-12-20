import { beforeEach, describe, expect, it, vi } from 'vitest';

import { type MountingOptions, shallowMount } from '@vue/test-utils';

import AlertService from '@/shared/alert/alert.service';

import MaterialStockLine from './material-stock-line.vue';

type MaterialStockLineComponentType = InstanceType<typeof MaterialStockLine>;

const bModalStub = {
  render: () => {},
  methods: {
    hide: () => {},
    show: () => {},
  },
};

describe('Component Tests', () => {
  let alertService: AlertService;

  describe('MaterialStockLine Management Component', () => {
    let materialStockLineServiceStub: any;
    let mountOptions: MountingOptions<MaterialStockLineComponentType>['global'];

    beforeEach(() => {
      materialStockLineServiceStub = {
        retrieve: vi.fn(),
        delete: vi.fn(),
      };
      materialStockLineServiceStub.retrieve.mockResolvedValue({ headers: {} });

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
          materialStockLineService: () => materialStockLineServiceStub,
        },
      };
    });

    describe('Mount', () => {
      it('Should call load all on init', async () => {
        // GIVEN
        materialStockLineServiceStub.retrieve.mockResolvedValue({ headers: {}, data: [{ id: 123 }] });

        // WHEN
        const wrapper = shallowMount(MaterialStockLine, { global: mountOptions });
        const comp = wrapper.vm;
        await comp.$nextTick();

        // THEN
        expect(materialStockLineServiceStub.retrieve).toHaveBeenCalledOnce();
        expect(comp.materialStockLines[0]).toEqual(expect.objectContaining({ id: 123 }));
      });
    });
    describe('Handles', () => {
      let comp: MaterialStockLineComponentType;

      beforeEach(async () => {
        const wrapper = shallowMount(MaterialStockLine, { global: mountOptions });
        comp = wrapper.vm;
        await comp.$nextTick();
        materialStockLineServiceStub.retrieve.mockReset();
        materialStockLineServiceStub.retrieve.mockResolvedValue({ headers: {}, data: [] });
      });

      it('Should call delete service on confirmDelete', async () => {
        // GIVEN
        materialStockLineServiceStub.delete.mockResolvedValue({});

        // WHEN
        comp.prepareRemove({ id: 123 });

        comp.removeMaterialStockLine();
        await comp.$nextTick(); // clear components

        // THEN
        expect(materialStockLineServiceStub.delete).toHaveBeenCalled();

        // THEN
        await comp.$nextTick(); // handle component clear watch
        expect(materialStockLineServiceStub.retrieve).toHaveBeenCalledTimes(1);
      });
    });
  });
});
