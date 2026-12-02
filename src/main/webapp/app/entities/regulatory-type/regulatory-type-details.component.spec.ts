import { afterEach, beforeEach, describe, expect, it, vi } from 'vitest';
import { type RouteLocation } from 'vue-router';

import { type MountingOptions, shallowMount } from '@vue/test-utils';

import AlertService from '@/shared/alert/alert.service';

import RegulatoryTypeDetails from './regulatory-type-details.vue';

type RegulatoryTypeDetailsComponentType = InstanceType<typeof RegulatoryTypeDetails>;

let route: Partial<RouteLocation>;
const routerGoMock = vi.fn();

vi.mock('vue-router', () => ({
  useRoute: () => route,
  useRouter: () => ({ go: routerGoMock }),
}));

const regulatoryTypeSample = { id: 123 };

describe('Component Tests', () => {
  let alertService: AlertService;

  afterEach(() => {
    vi.resetAllMocks();
  });

  describe('RegulatoryType Management Detail Component', () => {
    let regulatoryTypeServiceStub: any;
    let mountOptions: MountingOptions<RegulatoryTypeDetailsComponentType>['global'];

    beforeEach(() => {
      route = {};
      regulatoryTypeServiceStub = {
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
          regulatoryTypeService: () => regulatoryTypeServiceStub,
        },
      };
    });

    describe('Navigate to details', () => {
      it('Should call load all on init', async () => {
        // GIVEN
        regulatoryTypeServiceStub.find.mockResolvedValue(regulatoryTypeSample);
        route = {
          params: {
            regulatoryTypeId: `${123}`,
          },
        };
        const wrapper = shallowMount(RegulatoryTypeDetails, { global: mountOptions });
        const comp = wrapper.vm;
        // WHEN
        await comp.$nextTick();

        // THEN
        expect(comp.regulatoryType).toMatchObject(regulatoryTypeSample);
      });
    });

    describe('Previous state', () => {
      it('Should go previous state', async () => {
        regulatoryTypeServiceStub.find.mockResolvedValue(regulatoryTypeSample);
        const wrapper = shallowMount(RegulatoryTypeDetails, { global: mountOptions });
        const comp = wrapper.vm;
        await comp.$nextTick();

        comp.previousState();
        await comp.$nextTick();

        expect(routerGoMock).toHaveBeenCalledWith(-1);
      });
    });
  });
});
