import { afterEach, beforeEach, describe, expect, it, vi } from 'vitest';
import { type RouteLocation } from 'vue-router';

import { type MountingOptions, shallowMount } from '@vue/test-utils';

import AlertService from '@/shared/alert/alert.service';

import SolarFaultDiagnosisDetails from './solar-fault-diagnosis-details.vue';

type SolarFaultDiagnosisDetailsComponentType = InstanceType<typeof SolarFaultDiagnosisDetails>;

let route: Partial<RouteLocation>;
const routerGoMock = vi.fn();

vi.mock('vue-router', () => ({
  useRoute: () => route,
  useRouter: () => ({ go: routerGoMock }),
}));

const solarFaultDiagnosisSample = { id: 123 };

describe('Component Tests', () => {
  let alertService: AlertService;

  afterEach(() => {
    vi.resetAllMocks();
  });

  describe('SolarFaultDiagnosis Management Detail Component', () => {
    let solarFaultDiagnosisServiceStub: any;
    let mountOptions: MountingOptions<SolarFaultDiagnosisDetailsComponentType>['global'];

    beforeEach(() => {
      route = {};
      solarFaultDiagnosisServiceStub = {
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
          solarFaultDiagnosisService: () => solarFaultDiagnosisServiceStub,
        },
      };
    });

    describe('Navigate to details', () => {
      it('Should call load all on init', async () => {
        // GIVEN
        solarFaultDiagnosisServiceStub.find.mockResolvedValue(solarFaultDiagnosisSample);
        route = {
          params: {
            solarFaultDiagnosisId: `${123}`,
          },
        };
        const wrapper = shallowMount(SolarFaultDiagnosisDetails, { global: mountOptions });
        const comp = wrapper.vm;
        // WHEN
        await comp.$nextTick();

        // THEN
        expect(comp.solarFaultDiagnosis).toMatchObject(solarFaultDiagnosisSample);
      });
    });

    describe('Previous state', () => {
      it('Should go previous state', async () => {
        solarFaultDiagnosisServiceStub.find.mockResolvedValue(solarFaultDiagnosisSample);
        const wrapper = shallowMount(SolarFaultDiagnosisDetails, { global: mountOptions });
        const comp = wrapper.vm;
        await comp.$nextTick();

        comp.previousState();
        await comp.$nextTick();

        expect(routerGoMock).toHaveBeenCalledWith(-1);
      });
    });
  });
});
