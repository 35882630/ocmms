import { afterEach, beforeEach, describe, expect, it, vi } from 'vitest';
import { type RouteLocation } from 'vue-router';

import { type MountingOptions, shallowMount } from '@vue/test-utils';

import AlertService from '@/shared/alert/alert.service';

import OnSiteHeadCountDetails from './on-site-head-count-details.vue';

type OnSiteHeadCountDetailsComponentType = InstanceType<typeof OnSiteHeadCountDetails>;

let route: Partial<RouteLocation>;
const routerGoMock = vi.fn();

vi.mock('vue-router', () => ({
  useRoute: () => route,
  useRouter: () => ({ go: routerGoMock }),
}));

const onSiteHeadCountSample = { id: 123 };

describe('Component Tests', () => {
  let alertService: AlertService;

  afterEach(() => {
    vi.resetAllMocks();
  });

  describe('OnSiteHeadCount Management Detail Component', () => {
    let onSiteHeadCountServiceStub: any;
    let mountOptions: MountingOptions<OnSiteHeadCountDetailsComponentType>['global'];

    beforeEach(() => {
      route = {};
      onSiteHeadCountServiceStub = {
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
          onSiteHeadCountService: () => onSiteHeadCountServiceStub,
        },
      };
    });

    describe('Navigate to details', () => {
      it('Should call load all on init', async () => {
        // GIVEN
        onSiteHeadCountServiceStub.find.mockResolvedValue(onSiteHeadCountSample);
        route = {
          params: {
            onSiteHeadCountId: `${123}`,
          },
        };
        const wrapper = shallowMount(OnSiteHeadCountDetails, { global: mountOptions });
        const comp = wrapper.vm;
        // WHEN
        await comp.$nextTick();

        // THEN
        expect(comp.onSiteHeadCount).toMatchObject(onSiteHeadCountSample);
      });
    });

    describe('Previous state', () => {
      it('Should go previous state', async () => {
        onSiteHeadCountServiceStub.find.mockResolvedValue(onSiteHeadCountSample);
        const wrapper = shallowMount(OnSiteHeadCountDetails, { global: mountOptions });
        const comp = wrapper.vm;
        await comp.$nextTick();

        comp.previousState();
        await comp.$nextTick();

        expect(routerGoMock).toHaveBeenCalledWith(-1);
      });
    });
  });
});
