import { afterEach, beforeEach, describe, expect, it, vi } from 'vitest';
import { type RouteLocation } from 'vue-router';

import { type MountingOptions, shallowMount } from '@vue/test-utils';

import AlertService from '@/shared/alert/alert.service';

import IncidentSeverityDetails from './incident-severity-details.vue';

type IncidentSeverityDetailsComponentType = InstanceType<typeof IncidentSeverityDetails>;

let route: Partial<RouteLocation>;
const routerGoMock = vi.fn();

vi.mock('vue-router', () => ({
  useRoute: () => route,
  useRouter: () => ({ go: routerGoMock }),
}));

const incidentSeveritySample = { id: 123 };

describe('Component Tests', () => {
  let alertService: AlertService;

  afterEach(() => {
    vi.resetAllMocks();
  });

  describe('IncidentSeverity Management Detail Component', () => {
    let incidentSeverityServiceStub: any;
    let mountOptions: MountingOptions<IncidentSeverityDetailsComponentType>['global'];

    beforeEach(() => {
      route = {};
      incidentSeverityServiceStub = {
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
          incidentSeverityService: () => incidentSeverityServiceStub,
        },
      };
    });

    describe('Navigate to details', () => {
      it('Should call load all on init', async () => {
        // GIVEN
        incidentSeverityServiceStub.find.mockResolvedValue(incidentSeveritySample);
        route = {
          params: {
            incidentSeverityId: `${123}`,
          },
        };
        const wrapper = shallowMount(IncidentSeverityDetails, { global: mountOptions });
        const comp = wrapper.vm;
        // WHEN
        await comp.$nextTick();

        // THEN
        expect(comp.incidentSeverity).toMatchObject(incidentSeveritySample);
      });
    });

    describe('Previous state', () => {
      it('Should go previous state', async () => {
        incidentSeverityServiceStub.find.mockResolvedValue(incidentSeveritySample);
        const wrapper = shallowMount(IncidentSeverityDetails, { global: mountOptions });
        const comp = wrapper.vm;
        await comp.$nextTick();

        comp.previousState();
        await comp.$nextTick();

        expect(routerGoMock).toHaveBeenCalledWith(-1);
      });
    });
  });
});
