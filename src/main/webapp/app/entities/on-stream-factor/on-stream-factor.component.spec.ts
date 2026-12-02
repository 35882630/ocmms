import { beforeEach, describe, expect, it, vi } from 'vitest';

import { type MountingOptions, shallowMount } from '@vue/test-utils';

import AlertService from '@/shared/alert/alert.service';

import OnStreamFactor from './on-stream-factor.vue';

type OnStreamFactorComponentType = InstanceType<typeof OnStreamFactor>;

const bModalStub = {
  render: () => {},
  methods: {
    hide: () => {},
    show: () => {},
  },
};

describe('Component Tests', () => {
  let alertService: AlertService;

  describe('OnStreamFactor Management Component', () => {
    let onStreamFactorServiceStub: any;
    let mountOptions: MountingOptions<OnStreamFactorComponentType>['global'];

    beforeEach(() => {
      onStreamFactorServiceStub = {
        retrieve: vi.fn(),
        delete: vi.fn(),
      };
      onStreamFactorServiceStub.retrieve.mockResolvedValue({ headers: {} });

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
          onStreamFactorService: () => onStreamFactorServiceStub,
        },
      };
    });

    describe('Mount', () => {
      it('Should call load all on init', async () => {
        // GIVEN
        onStreamFactorServiceStub.retrieve.mockResolvedValue({ headers: {}, data: [{ id: 123 }] });

        // WHEN
        const wrapper = shallowMount(OnStreamFactor, { global: mountOptions });
        const comp = wrapper.vm;
        await comp.$nextTick();

        // THEN
        expect(onStreamFactorServiceStub.retrieve).toHaveBeenCalledOnce();
        expect(comp.onStreamFactors[0]).toEqual(expect.objectContaining({ id: 123 }));
      });

      it('should calculate the sort attribute for an id', async () => {
        // WHEN
        const wrapper = shallowMount(OnStreamFactor, { global: mountOptions });
        const comp = wrapper.vm;
        await comp.$nextTick();

        // THEN
        expect(onStreamFactorServiceStub.retrieve.mock.lastCall?.[0]).toMatchObject({
          sort: ['id,asc'],
        });
      });
    });
    describe('Handles', () => {
      let comp: OnStreamFactorComponentType;

      beforeEach(async () => {
        const wrapper = shallowMount(OnStreamFactor, { global: mountOptions });
        comp = wrapper.vm;
        await comp.$nextTick();
        onStreamFactorServiceStub.retrieve.mockReset();
        onStreamFactorServiceStub.retrieve.mockResolvedValue({ headers: {}, data: [] });
      });

      it('should load a page', async () => {
        // GIVEN
        onStreamFactorServiceStub.retrieve.mockResolvedValue({ headers: {}, data: [{ id: 123 }] });

        // WHEN
        comp.page = 2;
        await comp.$nextTick();

        // THEN
        expect(onStreamFactorServiceStub.retrieve).toHaveBeenCalled();
        expect(comp.onStreamFactors[0]).toEqual(expect.objectContaining({ id: 123 }));
      });

      it('should not load a page if the page is the same as the previous page', () => {
        // WHEN
        comp.page = 1;

        // THEN
        expect(onStreamFactorServiceStub.retrieve).not.toHaveBeenCalled();
      });

      it('should re-initialize the page', async () => {
        // GIVEN
        comp.page = 2;
        await comp.$nextTick();
        onStreamFactorServiceStub.retrieve.mockReset();
        onStreamFactorServiceStub.retrieve.mockResolvedValue({ headers: {}, data: [{ id: 123 }] });

        // WHEN
        comp.clear();
        await comp.$nextTick();

        // THEN
        expect(comp.page).toEqual(1);
        expect(onStreamFactorServiceStub.retrieve).toHaveBeenCalledTimes(1);
        expect(comp.onStreamFactors[0]).toEqual(expect.objectContaining({ id: 123 }));
      });

      it('should calculate the sort attribute for a non-id attribute', async () => {
        // WHEN
        comp.propOrder = 'name';
        await comp.$nextTick();

        // THEN
        expect(onStreamFactorServiceStub.retrieve.mock.lastCall?.[0]).toMatchObject({
          sort: ['name,asc', 'id'],
        });
      });

      it('Should call delete service on confirmDelete', async () => {
        // GIVEN
        onStreamFactorServiceStub.delete.mockResolvedValue({});

        // WHEN
        comp.prepareRemove({ id: 123 });

        comp.removeOnStreamFactor();
        await comp.$nextTick(); // clear components

        // THEN
        expect(onStreamFactorServiceStub.delete).toHaveBeenCalled();

        // THEN
        await comp.$nextTick(); // handle component clear watch
        expect(onStreamFactorServiceStub.retrieve).toHaveBeenCalledTimes(1);
      });
    });
  });
});
