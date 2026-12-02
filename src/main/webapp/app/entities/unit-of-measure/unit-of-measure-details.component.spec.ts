import { afterEach, beforeEach, describe, expect, it, vi } from 'vitest';
import { type RouteLocation } from 'vue-router';

import { type MountingOptions, shallowMount } from '@vue/test-utils';

import AlertService from '@/shared/alert/alert.service';

import UnitOfMeasureDetails from './unit-of-measure-details.vue';

type UnitOfMeasureDetailsComponentType = InstanceType<typeof UnitOfMeasureDetails>;

let route: Partial<RouteLocation>;
const routerGoMock = vi.fn();

vi.mock('vue-router', () => ({
  useRoute: () => route,
  useRouter: () => ({ go: routerGoMock }),
}));

const unitOfMeasureSample = { id: 123 };

describe('Component Tests', () => {
  let alertService: AlertService;

  afterEach(() => {
    vi.resetAllMocks();
  });

  describe('UnitOfMeasure Management Detail Component', () => {
    let unitOfMeasureServiceStub: any;
    let mountOptions: MountingOptions<UnitOfMeasureDetailsComponentType>['global'];

    beforeEach(() => {
      route = {};
      unitOfMeasureServiceStub = {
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
          unitOfMeasureService: () => unitOfMeasureServiceStub,
        },
      };
    });

    describe('Navigate to details', () => {
      it('Should call load all on init', async () => {
        // GIVEN
        unitOfMeasureServiceStub.find.mockResolvedValue(unitOfMeasureSample);
        route = {
          params: {
            unitOfMeasureId: `${123}`,
          },
        };
        const wrapper = shallowMount(UnitOfMeasureDetails, { global: mountOptions });
        const comp = wrapper.vm;
        // WHEN
        await comp.$nextTick();

        // THEN
        expect(comp.unitOfMeasure).toMatchObject(unitOfMeasureSample);
      });
    });

    describe('Previous state', () => {
      it('Should go previous state', async () => {
        unitOfMeasureServiceStub.find.mockResolvedValue(unitOfMeasureSample);
        const wrapper = shallowMount(UnitOfMeasureDetails, { global: mountOptions });
        const comp = wrapper.vm;
        await comp.$nextTick();

        comp.previousState();
        await comp.$nextTick();

        expect(routerGoMock).toHaveBeenCalledWith(-1);
      });
    });
  });
});
