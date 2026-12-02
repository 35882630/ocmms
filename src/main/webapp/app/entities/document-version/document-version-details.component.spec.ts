import { afterEach, beforeEach, describe, expect, it, vi } from 'vitest';
import { type RouteLocation } from 'vue-router';

import { type MountingOptions, shallowMount } from '@vue/test-utils';

import AlertService from '@/shared/alert/alert.service';

import DocumentVersionDetails from './document-version-details.vue';

type DocumentVersionDetailsComponentType = InstanceType<typeof DocumentVersionDetails>;

let route: Partial<RouteLocation>;
const routerGoMock = vi.fn();

vi.mock('vue-router', () => ({
  useRoute: () => route,
  useRouter: () => ({ go: routerGoMock }),
}));

const documentVersionSample = { id: 123 };

describe('Component Tests', () => {
  let alertService: AlertService;

  afterEach(() => {
    vi.resetAllMocks();
  });

  describe('DocumentVersion Management Detail Component', () => {
    let documentVersionServiceStub: any;
    let mountOptions: MountingOptions<DocumentVersionDetailsComponentType>['global'];

    beforeEach(() => {
      route = {};
      documentVersionServiceStub = {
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
          documentVersionService: () => documentVersionServiceStub,
        },
      };
    });

    describe('Navigate to details', () => {
      it('Should call load all on init', async () => {
        // GIVEN
        documentVersionServiceStub.find.mockResolvedValue(documentVersionSample);
        route = {
          params: {
            documentVersionId: `${123}`,
          },
        };
        const wrapper = shallowMount(DocumentVersionDetails, { global: mountOptions });
        const comp = wrapper.vm;
        // WHEN
        await comp.$nextTick();

        // THEN
        expect(comp.documentVersion).toMatchObject(documentVersionSample);
      });
    });

    describe('Previous state', () => {
      it('Should go previous state', async () => {
        documentVersionServiceStub.find.mockResolvedValue(documentVersionSample);
        const wrapper = shallowMount(DocumentVersionDetails, { global: mountOptions });
        const comp = wrapper.vm;
        await comp.$nextTick();

        comp.previousState();
        await comp.$nextTick();

        expect(routerGoMock).toHaveBeenCalledWith(-1);
      });
    });
  });
});
