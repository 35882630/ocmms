import { afterEach, beforeEach, describe, expect, it, vi } from 'vitest';
import { type RouteLocation } from 'vue-router';

import { type MountingOptions, shallowMount } from '@vue/test-utils';

import AlertService from '@/shared/alert/alert.service';

import LotoPotentialHazardousDetails from './loto-potential-hazardous-details.vue';

type LotoPotentialHazardousDetailsComponentType = InstanceType<typeof LotoPotentialHazardousDetails>;

let route: Partial<RouteLocation>;
const routerGoMock = vi.fn();

vi.mock('vue-router', () => ({
  useRoute: () => route,
  useRouter: () => ({ go: routerGoMock }),
}));

const lotoPotentialHazardousSample = { id: 123 };

describe('Component Tests', () => {
  let alertService: AlertService;

  afterEach(() => {
    vi.resetAllMocks();
  });

  describe('LotoPotentialHazardous Management Detail Component', () => {
    let lotoPotentialHazardousServiceStub: any;
    let mountOptions: MountingOptions<LotoPotentialHazardousDetailsComponentType>['global'];

    beforeEach(() => {
      route = {};
      lotoPotentialHazardousServiceStub = {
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
          lotoPotentialHazardousService: () => lotoPotentialHazardousServiceStub,
        },
      };
    });

    describe('Navigate to details', () => {
      it('Should call load all on init', async () => {
        // GIVEN
        lotoPotentialHazardousServiceStub.find.mockResolvedValue(lotoPotentialHazardousSample);
        route = {
          params: {
            lotoPotentialHazardousId: `${123}`,
          },
        };
        const wrapper = shallowMount(LotoPotentialHazardousDetails, { global: mountOptions });
        const comp = wrapper.vm;
        // WHEN
        await comp.$nextTick();

        // THEN
        expect(comp.lotoPotentialHazardous).toMatchObject(lotoPotentialHazardousSample);
      });
    });

    describe('Previous state', () => {
      it('Should go previous state', async () => {
        lotoPotentialHazardousServiceStub.find.mockResolvedValue(lotoPotentialHazardousSample);
        const wrapper = shallowMount(LotoPotentialHazardousDetails, { global: mountOptions });
        const comp = wrapper.vm;
        await comp.$nextTick();

        comp.previousState();
        await comp.$nextTick();

        expect(routerGoMock).toHaveBeenCalledWith(-1);
      });
    });
  });
});
