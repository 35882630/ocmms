import { afterEach, beforeEach, describe, expect, it, vi } from 'vitest';
import { type RouteLocation } from 'vue-router';

import { type MountingOptions, shallowMount } from '@vue/test-utils';

import AlertService from '@/shared/alert/alert.service';

import InstockTypeDetails from './instock-type-details.vue';

type InstockTypeDetailsComponentType = InstanceType<typeof InstockTypeDetails>;

let route: Partial<RouteLocation>;
const routerGoMock = vi.fn();

vi.mock('vue-router', () => ({
  useRoute: () => route,
  useRouter: () => ({ go: routerGoMock }),
}));

const instockTypeSample = { id: 123 };

describe('Component Tests', () => {
  let alertService: AlertService;

  afterEach(() => {
    vi.resetAllMocks();
  });

  describe('InstockType Management Detail Component', () => {
    let instockTypeServiceStub: any;
    let mountOptions: MountingOptions<InstockTypeDetailsComponentType>['global'];

    beforeEach(() => {
      route = {};
      instockTypeServiceStub = {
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
          instockTypeService: () => instockTypeServiceStub,
        },
      };
    });

    describe('Navigate to details', () => {
      it('Should call load all on init', async () => {
        // GIVEN
        instockTypeServiceStub.find.mockResolvedValue(instockTypeSample);
        route = {
          params: {
            instockTypeId: `${123}`,
          },
        };
        const wrapper = shallowMount(InstockTypeDetails, { global: mountOptions });
        const comp = wrapper.vm;
        // WHEN
        await comp.$nextTick();

        // THEN
        expect(comp.instockType).toMatchObject(instockTypeSample);
      });
    });

    describe('Previous state', () => {
      it('Should go previous state', async () => {
        instockTypeServiceStub.find.mockResolvedValue(instockTypeSample);
        const wrapper = shallowMount(InstockTypeDetails, { global: mountOptions });
        const comp = wrapper.vm;
        await comp.$nextTick();

        comp.previousState();
        await comp.$nextTick();

        expect(routerGoMock).toHaveBeenCalledWith(-1);
      });
    });
  });
});
