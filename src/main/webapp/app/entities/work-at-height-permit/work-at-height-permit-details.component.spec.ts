import { afterEach, beforeEach, describe, expect, it, vi } from 'vitest';
import { type RouteLocation } from 'vue-router';

import { type MountingOptions, shallowMount } from '@vue/test-utils';

import AlertService from '@/shared/alert/alert.service';

import WorkAtHeightPermitDetails from './work-at-height-permit-details.vue';

type WorkAtHeightPermitDetailsComponentType = InstanceType<typeof WorkAtHeightPermitDetails>;

let route: Partial<RouteLocation>;
const routerGoMock = vi.fn();

vi.mock('vue-router', () => ({
  useRoute: () => route,
  useRouter: () => ({ go: routerGoMock }),
}));

const workAtHeightPermitSample = { id: 123 };

describe('Component Tests', () => {
  let alertService: AlertService;

  afterEach(() => {
    vi.resetAllMocks();
  });

  describe('WorkAtHeightPermit Management Detail Component', () => {
    let workAtHeightPermitServiceStub: any;
    let mountOptions: MountingOptions<WorkAtHeightPermitDetailsComponentType>['global'];

    beforeEach(() => {
      route = {};
      workAtHeightPermitServiceStub = {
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
          workAtHeightPermitService: () => workAtHeightPermitServiceStub,
        },
      };
    });

    describe('Navigate to details', () => {
      it('Should call load all on init', async () => {
        // GIVEN
        workAtHeightPermitServiceStub.find.mockResolvedValue(workAtHeightPermitSample);
        route = {
          params: {
            workAtHeightPermitId: `${123}`,
          },
        };
        const wrapper = shallowMount(WorkAtHeightPermitDetails, { global: mountOptions });
        const comp = wrapper.vm;
        // WHEN
        await comp.$nextTick();

        // THEN
        expect(comp.workAtHeightPermit).toMatchObject(workAtHeightPermitSample);
      });
    });

    describe('Previous state', () => {
      it('Should go previous state', async () => {
        workAtHeightPermitServiceStub.find.mockResolvedValue(workAtHeightPermitSample);
        const wrapper = shallowMount(WorkAtHeightPermitDetails, { global: mountOptions });
        const comp = wrapper.vm;
        await comp.$nextTick();

        comp.previousState();
        await comp.$nextTick();

        expect(routerGoMock).toHaveBeenCalledWith(-1);
      });
    });
  });
});
