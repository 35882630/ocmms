import { afterEach, beforeEach, describe, expect, it, vi } from 'vitest';
import { type RouteLocation } from 'vue-router';

import { type MountingOptions, shallowMount } from '@vue/test-utils';

import AlertService from '@/shared/alert/alert.service';

import UnspscCodeDetails from './unspsc-code-details.vue';

type UnspscCodeDetailsComponentType = InstanceType<typeof UnspscCodeDetails>;

let route: Partial<RouteLocation>;
const routerGoMock = vi.fn();

vi.mock('vue-router', () => ({
  useRoute: () => route,
  useRouter: () => ({ go: routerGoMock }),
}));

const unspscCodeSample = { id: 123 };

describe('Component Tests', () => {
  let alertService: AlertService;

  afterEach(() => {
    vi.resetAllMocks();
  });

  describe('UnspscCode Management Detail Component', () => {
    let unspscCodeServiceStub: any;
    let mountOptions: MountingOptions<UnspscCodeDetailsComponentType>['global'];

    beforeEach(() => {
      route = {};
      unspscCodeServiceStub = {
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
          unspscCodeService: () => unspscCodeServiceStub,
        },
      };
    });

    describe('Navigate to details', () => {
      it('Should call load all on init', async () => {
        // GIVEN
        unspscCodeServiceStub.find.mockResolvedValue(unspscCodeSample);
        route = {
          params: {
            unspscCodeId: `${123}`,
          },
        };
        const wrapper = shallowMount(UnspscCodeDetails, { global: mountOptions });
        const comp = wrapper.vm;
        // WHEN
        await comp.$nextTick();

        // THEN
        expect(comp.unspscCode).toMatchObject(unspscCodeSample);
      });
    });

    describe('Previous state', () => {
      it('Should go previous state', async () => {
        unspscCodeServiceStub.find.mockResolvedValue(unspscCodeSample);
        const wrapper = shallowMount(UnspscCodeDetails, { global: mountOptions });
        const comp = wrapper.vm;
        await comp.$nextTick();

        comp.previousState();
        await comp.$nextTick();

        expect(routerGoMock).toHaveBeenCalledWith(-1);
      });
    });
  });
});
