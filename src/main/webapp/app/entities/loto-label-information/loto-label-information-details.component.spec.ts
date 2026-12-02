import { afterEach, beforeEach, describe, expect, it, vi } from 'vitest';
import { type RouteLocation } from 'vue-router';

import { type MountingOptions, shallowMount } from '@vue/test-utils';

import AlertService from '@/shared/alert/alert.service';

import LotoLabelInformationDetails from './loto-label-information-details.vue';

type LotoLabelInformationDetailsComponentType = InstanceType<typeof LotoLabelInformationDetails>;

let route: Partial<RouteLocation>;
const routerGoMock = vi.fn();

vi.mock('vue-router', () => ({
  useRoute: () => route,
  useRouter: () => ({ go: routerGoMock }),
}));

const lotoLabelInformationSample = { id: 123 };

describe('Component Tests', () => {
  let alertService: AlertService;

  afterEach(() => {
    vi.resetAllMocks();
  });

  describe('LotoLabelInformation Management Detail Component', () => {
    let lotoLabelInformationServiceStub: any;
    let mountOptions: MountingOptions<LotoLabelInformationDetailsComponentType>['global'];

    beforeEach(() => {
      route = {};
      lotoLabelInformationServiceStub = {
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
          lotoLabelInformationService: () => lotoLabelInformationServiceStub,
        },
      };
    });

    describe('Navigate to details', () => {
      it('Should call load all on init', async () => {
        // GIVEN
        lotoLabelInformationServiceStub.find.mockResolvedValue(lotoLabelInformationSample);
        route = {
          params: {
            lotoLabelInformationId: `${123}`,
          },
        };
        const wrapper = shallowMount(LotoLabelInformationDetails, { global: mountOptions });
        const comp = wrapper.vm;
        // WHEN
        await comp.$nextTick();

        // THEN
        expect(comp.lotoLabelInformation).toMatchObject(lotoLabelInformationSample);
      });
    });

    describe('Previous state', () => {
      it('Should go previous state', async () => {
        lotoLabelInformationServiceStub.find.mockResolvedValue(lotoLabelInformationSample);
        const wrapper = shallowMount(LotoLabelInformationDetails, { global: mountOptions });
        const comp = wrapper.vm;
        await comp.$nextTick();

        comp.previousState();
        await comp.$nextTick();

        expect(routerGoMock).toHaveBeenCalledWith(-1);
      });
    });
  });
});
