import { afterEach, beforeEach, describe, expect, it, vi } from 'vitest';
import { type RouteLocation } from 'vue-router';

import { type MountingOptions, shallowMount } from '@vue/test-utils';

import AlertService from '@/shared/alert/alert.service';

import QualityIssueDetails from './quality-issue-details.vue';

type QualityIssueDetailsComponentType = InstanceType<typeof QualityIssueDetails>;

let route: Partial<RouteLocation>;
const routerGoMock = vi.fn();

vi.mock('vue-router', () => ({
  useRoute: () => route,
  useRouter: () => ({ go: routerGoMock }),
}));

const qualityIssueSample = { id: 123 };

describe('Component Tests', () => {
  let alertService: AlertService;

  afterEach(() => {
    vi.resetAllMocks();
  });

  describe('QualityIssue Management Detail Component', () => {
    let qualityIssueServiceStub: any;
    let mountOptions: MountingOptions<QualityIssueDetailsComponentType>['global'];

    beforeEach(() => {
      route = {};
      qualityIssueServiceStub = {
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
          qualityIssueService: () => qualityIssueServiceStub,
        },
      };
    });

    describe('Navigate to details', () => {
      it('Should call load all on init', async () => {
        // GIVEN
        qualityIssueServiceStub.find.mockResolvedValue(qualityIssueSample);
        route = {
          params: {
            qualityIssueId: `${123}`,
          },
        };
        const wrapper = shallowMount(QualityIssueDetails, { global: mountOptions });
        const comp = wrapper.vm;
        // WHEN
        await comp.$nextTick();

        // THEN
        expect(comp.qualityIssue).toMatchObject(qualityIssueSample);
      });
    });

    describe('Previous state', () => {
      it('Should go previous state', async () => {
        qualityIssueServiceStub.find.mockResolvedValue(qualityIssueSample);
        const wrapper = shallowMount(QualityIssueDetails, { global: mountOptions });
        const comp = wrapper.vm;
        await comp.$nextTick();

        comp.previousState();
        await comp.$nextTick();

        expect(routerGoMock).toHaveBeenCalledWith(-1);
      });
    });
  });
});
