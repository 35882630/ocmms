import { beforeEach, describe, expect, it, vi } from 'vitest';

import { type MountingOptions, shallowMount } from '@vue/test-utils';

import AlertService from '@/shared/alert/alert.service';

import MaintenanceStandardItem from './maintenance-standard-item.vue';

type MaintenanceStandardItemComponentType = InstanceType<typeof MaintenanceStandardItem>;

const bModalStub = {
  render: () => {},
  methods: {
    hide: () => {},
    show: () => {},
  },
};

describe('Component Tests', () => {
  let alertService: AlertService;

  describe('MaintenanceStandardItem Management Component', () => {
    let maintenanceStandardItemServiceStub: any;
    let mountOptions: MountingOptions<MaintenanceStandardItemComponentType>['global'];

    beforeEach(() => {
      maintenanceStandardItemServiceStub = {
        retrieve: vi.fn(),
        delete: vi.fn(),
      };
      maintenanceStandardItemServiceStub.retrieve.mockResolvedValue({ headers: {} });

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
          maintenanceStandardItemService: () => maintenanceStandardItemServiceStub,
        },
      };
    });

    describe('Mount', () => {
      it('Should call load all on init', async () => {
        // GIVEN
        maintenanceStandardItemServiceStub.retrieve.mockResolvedValue({ headers: {}, data: [{ id: 123 }] });

        // WHEN
        const wrapper = shallowMount(MaintenanceStandardItem, { global: mountOptions });
        const comp = wrapper.vm;
        await comp.$nextTick();

        // THEN
        expect(maintenanceStandardItemServiceStub.retrieve).toHaveBeenCalledOnce();
        expect(comp.maintenanceStandardItems[0]).toEqual(expect.objectContaining({ id: 123 }));
      });
    });
    describe('Handles', () => {
      let comp: MaintenanceStandardItemComponentType;

      beforeEach(async () => {
        const wrapper = shallowMount(MaintenanceStandardItem, { global: mountOptions });
        comp = wrapper.vm;
        await comp.$nextTick();
        maintenanceStandardItemServiceStub.retrieve.mockReset();
        maintenanceStandardItemServiceStub.retrieve.mockResolvedValue({ headers: {}, data: [] });
      });

      it('Should call delete service on confirmDelete', async () => {
        // GIVEN
        maintenanceStandardItemServiceStub.delete.mockResolvedValue({});

        // WHEN
        comp.prepareRemove({ id: 123 });

        comp.removeMaintenanceStandardItem();
        await comp.$nextTick(); // clear components

        // THEN
        expect(maintenanceStandardItemServiceStub.delete).toHaveBeenCalled();

        // THEN
        await comp.$nextTick(); // handle component clear watch
        expect(maintenanceStandardItemServiceStub.retrieve).toHaveBeenCalledTimes(1);
      });
    });
  });
});
