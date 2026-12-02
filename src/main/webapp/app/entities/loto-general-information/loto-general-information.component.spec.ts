import { beforeEach, describe, expect, it, vi } from 'vitest';

import { type MountingOptions, shallowMount } from '@vue/test-utils';

import AlertService from '@/shared/alert/alert.service';

import LotoGeneralInformation from './loto-general-information.vue';

type LotoGeneralInformationComponentType = InstanceType<typeof LotoGeneralInformation>;

const bModalStub = {
  render: () => {},
  methods: {
    hide: () => {},
    show: () => {},
  },
};

describe('Component Tests', () => {
  let alertService: AlertService;

  describe('LotoGeneralInformation Management Component', () => {
    let lotoGeneralInformationServiceStub: any;
    let mountOptions: MountingOptions<LotoGeneralInformationComponentType>['global'];

    beforeEach(() => {
      lotoGeneralInformationServiceStub = {
        retrieve: vi.fn(),
        delete: vi.fn(),
      };
      lotoGeneralInformationServiceStub.retrieve.mockResolvedValue({ headers: {} });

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
          lotoGeneralInformationService: () => lotoGeneralInformationServiceStub,
        },
      };
    });

    describe('Mount', () => {
      it('Should call load all on init', async () => {
        // GIVEN
        lotoGeneralInformationServiceStub.retrieve.mockResolvedValue({ headers: {}, data: [{ id: 123 }] });

        // WHEN
        const wrapper = shallowMount(LotoGeneralInformation, { global: mountOptions });
        const comp = wrapper.vm;
        await comp.$nextTick();

        // THEN
        expect(lotoGeneralInformationServiceStub.retrieve).toHaveBeenCalledOnce();
        expect(comp.lotoGeneralInformations[0]).toEqual(expect.objectContaining({ id: 123 }));
      });

      it('should calculate the sort attribute for an id', async () => {
        // WHEN
        const wrapper = shallowMount(LotoGeneralInformation, { global: mountOptions });
        const comp = wrapper.vm;
        await comp.$nextTick();

        // THEN
        expect(lotoGeneralInformationServiceStub.retrieve.mock.lastCall?.[0]).toMatchObject({
          sort: ['id,asc'],
        });
      });
    });
    describe('Handles', () => {
      let comp: LotoGeneralInformationComponentType;

      beforeEach(async () => {
        const wrapper = shallowMount(LotoGeneralInformation, { global: mountOptions });
        comp = wrapper.vm;
        await comp.$nextTick();
        lotoGeneralInformationServiceStub.retrieve.mockReset();
        lotoGeneralInformationServiceStub.retrieve.mockResolvedValue({ headers: {}, data: [] });
      });

      it('should load a page', async () => {
        // GIVEN
        lotoGeneralInformationServiceStub.retrieve.mockResolvedValue({ headers: {}, data: [{ id: 123 }] });

        // WHEN
        comp.page = 2;
        await comp.$nextTick();

        // THEN
        expect(lotoGeneralInformationServiceStub.retrieve).toHaveBeenCalled();
        expect(comp.lotoGeneralInformations[0]).toEqual(expect.objectContaining({ id: 123 }));
      });

      it('should not load a page if the page is the same as the previous page', () => {
        // WHEN
        comp.page = 1;

        // THEN
        expect(lotoGeneralInformationServiceStub.retrieve).not.toHaveBeenCalled();
      });

      it('should re-initialize the page', async () => {
        // GIVEN
        comp.page = 2;
        await comp.$nextTick();
        lotoGeneralInformationServiceStub.retrieve.mockReset();
        lotoGeneralInformationServiceStub.retrieve.mockResolvedValue({ headers: {}, data: [{ id: 123 }] });

        // WHEN
        comp.clear();
        await comp.$nextTick();

        // THEN
        expect(comp.page).toEqual(1);
        expect(lotoGeneralInformationServiceStub.retrieve).toHaveBeenCalledTimes(1);
        expect(comp.lotoGeneralInformations[0]).toEqual(expect.objectContaining({ id: 123 }));
      });

      it('should calculate the sort attribute for a non-id attribute', async () => {
        // WHEN
        comp.propOrder = 'name';
        await comp.$nextTick();

        // THEN
        expect(lotoGeneralInformationServiceStub.retrieve.mock.lastCall?.[0]).toMatchObject({
          sort: ['name,asc', 'id'],
        });
      });

      it('Should call delete service on confirmDelete', async () => {
        // GIVEN
        lotoGeneralInformationServiceStub.delete.mockResolvedValue({});

        // WHEN
        comp.prepareRemove({ id: 123 });

        comp.removeLotoGeneralInformation();
        await comp.$nextTick(); // clear components

        // THEN
        expect(lotoGeneralInformationServiceStub.delete).toHaveBeenCalled();

        // THEN
        await comp.$nextTick(); // handle component clear watch
        expect(lotoGeneralInformationServiceStub.retrieve).toHaveBeenCalledTimes(1);
      });
    });
  });
});
