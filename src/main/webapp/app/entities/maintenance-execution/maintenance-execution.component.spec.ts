import { beforeEach, describe, expect, it, vi } from 'vitest';

import { type MountingOptions, shallowMount } from '@vue/test-utils';

import AlertService from '@/shared/alert/alert.service';

import MaintenanceExecution from './maintenance-execution.vue';

type MaintenanceExecutionComponentType = InstanceType<typeof MaintenanceExecution>;

const bModalStub = {
  render: () => {},
  methods: {
    hide: () => {},
    show: () => {},
  },
};

describe('Component Tests', () => {
  let alertService: AlertService;

  describe('MaintenanceExecution Management Component', () => {
    let maintenanceExecutionServiceStub: any;
    let mountOptions: MountingOptions<MaintenanceExecutionComponentType>['global'];

    beforeEach(() => {
      maintenanceExecutionServiceStub = {
        retrieve: vi.fn(),
        delete: vi.fn(),
      };
      maintenanceExecutionServiceStub.retrieve.mockResolvedValue({ headers: {} });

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
          maintenanceExecutionService: () => maintenanceExecutionServiceStub,
        },
      };
    });

    describe('Mount', () => {
      it('Should call load all on init', async () => {
        // GIVEN
        maintenanceExecutionServiceStub.retrieve.mockResolvedValue({ headers: {}, data: [{ id: 123 }] });

        // WHEN
        const wrapper = shallowMount(MaintenanceExecution, { global: mountOptions });
        const comp = wrapper.vm;
        await comp.$nextTick();

        // THEN
        expect(maintenanceExecutionServiceStub.retrieve).toHaveBeenCalledOnce();
        expect(comp.maintenanceExecutions[0]).toEqual(expect.objectContaining({ id: 123 }));
      });
    });
    describe('Handles', () => {
      let comp: MaintenanceExecutionComponentType;

      beforeEach(async () => {
        const wrapper = shallowMount(MaintenanceExecution, { global: mountOptions });
        comp = wrapper.vm;
        await comp.$nextTick();
        maintenanceExecutionServiceStub.retrieve.mockReset();
        maintenanceExecutionServiceStub.retrieve.mockResolvedValue({ headers: {}, data: [] });
      });

      it('Should call delete service on confirmDelete', async () => {
        // GIVEN
        maintenanceExecutionServiceStub.delete.mockResolvedValue({});

        // WHEN
        comp.prepareRemove({ id: 123 });

        comp.removeMaintenanceExecution();
        await comp.$nextTick(); // clear components

        // THEN
        expect(maintenanceExecutionServiceStub.delete).toHaveBeenCalled();

        // THEN
        await comp.$nextTick(); // handle component clear watch
        expect(maintenanceExecutionServiceStub.retrieve).toHaveBeenCalledTimes(1);
      });
    });
  });
});
