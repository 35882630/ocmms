import { afterEach, beforeEach, describe, expect, it, vi } from 'vitest';
import { type RouteLocation } from 'vue-router';

import { type MountingOptions, shallowMount } from '@vue/test-utils';

import AlertService from '@/shared/alert/alert.service';

import LotoGeneralInformationDetails from './loto-general-information-details.vue';

type LotoGeneralInformationDetailsComponentType = InstanceType<typeof LotoGeneralInformationDetails>;

let route: Partial<RouteLocation>;
const routerGoMock = vi.fn();

vi.mock('vue-router', () => ({
  useRoute: () => route,
  useRouter: () => ({ go: routerGoMock }),
}));

const lotoGeneralInformationSample = { id: 123 };

describe('Component Tests', () => {
  let alertService: AlertService;

  afterEach(() => {
    vi.resetAllMocks();
  });

  describe('LotoGeneralInformation Management Detail Component', () => {
    let lotoGeneralInformationServiceStub: any;
    let mountOptions: MountingOptions<LotoGeneralInformationDetailsComponentType>['global'];

    beforeEach(() => {
      route = {};
      lotoGeneralInformationServiceStub = {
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
          lotoGeneralInformationService: () => lotoGeneralInformationServiceStub,
        },
      };
    });

    describe('Navigate to details', () => {
      it('Should call load all on init', async () => {
        // GIVEN
        lotoGeneralInformationServiceStub.find.mockResolvedValue(lotoGeneralInformationSample);
        route = {
          params: {
            lotoGeneralInformationId: `${123}`,
          },
        };
        const wrapper = shallowMount(LotoGeneralInformationDetails, { global: mountOptions });
        const comp = wrapper.vm;
        // WHEN
        await comp.$nextTick();

        // THEN
        expect(comp.lotoGeneralInformation).toMatchObject(lotoGeneralInformationSample);
      });
    });

    describe('Previous state', () => {
      it('Should go previous state', async () => {
        lotoGeneralInformationServiceStub.find.mockResolvedValue(lotoGeneralInformationSample);
        const wrapper = shallowMount(LotoGeneralInformationDetails, { global: mountOptions });
        const comp = wrapper.vm;
        await comp.$nextTick();

        comp.previousState();
        await comp.$nextTick();

        expect(routerGoMock).toHaveBeenCalledWith(-1);
      });
    });
  });
});
