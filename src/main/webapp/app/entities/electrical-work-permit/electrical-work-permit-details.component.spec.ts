import { afterEach, beforeEach, describe, expect, it, vi } from 'vitest';
import { type RouteLocation } from 'vue-router';

import { type MountingOptions, shallowMount } from '@vue/test-utils';

import AlertService from '@/shared/alert/alert.service';

import ElectricalWorkPermitDetails from './electrical-work-permit-details.vue';

type ElectricalWorkPermitDetailsComponentType = InstanceType<typeof ElectricalWorkPermitDetails>;

let route: Partial<RouteLocation>;
const routerGoMock = vi.fn();

vi.mock('vue-router', () => ({
  useRoute: () => route,
  useRouter: () => ({ go: routerGoMock }),
}));

const electricalWorkPermitSample = { id: 123 };

describe('Component Tests', () => {
  let alertService: AlertService;

  afterEach(() => {
    vi.resetAllMocks();
  });

  describe('ElectricalWorkPermit Management Detail Component', () => {
    let electricalWorkPermitServiceStub: any;
    let mountOptions: MountingOptions<ElectricalWorkPermitDetailsComponentType>['global'];

    beforeEach(() => {
      route = {};
      electricalWorkPermitServiceStub = {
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
          electricalWorkPermitService: () => electricalWorkPermitServiceStub,
        },
      };
    });

    describe('Navigate to details', () => {
      it('Should call load all on init', async () => {
        // GIVEN
        electricalWorkPermitServiceStub.find.mockResolvedValue(electricalWorkPermitSample);
        route = {
          params: {
            electricalWorkPermitId: `${123}`,
          },
        };
        const wrapper = shallowMount(ElectricalWorkPermitDetails, { global: mountOptions });
        const comp = wrapper.vm;
        // WHEN
        await comp.$nextTick();

        // THEN
        expect(comp.electricalWorkPermit).toMatchObject(electricalWorkPermitSample);
      });
    });

    describe('Previous state', () => {
      it('Should go previous state', async () => {
        electricalWorkPermitServiceStub.find.mockResolvedValue(electricalWorkPermitSample);
        const wrapper = shallowMount(ElectricalWorkPermitDetails, { global: mountOptions });
        const comp = wrapper.vm;
        await comp.$nextTick();

        comp.previousState();
        await comp.$nextTick();

        expect(routerGoMock).toHaveBeenCalledWith(-1);
      });
    });
  });
});
