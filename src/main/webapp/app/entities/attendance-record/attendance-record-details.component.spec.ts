import { afterEach, beforeEach, describe, expect, it, vi } from 'vitest';
import { type RouteLocation } from 'vue-router';

import { type MountingOptions, shallowMount } from '@vue/test-utils';

import AlertService from '@/shared/alert/alert.service';

import AttendanceRecordDetails from './attendance-record-details.vue';

type AttendanceRecordDetailsComponentType = InstanceType<typeof AttendanceRecordDetails>;

let route: Partial<RouteLocation>;
const routerGoMock = vi.fn();

vi.mock('vue-router', () => ({
  useRoute: () => route,
  useRouter: () => ({ go: routerGoMock }),
}));

const attendanceRecordSample = { id: 123 };

describe('Component Tests', () => {
  let alertService: AlertService;

  afterEach(() => {
    vi.resetAllMocks();
  });

  describe('AttendanceRecord Management Detail Component', () => {
    let attendanceRecordServiceStub: any;
    let mountOptions: MountingOptions<AttendanceRecordDetailsComponentType>['global'];

    beforeEach(() => {
      route = {};
      attendanceRecordServiceStub = {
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
          attendanceRecordService: () => attendanceRecordServiceStub,
        },
      };
    });

    describe('Navigate to details', () => {
      it('Should call load all on init', async () => {
        // GIVEN
        attendanceRecordServiceStub.find.mockResolvedValue(attendanceRecordSample);
        route = {
          params: {
            attendanceRecordId: `${123}`,
          },
        };
        const wrapper = shallowMount(AttendanceRecordDetails, { global: mountOptions });
        const comp = wrapper.vm;
        // WHEN
        await comp.$nextTick();

        // THEN
        expect(comp.attendanceRecord).toMatchObject(attendanceRecordSample);
      });
    });

    describe('Previous state', () => {
      it('Should go previous state', async () => {
        attendanceRecordServiceStub.find.mockResolvedValue(attendanceRecordSample);
        const wrapper = shallowMount(AttendanceRecordDetails, { global: mountOptions });
        const comp = wrapper.vm;
        await comp.$nextTick();

        comp.previousState();
        await comp.$nextTick();

        expect(routerGoMock).toHaveBeenCalledWith(-1);
      });
    });
  });
});
