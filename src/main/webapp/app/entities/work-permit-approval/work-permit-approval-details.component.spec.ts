import { afterEach, beforeEach, describe, expect, it, vi } from 'vitest';
import { type RouteLocation } from 'vue-router';

import { type MountingOptions, shallowMount } from '@vue/test-utils';

import AlertService from '@/shared/alert/alert.service';

import WorkPermitApprovalDetails from './work-permit-approval-details.vue';

type WorkPermitApprovalDetailsComponentType = InstanceType<typeof WorkPermitApprovalDetails>;

let route: Partial<RouteLocation>;
const routerGoMock = vi.fn();

vi.mock('vue-router', () => ({
  useRoute: () => route,
  useRouter: () => ({ go: routerGoMock }),
}));

const workPermitApprovalSample = { id: 123 };

describe('Component Tests', () => {
  let alertService: AlertService;

  afterEach(() => {
    vi.resetAllMocks();
  });

  describe('WorkPermitApproval Management Detail Component', () => {
    let workPermitApprovalServiceStub: any;
    let mountOptions: MountingOptions<WorkPermitApprovalDetailsComponentType>['global'];

    beforeEach(() => {
      route = {};
      workPermitApprovalServiceStub = {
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
          workPermitApprovalService: () => workPermitApprovalServiceStub,
        },
      };
    });

    describe('Navigate to details', () => {
      it('Should call load all on init', async () => {
        // GIVEN
        workPermitApprovalServiceStub.find.mockResolvedValue(workPermitApprovalSample);
        route = {
          params: {
            workPermitApprovalId: `${123}`,
          },
        };
        const wrapper = shallowMount(WorkPermitApprovalDetails, { global: mountOptions });
        const comp = wrapper.vm;
        // WHEN
        await comp.$nextTick();

        // THEN
        expect(comp.workPermitApproval).toMatchObject(workPermitApprovalSample);
      });
    });

    describe('Previous state', () => {
      it('Should go previous state', async () => {
        workPermitApprovalServiceStub.find.mockResolvedValue(workPermitApprovalSample);
        const wrapper = shallowMount(WorkPermitApprovalDetails, { global: mountOptions });
        const comp = wrapper.vm;
        await comp.$nextTick();

        comp.previousState();
        await comp.$nextTick();

        expect(routerGoMock).toHaveBeenCalledWith(-1);
      });
    });
  });
});
