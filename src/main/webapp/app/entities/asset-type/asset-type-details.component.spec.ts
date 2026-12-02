import { afterEach, beforeEach, describe, expect, it, vi } from 'vitest';
import { type RouteLocation } from 'vue-router';

import { type MountingOptions, shallowMount } from '@vue/test-utils';

import AlertService from '@/shared/alert/alert.service';

import AssetTypeDetails from './asset-type-details.vue';

type AssetTypeDetailsComponentType = InstanceType<typeof AssetTypeDetails>;

let route: Partial<RouteLocation>;
const routerGoMock = vi.fn();

vi.mock('vue-router', () => ({
  useRoute: () => route,
  useRouter: () => ({ go: routerGoMock }),
}));

const assetTypeSample = { id: 123 };

describe('Component Tests', () => {
  let alertService: AlertService;

  afterEach(() => {
    vi.resetAllMocks();
  });

  describe('AssetType Management Detail Component', () => {
    let assetTypeServiceStub: any;
    let mountOptions: MountingOptions<AssetTypeDetailsComponentType>['global'];

    beforeEach(() => {
      route = {};
      assetTypeServiceStub = {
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
          assetTypeService: () => assetTypeServiceStub,
        },
      };
    });

    describe('Navigate to details', () => {
      it('Should call load all on init', async () => {
        // GIVEN
        assetTypeServiceStub.find.mockResolvedValue(assetTypeSample);
        route = {
          params: {
            assetTypeId: `${123}`,
          },
        };
        const wrapper = shallowMount(AssetTypeDetails, { global: mountOptions });
        const comp = wrapper.vm;
        // WHEN
        await comp.$nextTick();

        // THEN
        expect(comp.assetType).toMatchObject(assetTypeSample);
      });
    });

    describe('Previous state', () => {
      it('Should go previous state', async () => {
        assetTypeServiceStub.find.mockResolvedValue(assetTypeSample);
        const wrapper = shallowMount(AssetTypeDetails, { global: mountOptions });
        const comp = wrapper.vm;
        await comp.$nextTick();

        comp.previousState();
        await comp.$nextTick();

        expect(routerGoMock).toHaveBeenCalledWith(-1);
      });
    });
  });
});
