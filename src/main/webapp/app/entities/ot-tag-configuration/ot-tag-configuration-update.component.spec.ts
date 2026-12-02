import { afterEach, beforeEach, describe, expect, it, vi } from 'vitest';
import { type RouteLocation } from 'vue-router';

import { type MountingOptions, shallowMount } from '@vue/test-utils';

import AlertService from '@/shared/alert/alert.service';

import OtTagConfigurationUpdate from './ot-tag-configuration-update.vue';

type OtTagConfigurationUpdateComponentType = InstanceType<typeof OtTagConfigurationUpdate>;

let route: Partial<RouteLocation>;
const routerGoMock = vi.fn();

vi.mock('vue-router', () => ({
  useRoute: () => route,
  useRouter: () => ({ go: routerGoMock }),
}));

const otTagConfigurationSample = { id: 123 };

describe('Component Tests', () => {
  let mountOptions: MountingOptions<OtTagConfigurationUpdateComponentType>['global'];
  let alertService: AlertService;

  describe('OtTagConfiguration Management Update Component', () => {
    let comp: OtTagConfigurationUpdateComponentType;
    let otTagConfigurationServiceStub: any;

    beforeEach(() => {
      route = {};
      otTagConfigurationServiceStub = {
        retrieve: vi.fn(),
        find: vi.fn(),
        update: vi.fn(),
        create: vi.fn(),
      };
      otTagConfigurationServiceStub.retrieve.mockResolvedValueOnce([]);

      alertService = new AlertService({
        i18n: { t: vi.fn() } as any,
        toast: {
          create: vi.fn(),
        } as any,
      });

      mountOptions = {
        stubs: {
          'font-awesome-icon': true,
          'b-input-group': true,
          'b-input-group-prepend': true,
          'b-form-datepicker': true,
          'b-form-input': true,
        },
        provide: {
          alertService,
          otTagConfigurationService: () => otTagConfigurationServiceStub,
          otDataSourceService: () => ({
            retrieve: vi.fn().mockResolvedValue({}),
          }),
        },
      };
    });

    afterEach(() => {
      vi.resetAllMocks();
    });

    describe('save', () => {
      it('Should call update service on save for existing entity', async () => {
        // GIVEN
        const wrapper = shallowMount(OtTagConfigurationUpdate, { global: mountOptions });
        comp = wrapper.vm;
        comp.otTagConfiguration = otTagConfigurationSample;
        otTagConfigurationServiceStub.update.mockResolvedValue(otTagConfigurationSample);

        // WHEN
        comp.save();
        await comp.$nextTick();

        // THEN
        expect(otTagConfigurationServiceStub.update).toHaveBeenCalledWith(otTagConfigurationSample);
        expect(comp.isSaving).toEqual(false);
      });

      it('Should call create service on save for new entity', async () => {
        // GIVEN
        const entity = {};
        otTagConfigurationServiceStub.create.mockResolvedValue(entity);
        const wrapper = shallowMount(OtTagConfigurationUpdate, { global: mountOptions });
        comp = wrapper.vm;
        comp.otTagConfiguration = entity;

        // WHEN
        comp.save();
        await comp.$nextTick();

        // THEN
        expect(otTagConfigurationServiceStub.create).toHaveBeenCalledWith(entity);
        expect(comp.isSaving).toEqual(false);
      });
    });

    describe('Before route enter', () => {
      it('Should retrieve data', async () => {
        // GIVEN
        otTagConfigurationServiceStub.find.mockResolvedValue(otTagConfigurationSample);
        otTagConfigurationServiceStub.retrieve.mockResolvedValue([otTagConfigurationSample]);

        // WHEN
        route = {
          params: {
            otTagConfigurationId: `${otTagConfigurationSample.id}`,
          },
        };
        const wrapper = shallowMount(OtTagConfigurationUpdate, { global: mountOptions });
        comp = wrapper.vm;
        await comp.$nextTick();

        // THEN
        expect(comp.otTagConfiguration).toMatchObject(otTagConfigurationSample);
      });
    });

    describe('Previous state', () => {
      it('Should go previous state', async () => {
        otTagConfigurationServiceStub.find.mockResolvedValue(otTagConfigurationSample);
        const wrapper = shallowMount(OtTagConfigurationUpdate, { global: mountOptions });
        comp = wrapper.vm;
        await comp.$nextTick();

        comp.previousState();
        await comp.$nextTick();

        expect(routerGoMock).toHaveBeenCalledWith(-1);
      });
    });
  });
});
