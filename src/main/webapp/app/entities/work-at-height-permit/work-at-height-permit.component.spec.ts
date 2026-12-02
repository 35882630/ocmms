import { beforeEach, describe, expect, it, vi } from 'vitest';

import { type MountingOptions, shallowMount } from '@vue/test-utils';

import AlertService from '@/shared/alert/alert.service';

import WorkAtHeightPermit from './work-at-height-permit.vue';

type WorkAtHeightPermitComponentType = InstanceType<typeof WorkAtHeightPermit>;

const bModalStub = {
  render: () => {},
  methods: {
    hide: () => {},
    show: () => {},
  },
};

describe('Component Tests', () => {
  let alertService: AlertService;

  describe('WorkAtHeightPermit Management Component', () => {
    let workAtHeightPermitServiceStub: any;
    let mountOptions: MountingOptions<WorkAtHeightPermitComponentType>['global'];

    beforeEach(() => {
      workAtHeightPermitServiceStub = {
        retrieve: vi.fn(),
        delete: vi.fn(),
      };
      workAtHeightPermitServiceStub.retrieve.mockResolvedValue({ headers: {} });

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
          workAtHeightPermitService: () => workAtHeightPermitServiceStub,
        },
      };
    });

    describe('Mount', () => {
      it('Should call load all on init', async () => {
        // GIVEN
        workAtHeightPermitServiceStub.retrieve.mockResolvedValue({ headers: {}, data: [{ id: 123 }] });

        // WHEN
        const wrapper = shallowMount(WorkAtHeightPermit, { global: mountOptions });
        const comp = wrapper.vm;
        await comp.$nextTick();

        // THEN
        expect(workAtHeightPermitServiceStub.retrieve).toHaveBeenCalledOnce();
        expect(comp.workAtHeightPermits[0]).toEqual(expect.objectContaining({ id: 123 }));
      });

      it('should calculate the sort attribute for an id', async () => {
        // WHEN
        const wrapper = shallowMount(WorkAtHeightPermit, { global: mountOptions });
        const comp = wrapper.vm;
        await comp.$nextTick();

        // THEN
        expect(workAtHeightPermitServiceStub.retrieve.mock.lastCall?.[0]).toMatchObject({
          sort: ['id,asc'],
        });
      });
    });
    describe('Handles', () => {
      let comp: WorkAtHeightPermitComponentType;

      beforeEach(async () => {
        const wrapper = shallowMount(WorkAtHeightPermit, { global: mountOptions });
        comp = wrapper.vm;
        await comp.$nextTick();
        workAtHeightPermitServiceStub.retrieve.mockReset();
        workAtHeightPermitServiceStub.retrieve.mockResolvedValue({ headers: {}, data: [] });
      });

      it('should load a page', async () => {
        // GIVEN
        workAtHeightPermitServiceStub.retrieve.mockResolvedValue({ headers: {}, data: [{ id: 123 }] });

        // WHEN
        comp.page = 2;
        await comp.$nextTick();

        // THEN
        expect(workAtHeightPermitServiceStub.retrieve).toHaveBeenCalled();
        expect(comp.workAtHeightPermits[0]).toEqual(expect.objectContaining({ id: 123 }));
      });

      it('should not load a page if the page is the same as the previous page', () => {
        // WHEN
        comp.page = 1;

        // THEN
        expect(workAtHeightPermitServiceStub.retrieve).not.toHaveBeenCalled();
      });

      it('should re-initialize the page', async () => {
        // GIVEN
        comp.page = 2;
        await comp.$nextTick();
        workAtHeightPermitServiceStub.retrieve.mockReset();
        workAtHeightPermitServiceStub.retrieve.mockResolvedValue({ headers: {}, data: [{ id: 123 }] });

        // WHEN
        comp.clear();
        await comp.$nextTick();

        // THEN
        expect(comp.page).toEqual(1);
        expect(workAtHeightPermitServiceStub.retrieve).toHaveBeenCalledTimes(1);
        expect(comp.workAtHeightPermits[0]).toEqual(expect.objectContaining({ id: 123 }));
      });

      it('should calculate the sort attribute for a non-id attribute', async () => {
        // WHEN
        comp.propOrder = 'name';
        await comp.$nextTick();

        // THEN
        expect(workAtHeightPermitServiceStub.retrieve.mock.lastCall?.[0]).toMatchObject({
          sort: ['name,asc', 'id'],
        });
      });

      it('Should call delete service on confirmDelete', async () => {
        // GIVEN
        workAtHeightPermitServiceStub.delete.mockResolvedValue({});

        // WHEN
        comp.prepareRemove({ id: 123 });

        comp.removeWorkAtHeightPermit();
        await comp.$nextTick(); // clear components

        // THEN
        expect(workAtHeightPermitServiceStub.delete).toHaveBeenCalled();

        // THEN
        await comp.$nextTick(); // handle component clear watch
        expect(workAtHeightPermitServiceStub.retrieve).toHaveBeenCalledTimes(1);
      });
    });
  });
});
