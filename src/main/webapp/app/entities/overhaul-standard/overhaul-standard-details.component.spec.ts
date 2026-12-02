import { afterEach, beforeEach, describe, expect, it, vi } from 'vitest';
import { type RouteLocation } from 'vue-router';

import { type MountingOptions, shallowMount } from '@vue/test-utils';

import AlertService from '@/shared/alert/alert.service';

import OverhaulStandardDetails from './overhaul-standard-details.vue';

type OverhaulStandardDetailsComponentType = InstanceType<typeof OverhaulStandardDetails>;

let route: Partial<RouteLocation>;
const routerGoMock = vi.fn();

vi.mock('vue-router', () => ({
  useRoute: () => route,
  useRouter: () => ({ go: routerGoMock }),
}));

const overhaulStandardSample = { id: 123 };

describe('Component Tests', () => {
  let alertService: AlertService;

  afterEach(() => {
    vi.resetAllMocks();
  });

  describe('OverhaulStandard Management Detail Component', () => {
    let overhaulStandardServiceStub: any;
    let mountOptions: MountingOptions<OverhaulStandardDetailsComponentType>['global'];

    beforeEach(() => {
      route = {};
      overhaulStandardServiceStub = {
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
          overhaulStandardService: () => overhaulStandardServiceStub,
        },
      };
    });

    describe('Navigate to details', () => {
      it('Should call load all on init', async () => {
        // GIVEN
        overhaulStandardServiceStub.find.mockResolvedValue(overhaulStandardSample);
        route = {
          params: {
            overhaulStandardId: `${123}`,
          },
        };
        const wrapper = shallowMount(OverhaulStandardDetails, { global: mountOptions });
        const comp = wrapper.vm;
        // WHEN
        await comp.$nextTick();

        // THEN
        expect(comp.overhaulStandard).toMatchObject(overhaulStandardSample);
      });
    });

    describe('Previous state', () => {
      it('Should go previous state', async () => {
        overhaulStandardServiceStub.find.mockResolvedValue(overhaulStandardSample);
        const wrapper = shallowMount(OverhaulStandardDetails, { global: mountOptions });
        const comp = wrapper.vm;
        await comp.$nextTick();

        comp.previousState();
        await comp.$nextTick();

        expect(routerGoMock).toHaveBeenCalledWith(-1);
      });
    });
  });
});
