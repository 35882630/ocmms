import { beforeEach, describe, expect, it, vi } from 'vitest';

import { type MountingOptions, shallowMount } from '@vue/test-utils';

import AlertService from '@/shared/alert/alert.service';

import InspectionStandard from './inspection-standard.vue';

type InspectionStandardComponentType = InstanceType<typeof InspectionStandard>;

const bModalStub = {
  render: () => {},
  methods: {
    hide: () => {},
    show: () => {},
  },
};

describe('Component Tests', () => {
  let alertService: AlertService;

  describe('InspectionStandard Management Component', () => {
    let inspectionStandardServiceStub: any;
    let mountOptions: MountingOptions<InspectionStandardComponentType>['global'];

    beforeEach(() => {
      inspectionStandardServiceStub = {
        retrieve: vi.fn(),
        delete: vi.fn(),
      };
      inspectionStandardServiceStub.retrieve.mockResolvedValue({ headers: {} });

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
          inspectionStandardService: () => inspectionStandardServiceStub,
        },
      };
    });

    describe('Mount', () => {
      it('Should call load all on init', async () => {
        // GIVEN
        inspectionStandardServiceStub.retrieve.mockResolvedValue({ headers: {}, data: [{ id: 123 }] });

        // WHEN
        const wrapper = shallowMount(InspectionStandard, { global: mountOptions });
        const comp = wrapper.vm;
        await comp.$nextTick();

        // THEN
        expect(inspectionStandardServiceStub.retrieve).toHaveBeenCalledOnce();
        expect(comp.inspectionStandards[0]).toEqual(expect.objectContaining({ id: 123 }));
      });
    });
    describe('Handles', () => {
      let comp: InspectionStandardComponentType;

      beforeEach(async () => {
        const wrapper = shallowMount(InspectionStandard, { global: mountOptions });
        comp = wrapper.vm;
        await comp.$nextTick();
        inspectionStandardServiceStub.retrieve.mockReset();
        inspectionStandardServiceStub.retrieve.mockResolvedValue({ headers: {}, data: [] });
      });

      it('Should call delete service on confirmDelete', async () => {
        // GIVEN
        inspectionStandardServiceStub.delete.mockResolvedValue({});

        // WHEN
        comp.prepareRemove({ id: 123 });

        comp.removeInspectionStandard();
        await comp.$nextTick(); // clear components

        // THEN
        expect(inspectionStandardServiceStub.delete).toHaveBeenCalled();

        // THEN
        await comp.$nextTick(); // handle component clear watch
        expect(inspectionStandardServiceStub.retrieve).toHaveBeenCalledTimes(1);
      });
    });
  });
});
