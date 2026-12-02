import { afterEach, beforeEach, describe, expect, it, vi } from 'vitest';
import { type RouteLocation } from 'vue-router';

import { type MountingOptions, shallowMount } from '@vue/test-utils';

import AlertService from '@/shared/alert/alert.service';

import TotalFinishedGoodsDetails from './total-finished-goods-details.vue';

type TotalFinishedGoodsDetailsComponentType = InstanceType<typeof TotalFinishedGoodsDetails>;

let route: Partial<RouteLocation>;
const routerGoMock = vi.fn();

vi.mock('vue-router', () => ({
  useRoute: () => route,
  useRouter: () => ({ go: routerGoMock }),
}));

const totalFinishedGoodsSample = { id: 123 };

describe('Component Tests', () => {
  let alertService: AlertService;

  afterEach(() => {
    vi.resetAllMocks();
  });

  describe('TotalFinishedGoods Management Detail Component', () => {
    let totalFinishedGoodsServiceStub: any;
    let mountOptions: MountingOptions<TotalFinishedGoodsDetailsComponentType>['global'];

    beforeEach(() => {
      route = {};
      totalFinishedGoodsServiceStub = {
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
          totalFinishedGoodsService: () => totalFinishedGoodsServiceStub,
        },
      };
    });

    describe('Navigate to details', () => {
      it('Should call load all on init', async () => {
        // GIVEN
        totalFinishedGoodsServiceStub.find.mockResolvedValue(totalFinishedGoodsSample);
        route = {
          params: {
            totalFinishedGoodsId: `${123}`,
          },
        };
        const wrapper = shallowMount(TotalFinishedGoodsDetails, { global: mountOptions });
        const comp = wrapper.vm;
        // WHEN
        await comp.$nextTick();

        // THEN
        expect(comp.totalFinishedGoods).toMatchObject(totalFinishedGoodsSample);
      });
    });

    describe('Previous state', () => {
      it('Should go previous state', async () => {
        totalFinishedGoodsServiceStub.find.mockResolvedValue(totalFinishedGoodsSample);
        const wrapper = shallowMount(TotalFinishedGoodsDetails, { global: mountOptions });
        const comp = wrapper.vm;
        await comp.$nextTick();

        comp.previousState();
        await comp.$nextTick();

        expect(routerGoMock).toHaveBeenCalledWith(-1);
      });
    });
  });
});
