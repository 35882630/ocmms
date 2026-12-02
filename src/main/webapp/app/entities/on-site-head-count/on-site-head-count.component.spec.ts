import { beforeEach, describe, expect, it, vi } from 'vitest';

import { type MountingOptions, shallowMount } from '@vue/test-utils';

import AlertService from '@/shared/alert/alert.service';

import OnSiteHeadCount from './on-site-head-count.vue';

type OnSiteHeadCountComponentType = InstanceType<typeof OnSiteHeadCount>;

const bModalStub = {
  render: () => {},
  methods: {
    hide: () => {},
    show: () => {},
  },
};

describe('Component Tests', () => {
  let alertService: AlertService;

  describe('OnSiteHeadCount Management Component', () => {
    let onSiteHeadCountServiceStub: any;
    let mountOptions: MountingOptions<OnSiteHeadCountComponentType>['global'];

    beforeEach(() => {
      onSiteHeadCountServiceStub = {
        retrieve: vi.fn(),
        delete: vi.fn(),
      };
      onSiteHeadCountServiceStub.retrieve.mockResolvedValue({ headers: {} });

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
          onSiteHeadCountService: () => onSiteHeadCountServiceStub,
        },
      };
    });

    describe('Mount', () => {
      it('Should call load all on init', async () => {
        // GIVEN
        onSiteHeadCountServiceStub.retrieve.mockResolvedValue({ headers: {}, data: [{ id: 123 }] });

        // WHEN
        const wrapper = shallowMount(OnSiteHeadCount, { global: mountOptions });
        const comp = wrapper.vm;
        await comp.$nextTick();

        // THEN
        expect(onSiteHeadCountServiceStub.retrieve).toHaveBeenCalledOnce();
        expect(comp.onSiteHeadCounts[0]).toEqual(expect.objectContaining({ id: 123 }));
      });

      it('should calculate the sort attribute for an id', async () => {
        // WHEN
        const wrapper = shallowMount(OnSiteHeadCount, { global: mountOptions });
        const comp = wrapper.vm;
        await comp.$nextTick();

        // THEN
        expect(onSiteHeadCountServiceStub.retrieve.mock.lastCall?.[0]).toMatchObject({
          sort: ['id,asc'],
        });
      });
    });
    describe('Handles', () => {
      let comp: OnSiteHeadCountComponentType;

      beforeEach(async () => {
        const wrapper = shallowMount(OnSiteHeadCount, { global: mountOptions });
        comp = wrapper.vm;
        await comp.$nextTick();
        onSiteHeadCountServiceStub.retrieve.mockReset();
        onSiteHeadCountServiceStub.retrieve.mockResolvedValue({ headers: {}, data: [] });
      });

      it('should load a page', async () => {
        // GIVEN
        onSiteHeadCountServiceStub.retrieve.mockResolvedValue({ headers: {}, data: [{ id: 123 }] });

        // WHEN
        comp.page = 2;
        await comp.$nextTick();

        // THEN
        expect(onSiteHeadCountServiceStub.retrieve).toHaveBeenCalled();
        expect(comp.onSiteHeadCounts[0]).toEqual(expect.objectContaining({ id: 123 }));
      });

      it('should not load a page if the page is the same as the previous page', () => {
        // WHEN
        comp.page = 1;

        // THEN
        expect(onSiteHeadCountServiceStub.retrieve).not.toHaveBeenCalled();
      });

      it('should re-initialize the page', async () => {
        // GIVEN
        comp.page = 2;
        await comp.$nextTick();
        onSiteHeadCountServiceStub.retrieve.mockReset();
        onSiteHeadCountServiceStub.retrieve.mockResolvedValue({ headers: {}, data: [{ id: 123 }] });

        // WHEN
        comp.clear();
        await comp.$nextTick();

        // THEN
        expect(comp.page).toEqual(1);
        expect(onSiteHeadCountServiceStub.retrieve).toHaveBeenCalledTimes(1);
        expect(comp.onSiteHeadCounts[0]).toEqual(expect.objectContaining({ id: 123 }));
      });

      it('should calculate the sort attribute for a non-id attribute', async () => {
        // WHEN
        comp.propOrder = 'name';
        await comp.$nextTick();

        // THEN
        expect(onSiteHeadCountServiceStub.retrieve.mock.lastCall?.[0]).toMatchObject({
          sort: ['name,asc', 'id'],
        });
      });

      it('Should call delete service on confirmDelete', async () => {
        // GIVEN
        onSiteHeadCountServiceStub.delete.mockResolvedValue({});

        // WHEN
        comp.prepareRemove({ id: 123 });

        comp.removeOnSiteHeadCount();
        await comp.$nextTick(); // clear components

        // THEN
        expect(onSiteHeadCountServiceStub.delete).toHaveBeenCalled();

        // THEN
        await comp.$nextTick(); // handle component clear watch
        expect(onSiteHeadCountServiceStub.retrieve).toHaveBeenCalledTimes(1);
      });
    });
  });
});
