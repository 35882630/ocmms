import { afterEach, beforeEach, describe, expect, it, vi } from 'vitest';
import { type RouteLocation } from 'vue-router';

import { type MountingOptions, shallowMount } from '@vue/test-utils';

import AlertService from '@/shared/alert/alert.service';

import MaterialTypeDetails from './material-type-details.vue';

type MaterialTypeDetailsComponentType = InstanceType<typeof MaterialTypeDetails>;

let route: Partial<RouteLocation>;
const routerGoMock = vi.fn();

vi.mock('vue-router', () => ({
  useRoute: () => route,
  useRouter: () => ({ go: routerGoMock }),
}));

const materialTypeSample = { id: 123 };

describe('Component Tests', () => {
  let alertService: AlertService;

  afterEach(() => {
    vi.resetAllMocks();
  });

  describe('MaterialType Management Detail Component', () => {
    let materialTypeServiceStub: any;
    let mountOptions: MountingOptions<MaterialTypeDetailsComponentType>['global'];

    beforeEach(() => {
      route = {};
      materialTypeServiceStub = {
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
          materialTypeService: () => materialTypeServiceStub,
        },
      };
    });

    describe('Navigate to details', () => {
      it('Should call load all on init', async () => {
        // GIVEN
        materialTypeServiceStub.find.mockResolvedValue(materialTypeSample);
        route = {
          params: {
            materialTypeId: `${123}`,
          },
        };
        const wrapper = shallowMount(MaterialTypeDetails, { global: mountOptions });
        const comp = wrapper.vm;
        // WHEN
        await comp.$nextTick();

        // THEN
        expect(comp.materialType).toMatchObject(materialTypeSample);
      });
    });

    describe('Previous state', () => {
      it('Should go previous state', async () => {
        materialTypeServiceStub.find.mockResolvedValue(materialTypeSample);
        const wrapper = shallowMount(MaterialTypeDetails, { global: mountOptions });
        const comp = wrapper.vm;
        await comp.$nextTick();

        comp.previousState();
        await comp.$nextTick();

        expect(routerGoMock).toHaveBeenCalledWith(-1);
      });
    });
  });
});
