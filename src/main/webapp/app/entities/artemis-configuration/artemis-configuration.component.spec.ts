import { beforeEach, describe, expect, it, vi } from 'vitest';

import { type MountingOptions, shallowMount } from '@vue/test-utils';

import AlertService from '@/shared/alert/alert.service';

import ArtemisConfiguration from './artemis-configuration.vue';

type ArtemisConfigurationComponentType = InstanceType<typeof ArtemisConfiguration>;

const bModalStub = {
  render: () => {},
  methods: {
    hide: () => {},
    show: () => {},
  },
};

describe('Component Tests', () => {
  let alertService: AlertService;

  describe('ArtemisConfiguration Management Component', () => {
    let artemisConfigurationServiceStub: any;
    let mountOptions: MountingOptions<ArtemisConfigurationComponentType>['global'];

    beforeEach(() => {
      artemisConfigurationServiceStub = {
        retrieve: vi.fn(),
        delete: vi.fn(),
      };
      artemisConfigurationServiceStub.retrieve.mockResolvedValue({ headers: {} });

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
          artemisConfigurationService: () => artemisConfigurationServiceStub,
        },
      };
    });

    describe('Mount', () => {
      it('Should call load all on init', async () => {
        // GIVEN
        artemisConfigurationServiceStub.retrieve.mockResolvedValue({ headers: {}, data: [{ id: 123 }] });

        // WHEN
        const wrapper = shallowMount(ArtemisConfiguration, { global: mountOptions });
        const comp = wrapper.vm;
        await comp.$nextTick();

        // THEN
        expect(artemisConfigurationServiceStub.retrieve).toHaveBeenCalledOnce();
        expect(comp.artemisConfigurations[0]).toEqual(expect.objectContaining({ id: 123 }));
      });

      it('should calculate the sort attribute for an id', async () => {
        // WHEN
        const wrapper = shallowMount(ArtemisConfiguration, { global: mountOptions });
        const comp = wrapper.vm;
        await comp.$nextTick();

        // THEN
        expect(artemisConfigurationServiceStub.retrieve.mock.lastCall?.[0]).toMatchObject({
          sort: ['id,asc'],
        });
      });
    });
    describe('Handles', () => {
      let comp: ArtemisConfigurationComponentType;

      beforeEach(async () => {
        const wrapper = shallowMount(ArtemisConfiguration, { global: mountOptions });
        comp = wrapper.vm;
        await comp.$nextTick();
        artemisConfigurationServiceStub.retrieve.mockReset();
        artemisConfigurationServiceStub.retrieve.mockResolvedValue({ headers: {}, data: [] });
      });

      it('should load a page', async () => {
        // GIVEN
        artemisConfigurationServiceStub.retrieve.mockResolvedValue({ headers: {}, data: [{ id: 123 }] });

        // WHEN
        comp.page = 2;
        await comp.$nextTick();

        // THEN
        expect(artemisConfigurationServiceStub.retrieve).toHaveBeenCalled();
        expect(comp.artemisConfigurations[0]).toEqual(expect.objectContaining({ id: 123 }));
      });

      it('should not load a page if the page is the same as the previous page', () => {
        // WHEN
        comp.page = 1;

        // THEN
        expect(artemisConfigurationServiceStub.retrieve).not.toHaveBeenCalled();
      });

      it('should re-initialize the page', async () => {
        // GIVEN
        comp.page = 2;
        await comp.$nextTick();
        artemisConfigurationServiceStub.retrieve.mockReset();
        artemisConfigurationServiceStub.retrieve.mockResolvedValue({ headers: {}, data: [{ id: 123 }] });

        // WHEN
        comp.clear();
        await comp.$nextTick();

        // THEN
        expect(comp.page).toEqual(1);
        expect(artemisConfigurationServiceStub.retrieve).toHaveBeenCalledTimes(1);
        expect(comp.artemisConfigurations[0]).toEqual(expect.objectContaining({ id: 123 }));
      });

      it('should calculate the sort attribute for a non-id attribute', async () => {
        // WHEN
        comp.propOrder = 'name';
        await comp.$nextTick();

        // THEN
        expect(artemisConfigurationServiceStub.retrieve.mock.lastCall?.[0]).toMatchObject({
          sort: ['name,asc', 'id'],
        });
      });

      it('Should call delete service on confirmDelete', async () => {
        // GIVEN
        artemisConfigurationServiceStub.delete.mockResolvedValue({});

        // WHEN
        comp.prepareRemove({ id: 123 });

        comp.removeArtemisConfiguration();
        await comp.$nextTick(); // clear components

        // THEN
        expect(artemisConfigurationServiceStub.delete).toHaveBeenCalled();

        // THEN
        await comp.$nextTick(); // handle component clear watch
        expect(artemisConfigurationServiceStub.retrieve).toHaveBeenCalledTimes(1);
      });
    });
  });
});
