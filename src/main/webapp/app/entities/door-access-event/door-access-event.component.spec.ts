import { beforeEach, describe, expect, it, vi } from 'vitest';

import { type MountingOptions, shallowMount } from '@vue/test-utils';

import AlertService from '@/shared/alert/alert.service';

import DoorAccessEvent from './door-access-event.vue';

type DoorAccessEventComponentType = InstanceType<typeof DoorAccessEvent>;

const bModalStub = {
  render: () => {},
  methods: {
    hide: () => {},
    show: () => {},
  },
};

describe('Component Tests', () => {
  let alertService: AlertService;

  describe('DoorAccessEvent Management Component', () => {
    let doorAccessEventServiceStub: any;
    let mountOptions: MountingOptions<DoorAccessEventComponentType>['global'];

    beforeEach(() => {
      doorAccessEventServiceStub = {
        retrieve: vi.fn(),
        delete: vi.fn(),
      };
      doorAccessEventServiceStub.retrieve.mockResolvedValue({ headers: {} });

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
          doorAccessEventService: () => doorAccessEventServiceStub,
        },
      };
    });

    describe('Mount', () => {
      it('Should call load all on init', async () => {
        // GIVEN
        doorAccessEventServiceStub.retrieve.mockResolvedValue({ headers: {}, data: [{ id: 123 }] });

        // WHEN
        const wrapper = shallowMount(DoorAccessEvent, { global: mountOptions });
        const comp = wrapper.vm;
        await comp.$nextTick();

        // THEN
        expect(doorAccessEventServiceStub.retrieve).toHaveBeenCalledOnce();
        expect(comp.doorAccessEvents[0]).toEqual(expect.objectContaining({ id: 123 }));
      });

      it('should calculate the sort attribute for an id', async () => {
        // WHEN
        const wrapper = shallowMount(DoorAccessEvent, { global: mountOptions });
        const comp = wrapper.vm;
        await comp.$nextTick();

        // THEN
        expect(doorAccessEventServiceStub.retrieve.mock.lastCall?.[0]).toMatchObject({
          sort: ['id,asc'],
        });
      });
    });
    describe('Handles', () => {
      let comp: DoorAccessEventComponentType;

      beforeEach(async () => {
        const wrapper = shallowMount(DoorAccessEvent, { global: mountOptions });
        comp = wrapper.vm;
        await comp.$nextTick();
        doorAccessEventServiceStub.retrieve.mockReset();
        doorAccessEventServiceStub.retrieve.mockResolvedValue({ headers: {}, data: [] });
      });

      it('should load a page', async () => {
        // GIVEN
        doorAccessEventServiceStub.retrieve.mockResolvedValue({ headers: {}, data: [{ id: 123 }] });

        // WHEN
        comp.page = 2;
        await comp.$nextTick();

        // THEN
        expect(doorAccessEventServiceStub.retrieve).toHaveBeenCalled();
        expect(comp.doorAccessEvents[0]).toEqual(expect.objectContaining({ id: 123 }));
      });

      it('should not load a page if the page is the same as the previous page', () => {
        // WHEN
        comp.page = 1;

        // THEN
        expect(doorAccessEventServiceStub.retrieve).not.toHaveBeenCalled();
      });

      it('should re-initialize the page', async () => {
        // GIVEN
        comp.page = 2;
        await comp.$nextTick();
        doorAccessEventServiceStub.retrieve.mockReset();
        doorAccessEventServiceStub.retrieve.mockResolvedValue({ headers: {}, data: [{ id: 123 }] });

        // WHEN
        comp.clear();
        await comp.$nextTick();

        // THEN
        expect(comp.page).toEqual(1);
        expect(doorAccessEventServiceStub.retrieve).toHaveBeenCalledTimes(1);
        expect(comp.doorAccessEvents[0]).toEqual(expect.objectContaining({ id: 123 }));
      });

      it('should calculate the sort attribute for a non-id attribute', async () => {
        // WHEN
        comp.propOrder = 'name';
        await comp.$nextTick();

        // THEN
        expect(doorAccessEventServiceStub.retrieve.mock.lastCall?.[0]).toMatchObject({
          sort: ['name,asc', 'id'],
        });
      });

      it('Should call delete service on confirmDelete', async () => {
        // GIVEN
        doorAccessEventServiceStub.delete.mockResolvedValue({});

        // WHEN
        comp.prepareRemove({ id: 123 });

        comp.removeDoorAccessEvent();
        await comp.$nextTick(); // clear components

        // THEN
        expect(doorAccessEventServiceStub.delete).toHaveBeenCalled();

        // THEN
        await comp.$nextTick(); // handle component clear watch
        expect(doorAccessEventServiceStub.retrieve).toHaveBeenCalledTimes(1);
      });
    });
  });
});
