import { afterEach, beforeEach, describe, expect, it, vi } from 'vitest';
import { type RouteLocation } from 'vue-router';

import { type MountingOptions, shallowMount } from '@vue/test-utils';

import AlertService from '@/shared/alert/alert.service';

import MaterialOutstockDetails from './material-outstock-details.vue';

type MaterialOutstockDetailsComponentType = InstanceType<typeof MaterialOutstockDetails>;

let route: Partial<RouteLocation>;
const routerGoMock = vi.fn();

vi.mock('vue-router', () => ({
  useRoute: () => route,
  useRouter: () => ({ go: routerGoMock }),
}));

const materialOutstockSample = { id: 123 };

describe('Component Tests', () => {
  let alertService: AlertService;

  afterEach(() => {
    vi.resetAllMocks();
  });

  describe('MaterialOutstock Management Detail Component', () => {
    let materialOutstockServiceStub: any;
    let mountOptions: MountingOptions<MaterialOutstockDetailsComponentType>['global'];

    beforeEach(() => {
      route = {};
      materialOutstockServiceStub = {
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
          materialOutstockService: () => materialOutstockServiceStub,
        },
      };
    });

    describe('Navigate to details', () => {
      it('Should call load all on init', async () => {
        // GIVEN
        materialOutstockServiceStub.find.mockResolvedValue(materialOutstockSample);
        route = {
          params: {
            materialOutstockId: `${123}`,
          },
        };
        const wrapper = shallowMount(MaterialOutstockDetails, { global: mountOptions });
        const comp = wrapper.vm;
        // WHEN
        await comp.$nextTick();

        // THEN
        expect(comp.materialOutstock).toMatchObject(materialOutstockSample);
      });
    });

    describe('Previous state', () => {
      it('Should go previous state', async () => {
        materialOutstockServiceStub.find.mockResolvedValue(materialOutstockSample);
        const wrapper = shallowMount(MaterialOutstockDetails, { global: mountOptions });
        const comp = wrapper.vm;
        await comp.$nextTick();

        comp.previousState();
        await comp.$nextTick();

        expect(routerGoMock).toHaveBeenCalledWith(-1);
      });
    });
  });
});
