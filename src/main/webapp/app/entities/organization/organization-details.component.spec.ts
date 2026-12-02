import { afterEach, beforeEach, describe, expect, it, vi } from 'vitest';
import { type RouteLocation } from 'vue-router';

import { type MountingOptions, shallowMount } from '@vue/test-utils';

import AlertService from '@/shared/alert/alert.service';

import OrganizationDetails from './organization-details.vue';

type OrganizationDetailsComponentType = InstanceType<typeof OrganizationDetails>;

let route: Partial<RouteLocation>;
const routerGoMock = vi.fn();

vi.mock('vue-router', () => ({
  useRoute: () => route,
  useRouter: () => ({ go: routerGoMock }),
}));

const organizationSample = { id: 123 };

describe('Component Tests', () => {
  let alertService: AlertService;

  afterEach(() => {
    vi.resetAllMocks();
  });

  describe('Organization Management Detail Component', () => {
    let organizationServiceStub: any;
    let mountOptions: MountingOptions<OrganizationDetailsComponentType>['global'];

    beforeEach(() => {
      route = {};
      organizationServiceStub = {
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
          organizationService: () => organizationServiceStub,
        },
      };
    });

    describe('Navigate to details', () => {
      it('Should call load all on init', async () => {
        // GIVEN
        organizationServiceStub.find.mockResolvedValue(organizationSample);
        route = {
          params: {
            organizationId: `${123}`,
          },
        };
        const wrapper = shallowMount(OrganizationDetails, { global: mountOptions });
        const comp = wrapper.vm;
        // WHEN
        await comp.$nextTick();

        // THEN
        expect(comp.organization).toMatchObject(organizationSample);
      });
    });

    describe('Previous state', () => {
      it('Should go previous state', async () => {
        organizationServiceStub.find.mockResolvedValue(organizationSample);
        const wrapper = shallowMount(OrganizationDetails, { global: mountOptions });
        const comp = wrapper.vm;
        await comp.$nextTick();

        comp.previousState();
        await comp.$nextTick();

        expect(routerGoMock).toHaveBeenCalledWith(-1);
      });
    });
  });
});
