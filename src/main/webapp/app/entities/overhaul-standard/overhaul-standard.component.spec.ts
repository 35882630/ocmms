import { beforeEach, describe, expect, it, vi } from 'vitest';

import { type MountingOptions, shallowMount } from '@vue/test-utils';

import AlertService from '@/shared/alert/alert.service';

import OverhaulStandard from './overhaul-standard.vue';

type OverhaulStandardComponentType = InstanceType<typeof OverhaulStandard>;

const bModalStub = {
  render: () => {},
  methods: {
    hide: () => {},
    show: () => {},
  },
};

describe('Component Tests', () => {
  let alertService: AlertService;

  describe('OverhaulStandard Management Component', () => {
    let overhaulStandardServiceStub: any;
    let mountOptions: MountingOptions<OverhaulStandardComponentType>['global'];

    beforeEach(() => {
      overhaulStandardServiceStub = {
        retrieve: vi.fn(),
        delete: vi.fn(),
      };
      overhaulStandardServiceStub.retrieve.mockResolvedValue({ headers: {} });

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
          overhaulStandardService: () => overhaulStandardServiceStub,
        },
      };
    });

    describe('Mount', () => {
      it('Should call load all on init', async () => {
        // GIVEN
        overhaulStandardServiceStub.retrieve.mockResolvedValue({ headers: {}, data: [{ id: 123 }] });

        // WHEN
        const wrapper = shallowMount(OverhaulStandard, { global: mountOptions });
        const comp = wrapper.vm;
        await comp.$nextTick();

        // THEN
        expect(overhaulStandardServiceStub.retrieve).toHaveBeenCalledOnce();
        expect(comp.overhaulStandards[0]).toEqual(expect.objectContaining({ id: 123 }));
      });
    });
    describe('Handles', () => {
      let comp: OverhaulStandardComponentType;

      beforeEach(async () => {
        const wrapper = shallowMount(OverhaulStandard, { global: mountOptions });
        comp = wrapper.vm;
        await comp.$nextTick();
        overhaulStandardServiceStub.retrieve.mockReset();
        overhaulStandardServiceStub.retrieve.mockResolvedValue({ headers: {}, data: [] });
      });

      it('Should call delete service on confirmDelete', async () => {
        // GIVEN
        overhaulStandardServiceStub.delete.mockResolvedValue({});

        // WHEN
        comp.prepareRemove({ id: 123 });

        comp.removeOverhaulStandard();
        await comp.$nextTick(); // clear components

        // THEN
        expect(overhaulStandardServiceStub.delete).toHaveBeenCalled();

        // THEN
        await comp.$nextTick(); // handle component clear watch
        expect(overhaulStandardServiceStub.retrieve).toHaveBeenCalledTimes(1);
      });
    });
  });
});
