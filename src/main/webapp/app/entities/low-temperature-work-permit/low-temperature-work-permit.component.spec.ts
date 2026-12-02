import { beforeEach, describe, expect, it, vi } from 'vitest';

import { type MountingOptions, shallowMount } from '@vue/test-utils';

import AlertService from '@/shared/alert/alert.service';

import LowTemperatureWorkPermit from './low-temperature-work-permit.vue';

type LowTemperatureWorkPermitComponentType = InstanceType<typeof LowTemperatureWorkPermit>;

const bModalStub = {
  render: () => {},
  methods: {
    hide: () => {},
    show: () => {},
  },
};

describe('Component Tests', () => {
  let alertService: AlertService;

  describe('LowTemperatureWorkPermit Management Component', () => {
    let lowTemperatureWorkPermitServiceStub: any;
    let mountOptions: MountingOptions<LowTemperatureWorkPermitComponentType>['global'];

    beforeEach(() => {
      lowTemperatureWorkPermitServiceStub = {
        retrieve: vi.fn(),
        delete: vi.fn(),
      };
      lowTemperatureWorkPermitServiceStub.retrieve.mockResolvedValue({ headers: {} });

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
          lowTemperatureWorkPermitService: () => lowTemperatureWorkPermitServiceStub,
        },
      };
    });

    describe('Mount', () => {
      it('Should call load all on init', async () => {
        // GIVEN
        lowTemperatureWorkPermitServiceStub.retrieve.mockResolvedValue({ headers: {}, data: [{ id: 123 }] });

        // WHEN
        const wrapper = shallowMount(LowTemperatureWorkPermit, { global: mountOptions });
        const comp = wrapper.vm;
        await comp.$nextTick();

        // THEN
        expect(lowTemperatureWorkPermitServiceStub.retrieve).toHaveBeenCalledOnce();
        expect(comp.lowTemperatureWorkPermits[0]).toEqual(expect.objectContaining({ id: 123 }));
      });

      it('should calculate the sort attribute for an id', async () => {
        // WHEN
        const wrapper = shallowMount(LowTemperatureWorkPermit, { global: mountOptions });
        const comp = wrapper.vm;
        await comp.$nextTick();

        // THEN
        expect(lowTemperatureWorkPermitServiceStub.retrieve.mock.lastCall?.[0]).toMatchObject({
          sort: ['id,asc'],
        });
      });
    });
    describe('Handles', () => {
      let comp: LowTemperatureWorkPermitComponentType;

      beforeEach(async () => {
        const wrapper = shallowMount(LowTemperatureWorkPermit, { global: mountOptions });
        comp = wrapper.vm;
        await comp.$nextTick();
        lowTemperatureWorkPermitServiceStub.retrieve.mockReset();
        lowTemperatureWorkPermitServiceStub.retrieve.mockResolvedValue({ headers: {}, data: [] });
      });

      it('should load a page', async () => {
        // GIVEN
        lowTemperatureWorkPermitServiceStub.retrieve.mockResolvedValue({ headers: {}, data: [{ id: 123 }] });

        // WHEN
        comp.page = 2;
        await comp.$nextTick();

        // THEN
        expect(lowTemperatureWorkPermitServiceStub.retrieve).toHaveBeenCalled();
        expect(comp.lowTemperatureWorkPermits[0]).toEqual(expect.objectContaining({ id: 123 }));
      });

      it('should not load a page if the page is the same as the previous page', () => {
        // WHEN
        comp.page = 1;

        // THEN
        expect(lowTemperatureWorkPermitServiceStub.retrieve).not.toHaveBeenCalled();
      });

      it('should re-initialize the page', async () => {
        // GIVEN
        comp.page = 2;
        await comp.$nextTick();
        lowTemperatureWorkPermitServiceStub.retrieve.mockReset();
        lowTemperatureWorkPermitServiceStub.retrieve.mockResolvedValue({ headers: {}, data: [{ id: 123 }] });

        // WHEN
        comp.clear();
        await comp.$nextTick();

        // THEN
        expect(comp.page).toEqual(1);
        expect(lowTemperatureWorkPermitServiceStub.retrieve).toHaveBeenCalledTimes(1);
        expect(comp.lowTemperatureWorkPermits[0]).toEqual(expect.objectContaining({ id: 123 }));
      });

      it('should calculate the sort attribute for a non-id attribute', async () => {
        // WHEN
        comp.propOrder = 'name';
        await comp.$nextTick();

        // THEN
        expect(lowTemperatureWorkPermitServiceStub.retrieve.mock.lastCall?.[0]).toMatchObject({
          sort: ['name,asc', 'id'],
        });
      });

      it('Should call delete service on confirmDelete', async () => {
        // GIVEN
        lowTemperatureWorkPermitServiceStub.delete.mockResolvedValue({});

        // WHEN
        comp.prepareRemove({ id: 123 });

        comp.removeLowTemperatureWorkPermit();
        await comp.$nextTick(); // clear components

        // THEN
        expect(lowTemperatureWorkPermitServiceStub.delete).toHaveBeenCalled();

        // THEN
        await comp.$nextTick(); // handle component clear watch
        expect(lowTemperatureWorkPermitServiceStub.retrieve).toHaveBeenCalledTimes(1);
      });
    });
  });
});
