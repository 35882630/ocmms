import { afterEach, beforeEach, describe, expect, it, vi } from 'vitest';
import { type RouteLocation } from 'vue-router';

import { type MountingOptions, shallowMount } from '@vue/test-utils';

import AlertService from '@/shared/alert/alert.service';

import DocumentAccessDetails from './document-access-details.vue';

type DocumentAccessDetailsComponentType = InstanceType<typeof DocumentAccessDetails>;

let route: Partial<RouteLocation>;
const routerGoMock = vi.fn();

vi.mock('vue-router', () => ({
  useRoute: () => route,
  useRouter: () => ({ go: routerGoMock }),
}));

const documentAccessSample = { id: 123 };

describe('Component Tests', () => {
  let alertService: AlertService;

  afterEach(() => {
    vi.resetAllMocks();
  });

  describe('DocumentAccess Management Detail Component', () => {
    let documentAccessServiceStub: any;
    let mountOptions: MountingOptions<DocumentAccessDetailsComponentType>['global'];

    beforeEach(() => {
      route = {};
      documentAccessServiceStub = {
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
          documentAccessService: () => documentAccessServiceStub,
        },
      };
    });

    describe('Navigate to details', () => {
      it('Should call load all on init', async () => {
        // GIVEN
        documentAccessServiceStub.find.mockResolvedValue(documentAccessSample);
        route = {
          params: {
            documentAccessId: `${123}`,
          },
        };
        const wrapper = shallowMount(DocumentAccessDetails, { global: mountOptions });
        const comp = wrapper.vm;
        // WHEN
        await comp.$nextTick();

        // THEN
        expect(comp.documentAccess).toMatchObject(documentAccessSample);
      });
    });

    describe('Previous state', () => {
      it('Should go previous state', async () => {
        documentAccessServiceStub.find.mockResolvedValue(documentAccessSample);
        const wrapper = shallowMount(DocumentAccessDetails, { global: mountOptions });
        const comp = wrapper.vm;
        await comp.$nextTick();

        comp.previousState();
        await comp.$nextTick();

        expect(routerGoMock).toHaveBeenCalledWith(-1);
      });
    });
  });
});
