import { beforeEach, describe, expect, it, vi } from 'vitest';

import { type MountingOptions, shallowMount } from '@vue/test-utils';

import AlertService from '@/shared/alert/alert.service';

import OverhaulStandardStep from './overhaul-standard-step.vue';

type OverhaulStandardStepComponentType = InstanceType<typeof OverhaulStandardStep>;

const bModalStub = {
  render: () => {},
  methods: {
    hide: () => {},
    show: () => {},
  },
};

describe('Component Tests', () => {
  let alertService: AlertService;

  describe('OverhaulStandardStep Management Component', () => {
    let overhaulStandardStepServiceStub: any;
    let mountOptions: MountingOptions<OverhaulStandardStepComponentType>['global'];

    beforeEach(() => {
      overhaulStandardStepServiceStub = {
        retrieve: vi.fn(),
        delete: vi.fn(),
      };
      overhaulStandardStepServiceStub.retrieve.mockResolvedValue({ headers: {} });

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
          overhaulStandardStepService: () => overhaulStandardStepServiceStub,
        },
      };
    });

    describe('Mount', () => {
      it('Should call load all on init', async () => {
        // GIVEN
        overhaulStandardStepServiceStub.retrieve.mockResolvedValue({ headers: {}, data: [{ id: 123 }] });

        // WHEN
        const wrapper = shallowMount(OverhaulStandardStep, { global: mountOptions });
        const comp = wrapper.vm;
        await comp.$nextTick();

        // THEN
        expect(overhaulStandardStepServiceStub.retrieve).toHaveBeenCalledOnce();
        expect(comp.overhaulStandardSteps[0]).toEqual(expect.objectContaining({ id: 123 }));
      });
    });
    describe('Handles', () => {
      let comp: OverhaulStandardStepComponentType;

      beforeEach(async () => {
        const wrapper = shallowMount(OverhaulStandardStep, { global: mountOptions });
        comp = wrapper.vm;
        await comp.$nextTick();
        overhaulStandardStepServiceStub.retrieve.mockReset();
        overhaulStandardStepServiceStub.retrieve.mockResolvedValue({ headers: {}, data: [] });
      });

      it('Should call delete service on confirmDelete', async () => {
        // GIVEN
        overhaulStandardStepServiceStub.delete.mockResolvedValue({});

        // WHEN
        comp.prepareRemove({ id: 123 });

        comp.removeOverhaulStandardStep();
        await comp.$nextTick(); // clear components

        // THEN
        expect(overhaulStandardStepServiceStub.delete).toHaveBeenCalled();

        // THEN
        await comp.$nextTick(); // handle component clear watch
        expect(overhaulStandardStepServiceStub.retrieve).toHaveBeenCalledTimes(1);
      });
    });
  });
});
