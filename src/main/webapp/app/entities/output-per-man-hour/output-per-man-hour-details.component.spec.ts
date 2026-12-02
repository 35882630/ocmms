import { afterEach, beforeEach, describe, expect, it, vi } from 'vitest';
import { type RouteLocation } from 'vue-router';

import { type MountingOptions, shallowMount } from '@vue/test-utils';

import AlertService from '@/shared/alert/alert.service';

import OutputPerManHourDetails from './output-per-man-hour-details.vue';

type OutputPerManHourDetailsComponentType = InstanceType<typeof OutputPerManHourDetails>;

let route: Partial<RouteLocation>;
const routerGoMock = vi.fn();

vi.mock('vue-router', () => ({
  useRoute: () => route,
  useRouter: () => ({ go: routerGoMock }),
}));

const outputPerManHourSample = { id: 123 };

describe('Component Tests', () => {
  let alertService: AlertService;

  afterEach(() => {
    vi.resetAllMocks();
  });

  describe('OutputPerManHour Management Detail Component', () => {
    let outputPerManHourServiceStub: any;
    let mountOptions: MountingOptions<OutputPerManHourDetailsComponentType>['global'];

    beforeEach(() => {
      route = {};
      outputPerManHourServiceStub = {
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
          outputPerManHourService: () => outputPerManHourServiceStub,
        },
      };
    });

    describe('Navigate to details', () => {
      it('Should call load all on init', async () => {
        // GIVEN
        outputPerManHourServiceStub.find.mockResolvedValue(outputPerManHourSample);
        route = {
          params: {
            outputPerManHourId: `${123}`,
          },
        };
        const wrapper = shallowMount(OutputPerManHourDetails, { global: mountOptions });
        const comp = wrapper.vm;
        // WHEN
        await comp.$nextTick();

        // THEN
        expect(comp.outputPerManHour).toMatchObject(outputPerManHourSample);
      });
    });

    describe('Previous state', () => {
      it('Should go previous state', async () => {
        outputPerManHourServiceStub.find.mockResolvedValue(outputPerManHourSample);
        const wrapper = shallowMount(OutputPerManHourDetails, { global: mountOptions });
        const comp = wrapper.vm;
        await comp.$nextTick();

        comp.previousState();
        await comp.$nextTick();

        expect(routerGoMock).toHaveBeenCalledWith(-1);
      });
    });
  });
});
