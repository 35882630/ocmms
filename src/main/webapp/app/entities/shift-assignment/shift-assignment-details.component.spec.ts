import { afterEach, beforeEach, describe, expect, it, vi } from 'vitest';
import { type RouteLocation } from 'vue-router';

import { type MountingOptions, shallowMount } from '@vue/test-utils';

import AlertService from '@/shared/alert/alert.service';

import ShiftAssignmentDetails from './shift-assignment-details.vue';

type ShiftAssignmentDetailsComponentType = InstanceType<typeof ShiftAssignmentDetails>;

let route: Partial<RouteLocation>;
const routerGoMock = vi.fn();

vi.mock('vue-router', () => ({
  useRoute: () => route,
  useRouter: () => ({ go: routerGoMock }),
}));

const shiftAssignmentSample = { id: 123 };

describe('Component Tests', () => {
  let alertService: AlertService;

  afterEach(() => {
    vi.resetAllMocks();
  });

  describe('ShiftAssignment Management Detail Component', () => {
    let shiftAssignmentServiceStub: any;
    let mountOptions: MountingOptions<ShiftAssignmentDetailsComponentType>['global'];

    beforeEach(() => {
      route = {};
      shiftAssignmentServiceStub = {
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
          shiftAssignmentService: () => shiftAssignmentServiceStub,
        },
      };
    });

    describe('Navigate to details', () => {
      it('Should call load all on init', async () => {
        // GIVEN
        shiftAssignmentServiceStub.find.mockResolvedValue(shiftAssignmentSample);
        route = {
          params: {
            shiftAssignmentId: `${123}`,
          },
        };
        const wrapper = shallowMount(ShiftAssignmentDetails, { global: mountOptions });
        const comp = wrapper.vm;
        // WHEN
        await comp.$nextTick();

        // THEN
        expect(comp.shiftAssignment).toMatchObject(shiftAssignmentSample);
      });
    });

    describe('Previous state', () => {
      it('Should go previous state', async () => {
        shiftAssignmentServiceStub.find.mockResolvedValue(shiftAssignmentSample);
        const wrapper = shallowMount(ShiftAssignmentDetails, { global: mountOptions });
        const comp = wrapper.vm;
        await comp.$nextTick();

        comp.previousState();
        await comp.$nextTick();

        expect(routerGoMock).toHaveBeenCalledWith(-1);
      });
    });
  });
});
