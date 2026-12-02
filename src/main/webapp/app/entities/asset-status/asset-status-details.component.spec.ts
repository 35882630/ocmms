import { afterEach, beforeEach, describe, expect, it, vi } from 'vitest';
import { type RouteLocation } from 'vue-router';

import { type MountingOptions, shallowMount } from '@vue/test-utils';

import AlertService from '@/shared/alert/alert.service';

import AssetStatusDetails from './asset-status-details.vue';

type AssetStatusDetailsComponentType = InstanceType<typeof AssetStatusDetails>;

let route: Partial<RouteLocation>;
const routerGoMock = vi.fn();

vi.mock('vue-router', () => ({
  useRoute: () => route,
  useRouter: () => ({ go: routerGoMock }),
}));

const assetStatusSample = { id: 123 };

describe('Component Tests', () => {
  let alertService: AlertService;

  afterEach(() => {
    vi.resetAllMocks();
  });

  describe('AssetStatus Management Detail Component', () => {
    let assetStatusServiceStub: any;
    let mountOptions: MountingOptions<AssetStatusDetailsComponentType>['global'];

    beforeEach(() => {
      route = {};
      assetStatusServiceStub = {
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
          assetStatusService: () => assetStatusServiceStub,
        },
      };
    });

    describe('Navigate to details', () => {
      it('Should call load all on init', async () => {
        // GIVEN
        assetStatusServiceStub.find.mockResolvedValue(assetStatusSample);
        route = {
          params: {
            assetStatusId: `${123}`,
          },
        };
        const wrapper = shallowMount(AssetStatusDetails, { global: mountOptions });
        const comp = wrapper.vm;
        // WHEN
        await comp.$nextTick();

        // THEN
        expect(comp.assetStatus).toMatchObject(assetStatusSample);
      });
    });

    describe('Previous state', () => {
      it('Should go previous state', async () => {
        assetStatusServiceStub.find.mockResolvedValue(assetStatusSample);
        const wrapper = shallowMount(AssetStatusDetails, { global: mountOptions });
        const comp = wrapper.vm;
        await comp.$nextTick();

        comp.previousState();
        await comp.$nextTick();

        expect(routerGoMock).toHaveBeenCalledWith(-1);
      });
    });
  });
});
