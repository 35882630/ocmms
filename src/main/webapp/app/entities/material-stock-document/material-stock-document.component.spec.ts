import { beforeEach, describe, expect, it, vi } from 'vitest';

import { type MountingOptions, shallowMount } from '@vue/test-utils';

import AlertService from '@/shared/alert/alert.service';

import MaterialStockDocument from './material-stock-document.vue';

type MaterialStockDocumentComponentType = InstanceType<typeof MaterialStockDocument>;

const bModalStub = {
  render: () => {},
  methods: {
    hide: () => {},
    show: () => {},
  },
};

describe('Component Tests', () => {
  let alertService: AlertService;

  describe('MaterialStockDocument Management Component', () => {
    let materialStockDocumentServiceStub: any;
    let mountOptions: MountingOptions<MaterialStockDocumentComponentType>['global'];

    beforeEach(() => {
      materialStockDocumentServiceStub = {
        retrieve: vi.fn(),
        delete: vi.fn(),
      };
      materialStockDocumentServiceStub.retrieve.mockResolvedValue({ headers: {} });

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
          materialStockDocumentService: () => materialStockDocumentServiceStub,
        },
      };
    });

    describe('Mount', () => {
      it('Should call load all on init', async () => {
        // GIVEN
        materialStockDocumentServiceStub.retrieve.mockResolvedValue({ headers: {}, data: [{ id: 123 }] });

        // WHEN
        const wrapper = shallowMount(MaterialStockDocument, { global: mountOptions });
        const comp = wrapper.vm;
        await comp.$nextTick();

        // THEN
        expect(materialStockDocumentServiceStub.retrieve).toHaveBeenCalledOnce();
        expect(comp.materialStockDocuments[0]).toEqual(expect.objectContaining({ id: 123 }));
      });
    });
    describe('Handles', () => {
      let comp: MaterialStockDocumentComponentType;

      beforeEach(async () => {
        const wrapper = shallowMount(MaterialStockDocument, { global: mountOptions });
        comp = wrapper.vm;
        await comp.$nextTick();
        materialStockDocumentServiceStub.retrieve.mockReset();
        materialStockDocumentServiceStub.retrieve.mockResolvedValue({ headers: {}, data: [] });
      });

      it('Should call delete service on confirmDelete', async () => {
        // GIVEN
        materialStockDocumentServiceStub.delete.mockResolvedValue({});

        // WHEN
        comp.prepareRemove({ id: 123 });

        comp.removeMaterialStockDocument();
        await comp.$nextTick(); // clear components

        // THEN
        expect(materialStockDocumentServiceStub.delete).toHaveBeenCalled();

        // THEN
        await comp.$nextTick(); // handle component clear watch
        expect(materialStockDocumentServiceStub.retrieve).toHaveBeenCalledTimes(1);
      });
    });
  });
});
