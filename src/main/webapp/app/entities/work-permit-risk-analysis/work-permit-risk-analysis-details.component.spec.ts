import { afterEach, beforeEach, describe, expect, it, vi } from 'vitest';
import { type RouteLocation } from 'vue-router';

import { type MountingOptions, shallowMount } from '@vue/test-utils';

import AlertService from '@/shared/alert/alert.service';

import WorkPermitRiskAnalysisDetails from './work-permit-risk-analysis-details.vue';

type WorkPermitRiskAnalysisDetailsComponentType = InstanceType<typeof WorkPermitRiskAnalysisDetails>;

let route: Partial<RouteLocation>;
const routerGoMock = vi.fn();

vi.mock('vue-router', () => ({
  useRoute: () => route,
  useRouter: () => ({ go: routerGoMock }),
}));

const workPermitRiskAnalysisSample = { id: 123 };

describe('Component Tests', () => {
  let alertService: AlertService;

  afterEach(() => {
    vi.resetAllMocks();
  });

  describe('WorkPermitRiskAnalysis Management Detail Component', () => {
    let workPermitRiskAnalysisServiceStub: any;
    let mountOptions: MountingOptions<WorkPermitRiskAnalysisDetailsComponentType>['global'];

    beforeEach(() => {
      route = {};
      workPermitRiskAnalysisServiceStub = {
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
          workPermitRiskAnalysisService: () => workPermitRiskAnalysisServiceStub,
        },
      };
    });

    describe('Navigate to details', () => {
      it('Should call load all on init', async () => {
        // GIVEN
        workPermitRiskAnalysisServiceStub.find.mockResolvedValue(workPermitRiskAnalysisSample);
        route = {
          params: {
            workPermitRiskAnalysisId: `${123}`,
          },
        };
        const wrapper = shallowMount(WorkPermitRiskAnalysisDetails, { global: mountOptions });
        const comp = wrapper.vm;
        // WHEN
        await comp.$nextTick();

        // THEN
        expect(comp.workPermitRiskAnalysis).toMatchObject(workPermitRiskAnalysisSample);
      });
    });

    describe('Previous state', () => {
      it('Should go previous state', async () => {
        workPermitRiskAnalysisServiceStub.find.mockResolvedValue(workPermitRiskAnalysisSample);
        const wrapper = shallowMount(WorkPermitRiskAnalysisDetails, { global: mountOptions });
        const comp = wrapper.vm;
        await comp.$nextTick();

        comp.previousState();
        await comp.$nextTick();

        expect(routerGoMock).toHaveBeenCalledWith(-1);
      });
    });
  });
});
