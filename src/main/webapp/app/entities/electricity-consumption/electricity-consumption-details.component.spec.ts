import { afterEach, beforeEach, describe, expect, it, vi } from 'vitest';
import { type RouteLocation } from 'vue-router';

import { type MountingOptions, shallowMount } from '@vue/test-utils';

import AlertService from '@/shared/alert/alert.service';

import ElectricityConsumptionDetails from './electricity-consumption-details.vue';

type ElectricityConsumptionDetailsComponentType = InstanceType<typeof ElectricityConsumptionDetails>;

let route: Partial<RouteLocation>;
const routerGoMock = vi.fn();

vi.mock('vue-router', () => ({
  useRoute: () => route,
  useRouter: () => ({ go: routerGoMock }),
}));

const electricityConsumptionSample = { id: 123 };

describe('Component Tests', () => {
  let alertService: AlertService;

  afterEach(() => {
    vi.resetAllMocks();
  });

  describe('ElectricityConsumption Management Detail Component', () => {
    let electricityConsumptionServiceStub: any;
    let mountOptions: MountingOptions<ElectricityConsumptionDetailsComponentType>['global'];

    beforeEach(() => {
      route = {};
      electricityConsumptionServiceStub = {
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
          electricityConsumptionService: () => electricityConsumptionServiceStub,
        },
      };
    });

    describe('Navigate to details', () => {
      it('Should call load all on init', async () => {
        // GIVEN
        electricityConsumptionServiceStub.find.mockResolvedValue(electricityConsumptionSample);
        route = {
          params: {
            electricityConsumptionId: `${123}`,
          },
        };
        const wrapper = shallowMount(ElectricityConsumptionDetails, { global: mountOptions });
        const comp = wrapper.vm;
        // WHEN
        await comp.$nextTick();

        // THEN
        expect(comp.electricityConsumption).toMatchObject(electricityConsumptionSample);
      });
    });

    describe('Previous state', () => {
      it('Should go previous state', async () => {
        electricityConsumptionServiceStub.find.mockResolvedValue(electricityConsumptionSample);
        const wrapper = shallowMount(ElectricityConsumptionDetails, { global: mountOptions });
        const comp = wrapper.vm;
        await comp.$nextTick();

        comp.previousState();
        await comp.$nextTick();

        expect(routerGoMock).toHaveBeenCalledWith(-1);
      });
    });
  });
});
