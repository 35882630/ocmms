import { afterEach, beforeEach, describe, expect, it, vi } from 'vitest';
import { type RouteLocation } from 'vue-router';

import { type MountingOptions, shallowMount } from '@vue/test-utils';

import AlertService from '@/shared/alert/alert.service';

import FixedAssetUpdate from './fixed-asset-update.vue';

type FixedAssetUpdateComponentType = InstanceType<typeof FixedAssetUpdate>;

let route: Partial<RouteLocation>;
const routerGoMock = vi.fn();

vi.mock('vue-router', () => ({
  useRoute: () => route,
  useRouter: () => ({ go: routerGoMock }),
}));

const fixedAssetSample = { id: 123 };

describe('Component Tests', () => {
  let mountOptions: MountingOptions<FixedAssetUpdateComponentType>['global'];
  let alertService: AlertService;

  describe('FixedAsset Management Update Component', () => {
    let comp: FixedAssetUpdateComponentType;
    let fixedAssetServiceStub: any;

    beforeEach(() => {
      route = {};
      fixedAssetServiceStub = {
        retrieve: vi.fn(),
        find: vi.fn(),
        update: vi.fn(),
        create: vi.fn(),
      };
      fixedAssetServiceStub.retrieve.mockResolvedValueOnce([]);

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
          fixedAssetService: () => fixedAssetServiceStub,
          assetStatusService: () => ({
            retrieve: vi.fn().mockResolvedValue({}),
          }),
          assetTypeService: () => ({
            retrieve: vi.fn().mockResolvedValue({}),
          }),
          organizationService: () => ({
            retrieve: vi.fn().mockResolvedValue({}),
          }),
          organizationMemberService: () => ({
            retrieve: vi.fn().mockResolvedValue({}),
          }),
          currencyService: () => ({
            retrieve: vi.fn().mockResolvedValue({}),
          }),
          costCenterService: () => ({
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
        const wrapper = shallowMount(FixedAssetUpdate, { global: mountOptions });
        comp = wrapper.vm;
        comp.fixedAsset = fixedAssetSample;
        fixedAssetServiceStub.update.mockResolvedValue(fixedAssetSample);

        // WHEN
        comp.save();
        await comp.$nextTick();

        // THEN
        expect(fixedAssetServiceStub.update).toHaveBeenCalledWith(fixedAssetSample);
        expect(comp.isSaving).toEqual(false);
      });

      it('Should call create service on save for new entity', async () => {
        // GIVEN
        const entity = {};
        fixedAssetServiceStub.create.mockResolvedValue(entity);
        const wrapper = shallowMount(FixedAssetUpdate, { global: mountOptions });
        comp = wrapper.vm;
        comp.fixedAsset = entity;

        // WHEN
        comp.save();
        await comp.$nextTick();

        // THEN
        expect(fixedAssetServiceStub.create).toHaveBeenCalledWith(entity);
        expect(comp.isSaving).toEqual(false);
      });
    });

    describe('Before route enter', () => {
      it('Should retrieve data', async () => {
        // GIVEN
        fixedAssetServiceStub.find.mockResolvedValue(fixedAssetSample);
        fixedAssetServiceStub.retrieve.mockResolvedValue([fixedAssetSample]);

        // WHEN
        route = {
          params: {
            fixedAssetId: `${fixedAssetSample.id}`,
          },
        };
        const wrapper = shallowMount(FixedAssetUpdate, { global: mountOptions });
        comp = wrapper.vm;
        await comp.$nextTick();

        // THEN
        expect(comp.fixedAsset).toMatchObject(fixedAssetSample);
      });
    });

    describe('Previous state', () => {
      it('Should go previous state', async () => {
        fixedAssetServiceStub.find.mockResolvedValue(fixedAssetSample);
        const wrapper = shallowMount(FixedAssetUpdate, { global: mountOptions });
        comp = wrapper.vm;
        await comp.$nextTick();

        comp.previousState();
        await comp.$nextTick();

        expect(routerGoMock).toHaveBeenCalledWith(-1);
      });
    });
  });
});
