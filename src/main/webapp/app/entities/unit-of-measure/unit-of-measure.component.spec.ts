import { beforeEach, describe, expect, it, vi } from 'vitest';

import { type MountingOptions, shallowMount } from '@vue/test-utils';

import AlertService from '@/shared/alert/alert.service';

import UnitOfMeasure from './unit-of-measure.vue';

type UnitOfMeasureComponentType = InstanceType<typeof UnitOfMeasure>;

const bModalStub = {
  render: () => {},
  methods: {
    hide: () => {},
    show: () => {},
  },
};

describe('Component Tests', () => {
  let alertService: AlertService;

  describe('UnitOfMeasure Management Component', () => {
    let unitOfMeasureServiceStub: any;
    let mountOptions: MountingOptions<UnitOfMeasureComponentType>['global'];

    beforeEach(() => {
      unitOfMeasureServiceStub = {
        retrieve: vi.fn(),
        delete: vi.fn(),
      };
      unitOfMeasureServiceStub.retrieve.mockResolvedValue({ headers: {} });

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
          unitOfMeasureService: () => unitOfMeasureServiceStub,
        },
      };
    });

    describe('Mount', () => {
      it('Should call load all on init', async () => {
        // GIVEN
        unitOfMeasureServiceStub.retrieve.mockResolvedValue({ headers: {}, data: [{ id: 123 }] });

        // WHEN
        const wrapper = shallowMount(UnitOfMeasure, { global: mountOptions });
        const comp = wrapper.vm;
        await comp.$nextTick();

        // THEN
        expect(unitOfMeasureServiceStub.retrieve).toHaveBeenCalledOnce();
        expect(comp.unitOfMeasures[0]).toEqual(expect.objectContaining({ id: 123 }));
      });

      it('should calculate the sort attribute for an id', async () => {
        // WHEN
        const wrapper = shallowMount(UnitOfMeasure, { global: mountOptions });
        const comp = wrapper.vm;
        await comp.$nextTick();

        // THEN
        expect(unitOfMeasureServiceStub.retrieve.mock.lastCall?.[0]).toMatchObject({
          sort: ['id,asc'],
        });
      });
    });
    describe('Handles', () => {
      let comp: UnitOfMeasureComponentType;

      beforeEach(async () => {
        const wrapper = shallowMount(UnitOfMeasure, { global: mountOptions });
        comp = wrapper.vm;
        await comp.$nextTick();
        unitOfMeasureServiceStub.retrieve.mockReset();
        unitOfMeasureServiceStub.retrieve.mockResolvedValue({ headers: {}, data: [] });
      });

      it('should load a page', async () => {
        // GIVEN
        unitOfMeasureServiceStub.retrieve.mockResolvedValue({ headers: {}, data: [{ id: 123 }] });

        // WHEN
        comp.page = 2;
        await comp.$nextTick();

        // THEN
        expect(unitOfMeasureServiceStub.retrieve).toHaveBeenCalled();
        expect(comp.unitOfMeasures[0]).toEqual(expect.objectContaining({ id: 123 }));
      });

      it('should not load a page if the page is the same as the previous page', () => {
        // WHEN
        comp.page = 1;

        // THEN
        expect(unitOfMeasureServiceStub.retrieve).not.toHaveBeenCalled();
      });

      it('should re-initialize the page', async () => {
        // GIVEN
        comp.page = 2;
        await comp.$nextTick();
        unitOfMeasureServiceStub.retrieve.mockReset();
        unitOfMeasureServiceStub.retrieve.mockResolvedValue({ headers: {}, data: [{ id: 123 }] });

        // WHEN
        comp.clear();
        await comp.$nextTick();

        // THEN
        expect(comp.page).toEqual(1);
        expect(unitOfMeasureServiceStub.retrieve).toHaveBeenCalledTimes(1);
        expect(comp.unitOfMeasures[0]).toEqual(expect.objectContaining({ id: 123 }));
      });

      it('should calculate the sort attribute for a non-id attribute', async () => {
        // WHEN
        comp.propOrder = 'name';
        await comp.$nextTick();

        // THEN
        expect(unitOfMeasureServiceStub.retrieve.mock.lastCall?.[0]).toMatchObject({
          sort: ['name,asc', 'id'],
        });
      });

      it('Should call delete service on confirmDelete', async () => {
        // GIVEN
        unitOfMeasureServiceStub.delete.mockResolvedValue({});

        // WHEN
        comp.prepareRemove({ id: 123 });

        comp.removeUnitOfMeasure();
        await comp.$nextTick(); // clear components

        // THEN
        expect(unitOfMeasureServiceStub.delete).toHaveBeenCalled();

        // THEN
        await comp.$nextTick(); // handle component clear watch
        expect(unitOfMeasureServiceStub.retrieve).toHaveBeenCalledTimes(1);
      });
    });
  });
});
