import { afterEach, beforeEach, describe, expect, it, vi } from 'vitest';
import { type RouteLocation } from 'vue-router';

import { type MountingOptions, shallowMount } from '@vue/test-utils';

import AlertService from '@/shared/alert/alert.service';

import UtilityCostRecordDetails from './utility-cost-record-details.vue';

type UtilityCostRecordDetailsComponentType = InstanceType<typeof UtilityCostRecordDetails>;

let route: Partial<RouteLocation>;
const routerGoMock = vi.fn();

vi.mock('vue-router', () => ({
  useRoute: () => route,
  useRouter: () => ({ go: routerGoMock }),
}));

const utilityCostRecordSample = { id: 123 };

describe('Component Tests', () => {
  let alertService: AlertService;

  afterEach(() => {
    vi.resetAllMocks();
  });

  describe('UtilityCostRecord Management Detail Component', () => {
    let utilityCostRecordServiceStub: any;
    let mountOptions: MountingOptions<UtilityCostRecordDetailsComponentType>['global'];

    beforeEach(() => {
      route = {};
      utilityCostRecordServiceStub = {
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
          utilityCostRecordService: () => utilityCostRecordServiceStub,
        },
      };
    });

    describe('Navigate to details', () => {
      it('Should call load all on init', async () => {
        // GIVEN
        utilityCostRecordServiceStub.find.mockResolvedValue(utilityCostRecordSample);
        route = {
          params: {
            utilityCostRecordId: `${123}`,
          },
        };
        const wrapper = shallowMount(UtilityCostRecordDetails, { global: mountOptions });
        const comp = wrapper.vm;
        // WHEN
        await comp.$nextTick();

        // THEN
        expect(comp.utilityCostRecord).toMatchObject(utilityCostRecordSample);
      });
    });

    describe('Previous state', () => {
      it('Should go previous state', async () => {
        utilityCostRecordServiceStub.find.mockResolvedValue(utilityCostRecordSample);
        const wrapper = shallowMount(UtilityCostRecordDetails, { global: mountOptions });
        const comp = wrapper.vm;
        await comp.$nextTick();

        comp.previousState();
        await comp.$nextTick();

        expect(routerGoMock).toHaveBeenCalledWith(-1);
      });
    });
  });
});
