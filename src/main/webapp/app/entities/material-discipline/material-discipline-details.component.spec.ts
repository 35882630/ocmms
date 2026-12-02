import { afterEach, beforeEach, describe, expect, it, vi } from 'vitest';
import { type RouteLocation } from 'vue-router';

import { type MountingOptions, shallowMount } from '@vue/test-utils';

import AlertService from '@/shared/alert/alert.service';

import MaterialDisciplineDetails from './material-discipline-details.vue';

type MaterialDisciplineDetailsComponentType = InstanceType<typeof MaterialDisciplineDetails>;

let route: Partial<RouteLocation>;
const routerGoMock = vi.fn();

vi.mock('vue-router', () => ({
  useRoute: () => route,
  useRouter: () => ({ go: routerGoMock }),
}));

const materialDisciplineSample = { id: 123 };

describe('Component Tests', () => {
  let alertService: AlertService;

  afterEach(() => {
    vi.resetAllMocks();
  });

  describe('MaterialDiscipline Management Detail Component', () => {
    let materialDisciplineServiceStub: any;
    let mountOptions: MountingOptions<MaterialDisciplineDetailsComponentType>['global'];

    beforeEach(() => {
      route = {};
      materialDisciplineServiceStub = {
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
          materialDisciplineService: () => materialDisciplineServiceStub,
        },
      };
    });

    describe('Navigate to details', () => {
      it('Should call load all on init', async () => {
        // GIVEN
        materialDisciplineServiceStub.find.mockResolvedValue(materialDisciplineSample);
        route = {
          params: {
            materialDisciplineId: `${123}`,
          },
        };
        const wrapper = shallowMount(MaterialDisciplineDetails, { global: mountOptions });
        const comp = wrapper.vm;
        // WHEN
        await comp.$nextTick();

        // THEN
        expect(comp.materialDiscipline).toMatchObject(materialDisciplineSample);
      });
    });

    describe('Previous state', () => {
      it('Should go previous state', async () => {
        materialDisciplineServiceStub.find.mockResolvedValue(materialDisciplineSample);
        const wrapper = shallowMount(MaterialDisciplineDetails, { global: mountOptions });
        const comp = wrapper.vm;
        await comp.$nextTick();

        comp.previousState();
        await comp.$nextTick();

        expect(routerGoMock).toHaveBeenCalledWith(-1);
      });
    });
  });
});
