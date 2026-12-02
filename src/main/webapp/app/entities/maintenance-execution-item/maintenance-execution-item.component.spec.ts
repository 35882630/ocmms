import { beforeEach, describe, expect, it, vi } from 'vitest';

import { type MountingOptions, shallowMount } from '@vue/test-utils';

import AlertService from '@/shared/alert/alert.service';

import MaintenanceExecutionItem from './maintenance-execution-item.vue';

type MaintenanceExecutionItemComponentType = InstanceType<typeof MaintenanceExecutionItem>;

const bModalStub = {
  render: () => {},
  methods: {
    hide: () => {},
    show: () => {},
  },
};

describe('Component Tests', () => {
  let alertService: AlertService;

  describe('MaintenanceExecutionItem Management Component', () => {
    let maintenanceExecutionItemServiceStub: any;
    let mountOptions: MountingOptions<MaintenanceExecutionItemComponentType>['global'];

    beforeEach(() => {
      maintenanceExecutionItemServiceStub = {
        retrieve: vi.fn(),
        delete: vi.fn(),
      };
      maintenanceExecutionItemServiceStub.retrieve.mockResolvedValue({ headers: {} });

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
          maintenanceExecutionItemService: () => maintenanceExecutionItemServiceStub,
        },
      };
    });

    describe('Mount', () => {
      it('Should call load all on init', async () => {
        // GIVEN
        maintenanceExecutionItemServiceStub.retrieve.mockResolvedValue({ headers: {}, data: [{ id: 123 }] });

        // WHEN
        const wrapper = shallowMount(MaintenanceExecutionItem, { global: mountOptions });
        const comp = wrapper.vm;
        await comp.$nextTick();

        // THEN
        expect(maintenanceExecutionItemServiceStub.retrieve).toHaveBeenCalledOnce();
        expect(comp.maintenanceExecutionItems[0]).toEqual(expect.objectContaining({ id: 123 }));
      });
    });
    describe('Handles', () => {
      let comp: MaintenanceExecutionItemComponentType;

      beforeEach(async () => {
        const wrapper = shallowMount(MaintenanceExecutionItem, { global: mountOptions });
        comp = wrapper.vm;
        await comp.$nextTick();
        maintenanceExecutionItemServiceStub.retrieve.mockReset();
        maintenanceExecutionItemServiceStub.retrieve.mockResolvedValue({ headers: {}, data: [] });
      });

      it('Should call delete service on confirmDelete', async () => {
        // GIVEN
        maintenanceExecutionItemServiceStub.delete.mockResolvedValue({});

        // WHEN
        comp.prepareRemove({ id: 123 });

        comp.removeMaintenanceExecutionItem();
        await comp.$nextTick(); // clear components

        // THEN
        expect(maintenanceExecutionItemServiceStub.delete).toHaveBeenCalled();

        // THEN
        await comp.$nextTick(); // handle component clear watch
        expect(maintenanceExecutionItemServiceStub.retrieve).toHaveBeenCalledTimes(1);
      });
    });
  });
});
