import { afterEach, beforeEach, describe, expect, it, vi } from 'vitest';
import { type RouteLocation } from 'vue-router';

import { type MountingOptions, shallowMount } from '@vue/test-utils';

import AlertService from '@/shared/alert/alert.service';

import MaterialInventoryCountDetails from './material-inventory-count-details.vue';

type MaterialInventoryCountDetailsComponentType = InstanceType<typeof MaterialInventoryCountDetails>;

let route: Partial<RouteLocation>;
const routerGoMock = vi.fn();

vi.mock('vue-router', () => ({
  useRoute: () => route,
  useRouter: () => ({ go: routerGoMock }),
}));

const materialInventoryCountSample = { id: 123 };

describe('Component Tests', () => {
  let alertService: AlertService;

  afterEach(() => {
    vi.resetAllMocks();
  });

  describe('MaterialInventoryCount Management Detail Component', () => {
    let materialInventoryCountServiceStub: any;
    let mountOptions: MountingOptions<MaterialInventoryCountDetailsComponentType>['global'];

    beforeEach(() => {
      route = {};
      materialInventoryCountServiceStub = {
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
          materialInventoryCountService: () => materialInventoryCountServiceStub,
        },
      };
    });

    describe('Navigate to details', () => {
      it('Should call load all on init', async () => {
        // GIVEN
        materialInventoryCountServiceStub.find.mockResolvedValue(materialInventoryCountSample);
        route = {
          params: {
            materialInventoryCountId: `${123}`,
          },
        };
        const wrapper = shallowMount(MaterialInventoryCountDetails, { global: mountOptions });
        const comp = wrapper.vm;
        // WHEN
        await comp.$nextTick();

        // THEN
        expect(comp.materialInventoryCount).toMatchObject(materialInventoryCountSample);
      });
    });

    describe('Previous state', () => {
      it('Should go previous state', async () => {
        materialInventoryCountServiceStub.find.mockResolvedValue(materialInventoryCountSample);
        const wrapper = shallowMount(MaterialInventoryCountDetails, { global: mountOptions });
        const comp = wrapper.vm;
        await comp.$nextTick();

        comp.previousState();
        await comp.$nextTick();

        expect(routerGoMock).toHaveBeenCalledWith(-1);
      });
    });
  });
});
