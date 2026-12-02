import { afterEach, beforeEach, describe, expect, it, vi } from 'vitest';
import { type RouteLocation } from 'vue-router';

import { type MountingOptions, shallowMount } from '@vue/test-utils';

import AlertService from '@/shared/alert/alert.service';

import ReportTemplateDetails from './report-template-details.vue';

type ReportTemplateDetailsComponentType = InstanceType<typeof ReportTemplateDetails>;

let route: Partial<RouteLocation>;
const routerGoMock = vi.fn();

vi.mock('vue-router', () => ({
  useRoute: () => route,
  useRouter: () => ({ go: routerGoMock }),
}));

const reportTemplateSample = { id: 123 };

describe('Component Tests', () => {
  let alertService: AlertService;

  afterEach(() => {
    vi.resetAllMocks();
  });

  describe('ReportTemplate Management Detail Component', () => {
    let reportTemplateServiceStub: any;
    let mountOptions: MountingOptions<ReportTemplateDetailsComponentType>['global'];

    beforeEach(() => {
      route = {};
      reportTemplateServiceStub = {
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
          reportTemplateService: () => reportTemplateServiceStub,
        },
      };
    });

    describe('Navigate to details', () => {
      it('Should call load all on init', async () => {
        // GIVEN
        reportTemplateServiceStub.find.mockResolvedValue(reportTemplateSample);
        route = {
          params: {
            reportTemplateId: `${123}`,
          },
        };
        const wrapper = shallowMount(ReportTemplateDetails, { global: mountOptions });
        const comp = wrapper.vm;
        // WHEN
        await comp.$nextTick();

        // THEN
        expect(comp.reportTemplate).toMatchObject(reportTemplateSample);
      });
    });

    describe('Previous state', () => {
      it('Should go previous state', async () => {
        reportTemplateServiceStub.find.mockResolvedValue(reportTemplateSample);
        const wrapper = shallowMount(ReportTemplateDetails, { global: mountOptions });
        const comp = wrapper.vm;
        await comp.$nextTick();

        comp.previousState();
        await comp.$nextTick();

        expect(routerGoMock).toHaveBeenCalledWith(-1);
      });
    });
  });
});
