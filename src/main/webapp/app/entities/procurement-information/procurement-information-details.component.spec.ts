import { afterEach, beforeEach, describe, expect, it, vi } from 'vitest';
import { type RouteLocation } from 'vue-router';

import { type MountingOptions, shallowMount } from '@vue/test-utils';

import AlertService from '@/shared/alert/alert.service';

import ProcurementInformationDetails from './procurement-information-details.vue';

type ProcurementInformationDetailsComponentType = InstanceType<typeof ProcurementInformationDetails>;

let route: Partial<RouteLocation>;
const routerGoMock = vi.fn();

vi.mock('vue-router', () => ({
  useRoute: () => route,
  useRouter: () => ({ go: routerGoMock }),
}));

const procurementInformationSample = { id: 123 };

describe('Component Tests', () => {
  let alertService: AlertService;

  afterEach(() => {
    vi.resetAllMocks();
  });

  describe('ProcurementInformation Management Detail Component', () => {
    let procurementInformationServiceStub: any;
    let mountOptions: MountingOptions<ProcurementInformationDetailsComponentType>['global'];

    beforeEach(() => {
      route = {};
      procurementInformationServiceStub = {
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
          procurementInformationService: () => procurementInformationServiceStub,
        },
      };
    });

    describe('Navigate to details', () => {
      it('Should call load all on init', async () => {
        // GIVEN
        procurementInformationServiceStub.find.mockResolvedValue(procurementInformationSample);
        route = {
          params: {
            procurementInformationId: `${123}`,
          },
        };
        const wrapper = shallowMount(ProcurementInformationDetails, { global: mountOptions });
        const comp = wrapper.vm;
        // WHEN
        await comp.$nextTick();

        // THEN
        expect(comp.procurementInformation).toMatchObject(procurementInformationSample);
      });
    });

    describe('Previous state', () => {
      it('Should go previous state', async () => {
        procurementInformationServiceStub.find.mockResolvedValue(procurementInformationSample);
        const wrapper = shallowMount(ProcurementInformationDetails, { global: mountOptions });
        const comp = wrapper.vm;
        await comp.$nextTick();

        comp.previousState();
        await comp.$nextTick();

        expect(routerGoMock).toHaveBeenCalledWith(-1);
      });
    });
  });
});
