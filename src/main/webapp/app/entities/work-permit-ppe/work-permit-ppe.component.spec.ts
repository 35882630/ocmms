import { beforeEach, describe, expect, it, vi } from 'vitest';

import { type MountingOptions, shallowMount } from '@vue/test-utils';

import AlertService from '@/shared/alert/alert.service';

import WorkPermitPpe from './work-permit-ppe.vue';

type WorkPermitPpeComponentType = InstanceType<typeof WorkPermitPpe>;

const bModalStub = {
  render: () => {},
  methods: {
    hide: () => {},
    show: () => {},
  },
};

describe('Component Tests', () => {
  let alertService: AlertService;

  describe('WorkPermitPpe Management Component', () => {
    let workPermitPpeServiceStub: any;
    let mountOptions: MountingOptions<WorkPermitPpeComponentType>['global'];

    beforeEach(() => {
      workPermitPpeServiceStub = {
        retrieve: vi.fn(),
        delete: vi.fn(),
      };
      workPermitPpeServiceStub.retrieve.mockResolvedValue({ headers: {} });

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
          workPermitPpeService: () => workPermitPpeServiceStub,
        },
      };
    });

    describe('Mount', () => {
      it('Should call load all on init', async () => {
        // GIVEN
        workPermitPpeServiceStub.retrieve.mockResolvedValue({ headers: {}, data: [{ id: 123 }] });

        // WHEN
        const wrapper = shallowMount(WorkPermitPpe, { global: mountOptions });
        const comp = wrapper.vm;
        await comp.$nextTick();

        // THEN
        expect(workPermitPpeServiceStub.retrieve).toHaveBeenCalledOnce();
        expect(comp.workPermitPpes[0]).toEqual(expect.objectContaining({ id: 123 }));
      });

      it('should calculate the sort attribute for an id', async () => {
        // WHEN
        const wrapper = shallowMount(WorkPermitPpe, { global: mountOptions });
        const comp = wrapper.vm;
        await comp.$nextTick();

        // THEN
        expect(workPermitPpeServiceStub.retrieve.mock.lastCall?.[0]).toMatchObject({
          sort: ['id,asc'],
        });
      });
    });
    describe('Handles', () => {
      let comp: WorkPermitPpeComponentType;

      beforeEach(async () => {
        const wrapper = shallowMount(WorkPermitPpe, { global: mountOptions });
        comp = wrapper.vm;
        await comp.$nextTick();
        workPermitPpeServiceStub.retrieve.mockReset();
        workPermitPpeServiceStub.retrieve.mockResolvedValue({ headers: {}, data: [] });
      });

      it('should load a page', async () => {
        // GIVEN
        workPermitPpeServiceStub.retrieve.mockResolvedValue({ headers: {}, data: [{ id: 123 }] });

        // WHEN
        comp.page = 2;
        await comp.$nextTick();

        // THEN
        expect(workPermitPpeServiceStub.retrieve).toHaveBeenCalled();
        expect(comp.workPermitPpes[0]).toEqual(expect.objectContaining({ id: 123 }));
      });

      it('should not load a page if the page is the same as the previous page', () => {
        // WHEN
        comp.page = 1;

        // THEN
        expect(workPermitPpeServiceStub.retrieve).not.toHaveBeenCalled();
      });

      it('should re-initialize the page', async () => {
        // GIVEN
        comp.page = 2;
        await comp.$nextTick();
        workPermitPpeServiceStub.retrieve.mockReset();
        workPermitPpeServiceStub.retrieve.mockResolvedValue({ headers: {}, data: [{ id: 123 }] });

        // WHEN
        comp.clear();
        await comp.$nextTick();

        // THEN
        expect(comp.page).toEqual(1);
        expect(workPermitPpeServiceStub.retrieve).toHaveBeenCalledTimes(1);
        expect(comp.workPermitPpes[0]).toEqual(expect.objectContaining({ id: 123 }));
      });

      it('should calculate the sort attribute for a non-id attribute', async () => {
        // WHEN
        comp.propOrder = 'name';
        await comp.$nextTick();

        // THEN
        expect(workPermitPpeServiceStub.retrieve.mock.lastCall?.[0]).toMatchObject({
          sort: ['name,asc', 'id'],
        });
      });

      it('Should call delete service on confirmDelete', async () => {
        // GIVEN
        workPermitPpeServiceStub.delete.mockResolvedValue({});

        // WHEN
        comp.prepareRemove({ id: 123 });

        comp.removeWorkPermitPpe();
        await comp.$nextTick(); // clear components

        // THEN
        expect(workPermitPpeServiceStub.delete).toHaveBeenCalled();

        // THEN
        await comp.$nextTick(); // handle component clear watch
        expect(workPermitPpeServiceStub.retrieve).toHaveBeenCalledTimes(1);
      });
    });
  });
});
