import { afterEach, beforeEach, describe, expect, it, vi } from 'vitest';
import { type RouteLocation } from 'vue-router';

import { type MountingOptions, shallowMount } from '@vue/test-utils';

import AlertService from '@/shared/alert/alert.service';

import ConfinedSpacePermitDetails from './confined-space-permit-details.vue';

type ConfinedSpacePermitDetailsComponentType = InstanceType<typeof ConfinedSpacePermitDetails>;

let route: Partial<RouteLocation>;
const routerGoMock = vi.fn();

vi.mock('vue-router', () => ({
  useRoute: () => route,
  useRouter: () => ({ go: routerGoMock }),
}));

const confinedSpacePermitSample = { id: 123 };

describe('Component Tests', () => {
  let alertService: AlertService;

  afterEach(() => {
    vi.resetAllMocks();
  });

  describe('ConfinedSpacePermit Management Detail Component', () => {
    let confinedSpacePermitServiceStub: any;
    let mountOptions: MountingOptions<ConfinedSpacePermitDetailsComponentType>['global'];

    beforeEach(() => {
      route = {};
      confinedSpacePermitServiceStub = {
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
          confinedSpacePermitService: () => confinedSpacePermitServiceStub,
        },
      };
    });

    describe('Navigate to details', () => {
      it('Should call load all on init', async () => {
        // GIVEN
        confinedSpacePermitServiceStub.find.mockResolvedValue(confinedSpacePermitSample);
        route = {
          params: {
            confinedSpacePermitId: `${123}`,
          },
        };
        const wrapper = shallowMount(ConfinedSpacePermitDetails, { global: mountOptions });
        const comp = wrapper.vm;
        // WHEN
        await comp.$nextTick();

        // THEN
        expect(comp.confinedSpacePermit).toMatchObject(confinedSpacePermitSample);
      });
    });

    describe('Previous state', () => {
      it('Should go previous state', async () => {
        confinedSpacePermitServiceStub.find.mockResolvedValue(confinedSpacePermitSample);
        const wrapper = shallowMount(ConfinedSpacePermitDetails, { global: mountOptions });
        const comp = wrapper.vm;
        await comp.$nextTick();

        comp.previousState();
        await comp.$nextTick();

        expect(routerGoMock).toHaveBeenCalledWith(-1);
      });
    });
  });
});
