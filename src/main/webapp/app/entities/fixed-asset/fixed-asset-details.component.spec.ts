import { afterEach, beforeEach, describe, expect, it, vi } from 'vitest';
import { type RouteLocation } from 'vue-router';

import { type MountingOptions, shallowMount } from '@vue/test-utils';

import AlertService from '@/shared/alert/alert.service';

import FixedAssetDetails from './fixed-asset-details.vue';

type FixedAssetDetailsComponentType = InstanceType<typeof FixedAssetDetails>;

let route: Partial<RouteLocation>;
const routerGoMock = vi.fn();

vi.mock('vue-router', () => ({
  useRoute: () => route,
  useRouter: () => ({ go: routerGoMock }),
}));

const fixedAssetSample = { id: 123 };

describe('Component Tests', () => {
  let alertService: AlertService;

  afterEach(() => {
    vi.resetAllMocks();
  });

  describe('FixedAsset Management Detail Component', () => {
    let fixedAssetServiceStub: any;
    let mountOptions: MountingOptions<FixedAssetDetailsComponentType>['global'];

    beforeEach(() => {
      route = {};
      fixedAssetServiceStub = {
        find: vi.fn(),
      };

      alertService = new AlertService({
        i18n: { t: vi.fn() } as any,
        toast: {
          create: vi.fn(),
        } as any,
      });

      mountOptions = {
        stubs: {
          'font-awesome-icon': true,
          'router-link': true,
        },
        provide: {
          alertService,
          fixedAssetService: () => fixedAssetServiceStub,
        },
      };
    });

    describe('Navigate to details', () => {
      it('Should call load all on init', async () => {
        // GIVEN
        fixedAssetServiceStub.find.mockResolvedValue(fixedAssetSample);
        route = {
          params: {
            fixedAssetId: `${123}`,
          },
        };
        const wrapper = shallowMount(FixedAssetDetails, { global: mountOptions });
        const comp = wrapper.vm;
        // WHEN
        await comp.$nextTick();

        // THEN
        expect(comp.fixedAsset).toMatchObject(fixedAssetSample);
      });
    });

    describe('Previous state', () => {
      it('Should go previous state', async () => {
        fixedAssetServiceStub.find.mockResolvedValue(fixedAssetSample);
        const wrapper = shallowMount(FixedAssetDetails, { global: mountOptions });
        const comp = wrapper.vm;
        await comp.$nextTick();

        comp.previousState();
        await comp.$nextTick();

        expect(routerGoMock).toHaveBeenCalledWith(-1);
      });
    });
  });
});
