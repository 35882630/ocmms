import { afterEach, beforeEach, describe, expect, it, vi } from 'vitest';
import { type RouteLocation } from 'vue-router';

import { type MountingOptions, shallowMount } from '@vue/test-utils';

import AlertService from '@/shared/alert/alert.service';

import WorkPermitDetails from './work-permit-details.vue';

type WorkPermitDetailsComponentType = InstanceType<typeof WorkPermitDetails>;

let route: Partial<RouteLocation>;
const routerGoMock = vi.fn();

vi.mock('vue-router', () => ({
  useRoute: () => route,
  useRouter: () => ({ go: routerGoMock }),
}));

const workPermitSample = { id: 123 };

describe('Component Tests', () => {
  let alertService: AlertService;

  afterEach(() => {
    vi.resetAllMocks();
  });

  describe('WorkPermit Management Detail Component', () => {
    let workPermitServiceStub: any;
    let mountOptions: MountingOptions<WorkPermitDetailsComponentType>['global'];

    beforeEach(() => {
      route = {};
      workPermitServiceStub = {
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
          workPermitService: () => workPermitServiceStub,
        },
      };
    });

    describe('Navigate to details', () => {
      it('Should call load all on init', async () => {
        // GIVEN
        workPermitServiceStub.find.mockResolvedValue(workPermitSample);
        route = {
          params: {
            workPermitId: `${123}`,
          },
        };
        const wrapper = shallowMount(WorkPermitDetails, { global: mountOptions });
        const comp = wrapper.vm;
        // WHEN
        await comp.$nextTick();

        // THEN
        expect(comp.workPermit).toMatchObject(workPermitSample);
      });
    });

    describe('Previous state', () => {
      it('Should go previous state', async () => {
        workPermitServiceStub.find.mockResolvedValue(workPermitSample);
        const wrapper = shallowMount(WorkPermitDetails, { global: mountOptions });
        const comp = wrapper.vm;
        await comp.$nextTick();

        comp.previousState();
        await comp.$nextTick();

        expect(routerGoMock).toHaveBeenCalledWith(-1);
      });
    });
  });
});
