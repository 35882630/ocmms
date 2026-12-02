import { afterEach, beforeEach, describe, expect, it, vi } from 'vitest';
import { type RouteLocation } from 'vue-router';

import { type MountingOptions, shallowMount } from '@vue/test-utils';

import AlertService from '@/shared/alert/alert.service';

import WorkPermitPpeDetails from './work-permit-ppe-details.vue';

type WorkPermitPpeDetailsComponentType = InstanceType<typeof WorkPermitPpeDetails>;

let route: Partial<RouteLocation>;
const routerGoMock = vi.fn();

vi.mock('vue-router', () => ({
  useRoute: () => route,
  useRouter: () => ({ go: routerGoMock }),
}));

const workPermitPpeSample = { id: 123 };

describe('Component Tests', () => {
  let alertService: AlertService;

  afterEach(() => {
    vi.resetAllMocks();
  });

  describe('WorkPermitPpe Management Detail Component', () => {
    let workPermitPpeServiceStub: any;
    let mountOptions: MountingOptions<WorkPermitPpeDetailsComponentType>['global'];

    beforeEach(() => {
      route = {};
      workPermitPpeServiceStub = {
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
          workPermitPpeService: () => workPermitPpeServiceStub,
        },
      };
    });

    describe('Navigate to details', () => {
      it('Should call load all on init', async () => {
        // GIVEN
        workPermitPpeServiceStub.find.mockResolvedValue(workPermitPpeSample);
        route = {
          params: {
            workPermitPpeId: `${123}`,
          },
        };
        const wrapper = shallowMount(WorkPermitPpeDetails, { global: mountOptions });
        const comp = wrapper.vm;
        // WHEN
        await comp.$nextTick();

        // THEN
        expect(comp.workPermitPpe).toMatchObject(workPermitPpeSample);
      });
    });

    describe('Previous state', () => {
      it('Should go previous state', async () => {
        workPermitPpeServiceStub.find.mockResolvedValue(workPermitPpeSample);
        const wrapper = shallowMount(WorkPermitPpeDetails, { global: mountOptions });
        const comp = wrapper.vm;
        await comp.$nextTick();

        comp.previousState();
        await comp.$nextTick();

        expect(routerGoMock).toHaveBeenCalledWith(-1);
      });
    });
  });
});
