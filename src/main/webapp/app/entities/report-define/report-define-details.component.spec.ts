import { afterEach, beforeEach, describe, expect, it, vi } from 'vitest';
import { type RouteLocation } from 'vue-router';

import { type MountingOptions, shallowMount } from '@vue/test-utils';

import AlertService from '@/shared/alert/alert.service';

import ReportDefineDetails from './report-define-details.vue';

type ReportDefineDetailsComponentType = InstanceType<typeof ReportDefineDetails>;

let route: Partial<RouteLocation>;
const routerGoMock = vi.fn();

vi.mock('vue-router', () => ({
  useRoute: () => route,
  useRouter: () => ({ go: routerGoMock }),
}));

const reportDefineSample = { id: 123 };

describe('Component Tests', () => {
  let alertService: AlertService;

  afterEach(() => {
    vi.resetAllMocks();
  });

  describe('ReportDefine Management Detail Component', () => {
    let reportDefineServiceStub: any;
    let mountOptions: MountingOptions<ReportDefineDetailsComponentType>['global'];

    beforeEach(() => {
      route = {};
      reportDefineServiceStub = {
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
          reportDefineService: () => reportDefineServiceStub,
        },
      };
    });

    describe('Navigate to details', () => {
      it('Should call load all on init', async () => {
        // GIVEN
        reportDefineServiceStub.find.mockResolvedValue(reportDefineSample);
        route = {
          params: {
            reportDefineId: `${123}`,
          },
        };
        const wrapper = shallowMount(ReportDefineDetails, { global: mountOptions });
        const comp = wrapper.vm;
        // WHEN
        await comp.$nextTick();

        // THEN
        expect(comp.reportDefine).toMatchObject(reportDefineSample);
      });
    });

    describe('Previous state', () => {
      it('Should go previous state', async () => {
        reportDefineServiceStub.find.mockResolvedValue(reportDefineSample);
        const wrapper = shallowMount(ReportDefineDetails, { global: mountOptions });
        const comp = wrapper.vm;
        await comp.$nextTick();

        comp.previousState();
        await comp.$nextTick();

        expect(routerGoMock).toHaveBeenCalledWith(-1);
      });
    });
  });
});
