import { beforeEach, describe, expect, it, vi } from 'vitest';

import { type MountingOptions, shallowMount } from '@vue/test-utils';

import AlertService from '@/shared/alert/alert.service';

import MaintenanceStandard from './maintenance-standard.vue';

type MaintenanceStandardComponentType = InstanceType<typeof MaintenanceStandard>;

const bModalStub = {
  render: () => {},
  methods: {
    hide: () => {},
    show: () => {},
  },
};

describe('Component Tests', () => {
  let alertService: AlertService;

  describe('MaintenanceStandard Management Component', () => {
    let maintenanceStandardServiceStub: any;
    let mountOptions: MountingOptions<MaintenanceStandardComponentType>['global'];

    beforeEach(() => {
      maintenanceStandardServiceStub = {
        retrieve: vi.fn(),
        delete: vi.fn(),
      };
      maintenanceStandardServiceStub.retrieve.mockResolvedValue({ headers: {} });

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
          maintenanceStandardService: () => maintenanceStandardServiceStub,
        },
      };
    });

    describe('Mount', () => {
      it('Should call load all on init', async () => {
        // GIVEN
        maintenanceStandardServiceStub.retrieve.mockResolvedValue({ headers: {}, data: [{ id: 123 }] });

        // WHEN
        const wrapper = shallowMount(MaintenanceStandard, { global: mountOptions });
        const comp = wrapper.vm;
        await comp.$nextTick();

        // THEN
        expect(maintenanceStandardServiceStub.retrieve).toHaveBeenCalledOnce();
        expect(comp.maintenanceStandards[0]).toEqual(expect.objectContaining({ id: 123 }));
      });
    });
    describe('Handles', () => {
      let comp: MaintenanceStandardComponentType;

      beforeEach(async () => {
        const wrapper = shallowMount(MaintenanceStandard, { global: mountOptions });
        comp = wrapper.vm;
        await comp.$nextTick();
        maintenanceStandardServiceStub.retrieve.mockReset();
        maintenanceStandardServiceStub.retrieve.mockResolvedValue({ headers: {}, data: [] });
      });

      it('Should call delete service on confirmDelete', async () => {
        // GIVEN
        maintenanceStandardServiceStub.delete.mockResolvedValue({});

        // WHEN
        comp.prepareRemove({ id: 123 });

        comp.removeMaintenanceStandard();
        await comp.$nextTick(); // clear components

        // THEN
        expect(maintenanceStandardServiceStub.delete).toHaveBeenCalled();

        // THEN
        await comp.$nextTick(); // handle component clear watch
        expect(maintenanceStandardServiceStub.retrieve).toHaveBeenCalledTimes(1);
      });
    });
  });
});
