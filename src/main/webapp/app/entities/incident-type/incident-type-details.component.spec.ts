import { afterEach, beforeEach, describe, expect, it, vi } from 'vitest';
import { type RouteLocation } from 'vue-router';

import { type MountingOptions, shallowMount } from '@vue/test-utils';

import AlertService from '@/shared/alert/alert.service';

import IncidentTypeDetails from './incident-type-details.vue';

type IncidentTypeDetailsComponentType = InstanceType<typeof IncidentTypeDetails>;

let route: Partial<RouteLocation>;
const routerGoMock = vi.fn();

vi.mock('vue-router', () => ({
  useRoute: () => route,
  useRouter: () => ({ go: routerGoMock }),
}));

const incidentTypeSample = { id: 123 };

describe('Component Tests', () => {
  let alertService: AlertService;

  afterEach(() => {
    vi.resetAllMocks();
  });

  describe('IncidentType Management Detail Component', () => {
    let incidentTypeServiceStub: any;
    let mountOptions: MountingOptions<IncidentTypeDetailsComponentType>['global'];

    beforeEach(() => {
      route = {};
      incidentTypeServiceStub = {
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
          incidentTypeService: () => incidentTypeServiceStub,
        },
      };
    });

    describe('Navigate to details', () => {
      it('Should call load all on init', async () => {
        // GIVEN
        incidentTypeServiceStub.find.mockResolvedValue(incidentTypeSample);
        route = {
          params: {
            incidentTypeId: `${123}`,
          },
        };
        const wrapper = shallowMount(IncidentTypeDetails, { global: mountOptions });
        const comp = wrapper.vm;
        // WHEN
        await comp.$nextTick();

        // THEN
        expect(comp.incidentType).toMatchObject(incidentTypeSample);
      });
    });

    describe('Previous state', () => {
      it('Should go previous state', async () => {
        incidentTypeServiceStub.find.mockResolvedValue(incidentTypeSample);
        const wrapper = shallowMount(IncidentTypeDetails, { global: mountOptions });
        const comp = wrapper.vm;
        await comp.$nextTick();

        comp.previousState();
        await comp.$nextTick();

        expect(routerGoMock).toHaveBeenCalledWith(-1);
      });
    });
  });
});
