import { afterEach, beforeEach, describe, expect, it, vi } from 'vitest';
import { type RouteLocation } from 'vue-router';

import { type MountingOptions, shallowMount } from '@vue/test-utils';

import AlertService from '@/shared/alert/alert.service';

import ExcavationPermitDetails from './excavation-permit-details.vue';

type ExcavationPermitDetailsComponentType = InstanceType<typeof ExcavationPermitDetails>;

let route: Partial<RouteLocation>;
const routerGoMock = vi.fn();

vi.mock('vue-router', () => ({
  useRoute: () => route,
  useRouter: () => ({ go: routerGoMock }),
}));

const excavationPermitSample = { id: 123 };

describe('Component Tests', () => {
  let alertService: AlertService;

  afterEach(() => {
    vi.resetAllMocks();
  });

  describe('ExcavationPermit Management Detail Component', () => {
    let excavationPermitServiceStub: any;
    let mountOptions: MountingOptions<ExcavationPermitDetailsComponentType>['global'];

    beforeEach(() => {
      route = {};
      excavationPermitServiceStub = {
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
          excavationPermitService: () => excavationPermitServiceStub,
        },
      };
    });

    describe('Navigate to details', () => {
      it('Should call load all on init', async () => {
        // GIVEN
        excavationPermitServiceStub.find.mockResolvedValue(excavationPermitSample);
        route = {
          params: {
            excavationPermitId: `${123}`,
          },
        };
        const wrapper = shallowMount(ExcavationPermitDetails, { global: mountOptions });
        const comp = wrapper.vm;
        // WHEN
        await comp.$nextTick();

        // THEN
        expect(comp.excavationPermit).toMatchObject(excavationPermitSample);
      });
    });

    describe('Previous state', () => {
      it('Should go previous state', async () => {
        excavationPermitServiceStub.find.mockResolvedValue(excavationPermitSample);
        const wrapper = shallowMount(ExcavationPermitDetails, { global: mountOptions });
        const comp = wrapper.vm;
        await comp.$nextTick();

        comp.previousState();
        await comp.$nextTick();

        expect(routerGoMock).toHaveBeenCalledWith(-1);
      });
    });
  });
});
