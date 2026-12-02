import { afterEach, beforeEach, describe, expect, it, vi } from 'vitest';
import { type RouteLocation } from 'vue-router';

import { type MountingOptions, shallowMount } from '@vue/test-utils';

import AlertService from '@/shared/alert/alert.service';

import InspectionStandardItemDetails from './inspection-standard-item-details.vue';

type InspectionStandardItemDetailsComponentType = InstanceType<typeof InspectionStandardItemDetails>;

let route: Partial<RouteLocation>;
const routerGoMock = vi.fn();

vi.mock('vue-router', () => ({
  useRoute: () => route,
  useRouter: () => ({ go: routerGoMock }),
}));

const inspectionStandardItemSample = { id: 123 };

describe('Component Tests', () => {
  let alertService: AlertService;

  afterEach(() => {
    vi.resetAllMocks();
  });

  describe('InspectionStandardItem Management Detail Component', () => {
    let inspectionStandardItemServiceStub: any;
    let mountOptions: MountingOptions<InspectionStandardItemDetailsComponentType>['global'];

    beforeEach(() => {
      route = {};
      inspectionStandardItemServiceStub = {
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
          inspectionStandardItemService: () => inspectionStandardItemServiceStub,
        },
      };
    });

    describe('Navigate to details', () => {
      it('Should call load all on init', async () => {
        // GIVEN
        inspectionStandardItemServiceStub.find.mockResolvedValue(inspectionStandardItemSample);
        route = {
          params: {
            inspectionStandardItemId: `${123}`,
          },
        };
        const wrapper = shallowMount(InspectionStandardItemDetails, { global: mountOptions });
        const comp = wrapper.vm;
        // WHEN
        await comp.$nextTick();

        // THEN
        expect(comp.inspectionStandardItem).toMatchObject(inspectionStandardItemSample);
      });
    });

    describe('Previous state', () => {
      it('Should go previous state', async () => {
        inspectionStandardItemServiceStub.find.mockResolvedValue(inspectionStandardItemSample);
        const wrapper = shallowMount(InspectionStandardItemDetails, { global: mountOptions });
        const comp = wrapper.vm;
        await comp.$nextTick();

        comp.previousState();
        await comp.$nextTick();

        expect(routerGoMock).toHaveBeenCalledWith(-1);
      });
    });
  });
});
