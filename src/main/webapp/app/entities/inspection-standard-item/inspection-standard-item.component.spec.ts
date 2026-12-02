import { beforeEach, describe, expect, it, vi } from 'vitest';

import { type MountingOptions, shallowMount } from '@vue/test-utils';

import AlertService from '@/shared/alert/alert.service';

import InspectionStandardItem from './inspection-standard-item.vue';

type InspectionStandardItemComponentType = InstanceType<typeof InspectionStandardItem>;

const bModalStub = {
  render: () => {},
  methods: {
    hide: () => {},
    show: () => {},
  },
};

describe('Component Tests', () => {
  let alertService: AlertService;

  describe('InspectionStandardItem Management Component', () => {
    let inspectionStandardItemServiceStub: any;
    let mountOptions: MountingOptions<InspectionStandardItemComponentType>['global'];

    beforeEach(() => {
      inspectionStandardItemServiceStub = {
        retrieve: vi.fn(),
        delete: vi.fn(),
      };
      inspectionStandardItemServiceStub.retrieve.mockResolvedValue({ headers: {} });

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
          inspectionStandardItemService: () => inspectionStandardItemServiceStub,
        },
      };
    });

    describe('Mount', () => {
      it('Should call load all on init', async () => {
        // GIVEN
        inspectionStandardItemServiceStub.retrieve.mockResolvedValue({ headers: {}, data: [{ id: 123 }] });

        // WHEN
        const wrapper = shallowMount(InspectionStandardItem, { global: mountOptions });
        const comp = wrapper.vm;
        await comp.$nextTick();

        // THEN
        expect(inspectionStandardItemServiceStub.retrieve).toHaveBeenCalledOnce();
        expect(comp.inspectionStandardItems[0]).toEqual(expect.objectContaining({ id: 123 }));
      });
    });
    describe('Handles', () => {
      let comp: InspectionStandardItemComponentType;

      beforeEach(async () => {
        const wrapper = shallowMount(InspectionStandardItem, { global: mountOptions });
        comp = wrapper.vm;
        await comp.$nextTick();
        inspectionStandardItemServiceStub.retrieve.mockReset();
        inspectionStandardItemServiceStub.retrieve.mockResolvedValue({ headers: {}, data: [] });
      });

      it('Should call delete service on confirmDelete', async () => {
        // GIVEN
        inspectionStandardItemServiceStub.delete.mockResolvedValue({});

        // WHEN
        comp.prepareRemove({ id: 123 });

        comp.removeInspectionStandardItem();
        await comp.$nextTick(); // clear components

        // THEN
        expect(inspectionStandardItemServiceStub.delete).toHaveBeenCalled();

        // THEN
        await comp.$nextTick(); // handle component clear watch
        expect(inspectionStandardItemServiceStub.retrieve).toHaveBeenCalledTimes(1);
      });
    });
  });
});
