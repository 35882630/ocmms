import { beforeEach, describe, expect, it, vi } from 'vitest';

import { type MountingOptions, shallowMount } from '@vue/test-utils';

import AlertService from '@/shared/alert/alert.service';

import HotWorkPermit from './hot-work-permit.vue';

type HotWorkPermitComponentType = InstanceType<typeof HotWorkPermit>;

const bModalStub = {
  render: () => {},
  methods: {
    hide: () => {},
    show: () => {},
  },
};

describe('Component Tests', () => {
  let alertService: AlertService;

  describe('HotWorkPermit Management Component', () => {
    let hotWorkPermitServiceStub: any;
    let mountOptions: MountingOptions<HotWorkPermitComponentType>['global'];

    beforeEach(() => {
      hotWorkPermitServiceStub = {
        retrieve: vi.fn(),
        delete: vi.fn(),
      };
      hotWorkPermitServiceStub.retrieve.mockResolvedValue({ headers: {} });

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
          hotWorkPermitService: () => hotWorkPermitServiceStub,
        },
      };
    });

    describe('Mount', () => {
      it('Should call load all on init', async () => {
        // GIVEN
        hotWorkPermitServiceStub.retrieve.mockResolvedValue({ headers: {}, data: [{ id: 123 }] });

        // WHEN
        const wrapper = shallowMount(HotWorkPermit, { global: mountOptions });
        const comp = wrapper.vm;
        await comp.$nextTick();

        // THEN
        expect(hotWorkPermitServiceStub.retrieve).toHaveBeenCalledOnce();
        expect(comp.hotWorkPermits[0]).toEqual(expect.objectContaining({ id: 123 }));
      });

      it('should calculate the sort attribute for an id', async () => {
        // WHEN
        const wrapper = shallowMount(HotWorkPermit, { global: mountOptions });
        const comp = wrapper.vm;
        await comp.$nextTick();

        // THEN
        expect(hotWorkPermitServiceStub.retrieve.mock.lastCall?.[0]).toMatchObject({
          sort: ['id,asc'],
        });
      });
    });
    describe('Handles', () => {
      let comp: HotWorkPermitComponentType;

      beforeEach(async () => {
        const wrapper = shallowMount(HotWorkPermit, { global: mountOptions });
        comp = wrapper.vm;
        await comp.$nextTick();
        hotWorkPermitServiceStub.retrieve.mockReset();
        hotWorkPermitServiceStub.retrieve.mockResolvedValue({ headers: {}, data: [] });
      });

      it('should load a page', async () => {
        // GIVEN
        hotWorkPermitServiceStub.retrieve.mockResolvedValue({ headers: {}, data: [{ id: 123 }] });

        // WHEN
        comp.page = 2;
        await comp.$nextTick();

        // THEN
        expect(hotWorkPermitServiceStub.retrieve).toHaveBeenCalled();
        expect(comp.hotWorkPermits[0]).toEqual(expect.objectContaining({ id: 123 }));
      });

      it('should not load a page if the page is the same as the previous page', () => {
        // WHEN
        comp.page = 1;

        // THEN
        expect(hotWorkPermitServiceStub.retrieve).not.toHaveBeenCalled();
      });

      it('should re-initialize the page', async () => {
        // GIVEN
        comp.page = 2;
        await comp.$nextTick();
        hotWorkPermitServiceStub.retrieve.mockReset();
        hotWorkPermitServiceStub.retrieve.mockResolvedValue({ headers: {}, data: [{ id: 123 }] });

        // WHEN
        comp.clear();
        await comp.$nextTick();

        // THEN
        expect(comp.page).toEqual(1);
        expect(hotWorkPermitServiceStub.retrieve).toHaveBeenCalledTimes(1);
        expect(comp.hotWorkPermits[0]).toEqual(expect.objectContaining({ id: 123 }));
      });

      it('should calculate the sort attribute for a non-id attribute', async () => {
        // WHEN
        comp.propOrder = 'name';
        await comp.$nextTick();

        // THEN
        expect(hotWorkPermitServiceStub.retrieve.mock.lastCall?.[0]).toMatchObject({
          sort: ['name,asc', 'id'],
        });
      });

      it('Should call delete service on confirmDelete', async () => {
        // GIVEN
        hotWorkPermitServiceStub.delete.mockResolvedValue({});

        // WHEN
        comp.prepareRemove({ id: 123 });

        comp.removeHotWorkPermit();
        await comp.$nextTick(); // clear components

        // THEN
        expect(hotWorkPermitServiceStub.delete).toHaveBeenCalled();

        // THEN
        await comp.$nextTick(); // handle component clear watch
        expect(hotWorkPermitServiceStub.retrieve).toHaveBeenCalledTimes(1);
      });
    });
  });
});
