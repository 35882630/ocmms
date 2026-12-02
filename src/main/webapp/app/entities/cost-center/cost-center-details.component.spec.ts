import { afterEach, beforeEach, describe, expect, it, vi } from 'vitest';
import { type RouteLocation } from 'vue-router';

import { type MountingOptions, shallowMount } from '@vue/test-utils';

import AlertService from '@/shared/alert/alert.service';

import CostCenterDetails from './cost-center-details.vue';

type CostCenterDetailsComponentType = InstanceType<typeof CostCenterDetails>;

let route: Partial<RouteLocation>;
const routerGoMock = vi.fn();

vi.mock('vue-router', () => ({
  useRoute: () => route,
  useRouter: () => ({ go: routerGoMock }),
}));

const costCenterSample = { id: 123 };

describe('Component Tests', () => {
  let alertService: AlertService;

  afterEach(() => {
    vi.resetAllMocks();
  });

  describe('CostCenter Management Detail Component', () => {
    let costCenterServiceStub: any;
    let mountOptions: MountingOptions<CostCenterDetailsComponentType>['global'];

    beforeEach(() => {
      route = {};
      costCenterServiceStub = {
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
          costCenterService: () => costCenterServiceStub,
        },
      };
    });

    describe('Navigate to details', () => {
      it('Should call load all on init', async () => {
        // GIVEN
        costCenterServiceStub.find.mockResolvedValue(costCenterSample);
        route = {
          params: {
            costCenterId: `${123}`,
          },
        };
        const wrapper = shallowMount(CostCenterDetails, { global: mountOptions });
        const comp = wrapper.vm;
        // WHEN
        await comp.$nextTick();

        // THEN
        expect(comp.costCenter).toMatchObject(costCenterSample);
      });
    });

    describe('Previous state', () => {
      it('Should go previous state', async () => {
        costCenterServiceStub.find.mockResolvedValue(costCenterSample);
        const wrapper = shallowMount(CostCenterDetails, { global: mountOptions });
        const comp = wrapper.vm;
        await comp.$nextTick();

        comp.previousState();
        await comp.$nextTick();

        expect(routerGoMock).toHaveBeenCalledWith(-1);
      });
    });
  });
});
