import { afterEach, beforeEach, describe, expect, it, vi } from 'vitest';
import { type RouteLocation } from 'vue-router';

import { type MountingOptions, shallowMount } from '@vue/test-utils';

import AlertService from '@/shared/alert/alert.service';

import MaterialStockDocumentDetails from './material-stock-document-details.vue';

type MaterialStockDocumentDetailsComponentType = InstanceType<typeof MaterialStockDocumentDetails>;

let route: Partial<RouteLocation>;
const routerGoMock = vi.fn();

vi.mock('vue-router', () => ({
  useRoute: () => route,
  useRouter: () => ({ go: routerGoMock }),
}));

const materialStockDocumentSample = { id: 123 };

describe('Component Tests', () => {
  let alertService: AlertService;

  afterEach(() => {
    vi.resetAllMocks();
  });

  describe('MaterialStockDocument Management Detail Component', () => {
    let materialStockDocumentServiceStub: any;
    let mountOptions: MountingOptions<MaterialStockDocumentDetailsComponentType>['global'];

    beforeEach(() => {
      route = {};
      materialStockDocumentServiceStub = {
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
          materialStockDocumentService: () => materialStockDocumentServiceStub,
        },
      };
    });

    describe('Navigate to details', () => {
      it('Should call load all on init', async () => {
        // GIVEN
        materialStockDocumentServiceStub.find.mockResolvedValue(materialStockDocumentSample);
        route = {
          params: {
            materialStockDocumentId: `${123}`,
          },
        };
        const wrapper = shallowMount(MaterialStockDocumentDetails, { global: mountOptions });
        const comp = wrapper.vm;
        // WHEN
        await comp.$nextTick();

        // THEN
        expect(comp.materialStockDocument).toMatchObject(materialStockDocumentSample);
      });
    });

    describe('Previous state', () => {
      it('Should go previous state', async () => {
        materialStockDocumentServiceStub.find.mockResolvedValue(materialStockDocumentSample);
        const wrapper = shallowMount(MaterialStockDocumentDetails, { global: mountOptions });
        const comp = wrapper.vm;
        await comp.$nextTick();

        comp.previousState();
        await comp.$nextTick();

        expect(routerGoMock).toHaveBeenCalledWith(-1);
      });
    });
  });
});
