import { afterEach, beforeEach, describe, expect, it, vi } from 'vitest';
import { type RouteLocation } from 'vue-router';

import { type MountingOptions, shallowMount } from '@vue/test-utils';

import AlertService from '@/shared/alert/alert.service';

import PpeTypeDetails from './ppe-type-details.vue';

type PpeTypeDetailsComponentType = InstanceType<typeof PpeTypeDetails>;

let route: Partial<RouteLocation>;
const routerGoMock = vi.fn();

vi.mock('vue-router', () => ({
  useRoute: () => route,
  useRouter: () => ({ go: routerGoMock }),
}));

const ppeTypeSample = { id: 123 };

describe('Component Tests', () => {
  let alertService: AlertService;

  afterEach(() => {
    vi.resetAllMocks();
  });

  describe('PpeType Management Detail Component', () => {
    let ppeTypeServiceStub: any;
    let mountOptions: MountingOptions<PpeTypeDetailsComponentType>['global'];

    beforeEach(() => {
      route = {};
      ppeTypeServiceStub = {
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
          ppeTypeService: () => ppeTypeServiceStub,
        },
      };
    });

    describe('Navigate to details', () => {
      it('Should call load all on init', async () => {
        // GIVEN
        ppeTypeServiceStub.find.mockResolvedValue(ppeTypeSample);
        route = {
          params: {
            ppeTypeId: `${123}`,
          },
        };
        const wrapper = shallowMount(PpeTypeDetails, { global: mountOptions });
        const comp = wrapper.vm;
        // WHEN
        await comp.$nextTick();

        // THEN
        expect(comp.ppeType).toMatchObject(ppeTypeSample);
      });
    });

    describe('Previous state', () => {
      it('Should go previous state', async () => {
        ppeTypeServiceStub.find.mockResolvedValue(ppeTypeSample);
        const wrapper = shallowMount(PpeTypeDetails, { global: mountOptions });
        const comp = wrapper.vm;
        await comp.$nextTick();

        comp.previousState();
        await comp.$nextTick();

        expect(routerGoMock).toHaveBeenCalledWith(-1);
      });
    });
  });
});
