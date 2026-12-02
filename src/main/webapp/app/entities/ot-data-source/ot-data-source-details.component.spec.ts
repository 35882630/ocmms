import { afterEach, beforeEach, describe, expect, it, vi } from 'vitest';
import { type RouteLocation } from 'vue-router';

import { type MountingOptions, shallowMount } from '@vue/test-utils';

import AlertService from '@/shared/alert/alert.service';

import OtDataSourceDetails from './ot-data-source-details.vue';

type OtDataSourceDetailsComponentType = InstanceType<typeof OtDataSourceDetails>;

let route: Partial<RouteLocation>;
const routerGoMock = vi.fn();

vi.mock('vue-router', () => ({
  useRoute: () => route,
  useRouter: () => ({ go: routerGoMock }),
}));

const otDataSourceSample = { id: 123 };

describe('Component Tests', () => {
  let alertService: AlertService;

  afterEach(() => {
    vi.resetAllMocks();
  });

  describe('OtDataSource Management Detail Component', () => {
    let otDataSourceServiceStub: any;
    let mountOptions: MountingOptions<OtDataSourceDetailsComponentType>['global'];

    beforeEach(() => {
      route = {};
      otDataSourceServiceStub = {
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
          otDataSourceService: () => otDataSourceServiceStub,
        },
      };
    });

    describe('Navigate to details', () => {
      it('Should call load all on init', async () => {
        // GIVEN
        otDataSourceServiceStub.find.mockResolvedValue(otDataSourceSample);
        route = {
          params: {
            otDataSourceId: `${123}`,
          },
        };
        const wrapper = shallowMount(OtDataSourceDetails, { global: mountOptions });
        const comp = wrapper.vm;
        // WHEN
        await comp.$nextTick();

        // THEN
        expect(comp.otDataSource).toMatchObject(otDataSourceSample);
      });
    });

    describe('Previous state', () => {
      it('Should go previous state', async () => {
        otDataSourceServiceStub.find.mockResolvedValue(otDataSourceSample);
        const wrapper = shallowMount(OtDataSourceDetails, { global: mountOptions });
        const comp = wrapper.vm;
        await comp.$nextTick();

        comp.previousState();
        await comp.$nextTick();

        expect(routerGoMock).toHaveBeenCalledWith(-1);
      });
    });
  });
});
