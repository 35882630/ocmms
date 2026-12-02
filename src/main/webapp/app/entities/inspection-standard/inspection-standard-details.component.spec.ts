import { afterEach, beforeEach, describe, expect, it, vi } from 'vitest';
import { type RouteLocation } from 'vue-router';

import { type MountingOptions, shallowMount } from '@vue/test-utils';

import AlertService from '@/shared/alert/alert.service';

import InspectionStandardDetails from './inspection-standard-details.vue';

type InspectionStandardDetailsComponentType = InstanceType<typeof InspectionStandardDetails>;

let route: Partial<RouteLocation>;
const routerGoMock = vi.fn();

vi.mock('vue-router', () => ({
  useRoute: () => route,
  useRouter: () => ({ go: routerGoMock }),
}));

const inspectionStandardSample = { id: 123 };

describe('Component Tests', () => {
  let alertService: AlertService;

  afterEach(() => {
    vi.resetAllMocks();
  });

  describe('InspectionStandard Management Detail Component', () => {
    let inspectionStandardServiceStub: any;
    let mountOptions: MountingOptions<InspectionStandardDetailsComponentType>['global'];

    beforeEach(() => {
      route = {};
      inspectionStandardServiceStub = {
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
          inspectionStandardService: () => inspectionStandardServiceStub,
        },
      };
    });

    describe('Navigate to details', () => {
      it('Should call load all on init', async () => {
        // GIVEN
        inspectionStandardServiceStub.find.mockResolvedValue(inspectionStandardSample);
        route = {
          params: {
            inspectionStandardId: `${123}`,
          },
        };
        const wrapper = shallowMount(InspectionStandardDetails, { global: mountOptions });
        const comp = wrapper.vm;
        // WHEN
        await comp.$nextTick();

        // THEN
        expect(comp.inspectionStandard).toMatchObject(inspectionStandardSample);
      });
    });

    describe('Previous state', () => {
      it('Should go previous state', async () => {
        inspectionStandardServiceStub.find.mockResolvedValue(inspectionStandardSample);
        const wrapper = shallowMount(InspectionStandardDetails, { global: mountOptions });
        const comp = wrapper.vm;
        await comp.$nextTick();

        comp.previousState();
        await comp.$nextTick();

        expect(routerGoMock).toHaveBeenCalledWith(-1);
      });
    });
  });
});
