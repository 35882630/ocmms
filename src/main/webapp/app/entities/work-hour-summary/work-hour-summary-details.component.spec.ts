import { afterEach, beforeEach, describe, expect, it, vi } from 'vitest';
import { type RouteLocation } from 'vue-router';

import { type MountingOptions, shallowMount } from '@vue/test-utils';

import AlertService from '@/shared/alert/alert.service';

import WorkHourSummaryDetails from './work-hour-summary-details.vue';

type WorkHourSummaryDetailsComponentType = InstanceType<typeof WorkHourSummaryDetails>;

let route: Partial<RouteLocation>;
const routerGoMock = vi.fn();

vi.mock('vue-router', () => ({
  useRoute: () => route,
  useRouter: () => ({ go: routerGoMock }),
}));

const workHourSummarySample = { id: 123 };

describe('Component Tests', () => {
  let alertService: AlertService;

  afterEach(() => {
    vi.resetAllMocks();
  });

  describe('WorkHourSummary Management Detail Component', () => {
    let workHourSummaryServiceStub: any;
    let mountOptions: MountingOptions<WorkHourSummaryDetailsComponentType>['global'];

    beforeEach(() => {
      route = {};
      workHourSummaryServiceStub = {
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
          workHourSummaryService: () => workHourSummaryServiceStub,
        },
      };
    });

    describe('Navigate to details', () => {
      it('Should call load all on init', async () => {
        // GIVEN
        workHourSummaryServiceStub.find.mockResolvedValue(workHourSummarySample);
        route = {
          params: {
            workHourSummaryId: `${123}`,
          },
        };
        const wrapper = shallowMount(WorkHourSummaryDetails, { global: mountOptions });
        const comp = wrapper.vm;
        // WHEN
        await comp.$nextTick();

        // THEN
        expect(comp.workHourSummary).toMatchObject(workHourSummarySample);
      });
    });

    describe('Previous state', () => {
      it('Should go previous state', async () => {
        workHourSummaryServiceStub.find.mockResolvedValue(workHourSummarySample);
        const wrapper = shallowMount(WorkHourSummaryDetails, { global: mountOptions });
        const comp = wrapper.vm;
        await comp.$nextTick();

        comp.previousState();
        await comp.$nextTick();

        expect(routerGoMock).toHaveBeenCalledWith(-1);
      });
    });
  });
});
