import { afterEach, beforeEach, describe, expect, it, vi } from 'vitest';
import { type RouteLocation } from 'vue-router';

import { type MountingOptions, shallowMount } from '@vue/test-utils';

import AlertService from '@/shared/alert/alert.service';

import WorkShiftDetails from './work-shift-details.vue';

type WorkShiftDetailsComponentType = InstanceType<typeof WorkShiftDetails>;

let route: Partial<RouteLocation>;
const routerGoMock = vi.fn();

vi.mock('vue-router', () => ({
  useRoute: () => route,
  useRouter: () => ({ go: routerGoMock }),
}));

const workShiftSample = { id: 123 };

describe('Component Tests', () => {
  let alertService: AlertService;

  afterEach(() => {
    vi.resetAllMocks();
  });

  describe('WorkShift Management Detail Component', () => {
    let workShiftServiceStub: any;
    let mountOptions: MountingOptions<WorkShiftDetailsComponentType>['global'];

    beforeEach(() => {
      route = {};
      workShiftServiceStub = {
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
          workShiftService: () => workShiftServiceStub,
        },
      };
    });

    describe('Navigate to details', () => {
      it('Should call load all on init', async () => {
        // GIVEN
        workShiftServiceStub.find.mockResolvedValue(workShiftSample);
        route = {
          params: {
            workShiftId: `${123}`,
          },
        };
        const wrapper = shallowMount(WorkShiftDetails, { global: mountOptions });
        const comp = wrapper.vm;
        // WHEN
        await comp.$nextTick();

        // THEN
        expect(comp.workShift).toMatchObject(workShiftSample);
      });
    });

    describe('Previous state', () => {
      it('Should go previous state', async () => {
        workShiftServiceStub.find.mockResolvedValue(workShiftSample);
        const wrapper = shallowMount(WorkShiftDetails, { global: mountOptions });
        const comp = wrapper.vm;
        await comp.$nextTick();

        comp.previousState();
        await comp.$nextTick();

        expect(routerGoMock).toHaveBeenCalledWith(-1);
      });
    });
  });
});
