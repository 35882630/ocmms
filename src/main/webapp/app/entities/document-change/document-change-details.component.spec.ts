import { afterEach, beforeEach, describe, expect, it, vi } from 'vitest';
import { type RouteLocation } from 'vue-router';

import { type MountingOptions, shallowMount } from '@vue/test-utils';

import AlertService from '@/shared/alert/alert.service';

import DocumentChangeDetails from './document-change-details.vue';

type DocumentChangeDetailsComponentType = InstanceType<typeof DocumentChangeDetails>;

let route: Partial<RouteLocation>;
const routerGoMock = vi.fn();

vi.mock('vue-router', () => ({
  useRoute: () => route,
  useRouter: () => ({ go: routerGoMock }),
}));

const documentChangeSample = { id: 123 };

describe('Component Tests', () => {
  let alertService: AlertService;

  afterEach(() => {
    vi.resetAllMocks();
  });

  describe('DocumentChange Management Detail Component', () => {
    let documentChangeServiceStub: any;
    let mountOptions: MountingOptions<DocumentChangeDetailsComponentType>['global'];

    beforeEach(() => {
      route = {};
      documentChangeServiceStub = {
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
          documentChangeService: () => documentChangeServiceStub,
        },
      };
    });

    describe('Navigate to details', () => {
      it('Should call load all on init', async () => {
        // GIVEN
        documentChangeServiceStub.find.mockResolvedValue(documentChangeSample);
        route = {
          params: {
            documentChangeId: `${123}`,
          },
        };
        const wrapper = shallowMount(DocumentChangeDetails, { global: mountOptions });
        const comp = wrapper.vm;
        // WHEN
        await comp.$nextTick();

        // THEN
        expect(comp.documentChange).toMatchObject(documentChangeSample);
      });
    });

    describe('Previous state', () => {
      it('Should go previous state', async () => {
        documentChangeServiceStub.find.mockResolvedValue(documentChangeSample);
        const wrapper = shallowMount(DocumentChangeDetails, { global: mountOptions });
        const comp = wrapper.vm;
        await comp.$nextTick();

        comp.previousState();
        await comp.$nextTick();

        expect(routerGoMock).toHaveBeenCalledWith(-1);
      });
    });
  });
});
