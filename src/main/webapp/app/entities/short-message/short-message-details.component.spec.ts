import { afterEach, beforeEach, describe, expect, it, vi } from 'vitest';
import { type RouteLocation } from 'vue-router';

import { type MountingOptions, shallowMount } from '@vue/test-utils';

import AlertService from '@/shared/alert/alert.service';

import ShortMessageDetails from './short-message-details.vue';

type ShortMessageDetailsComponentType = InstanceType<typeof ShortMessageDetails>;

let route: Partial<RouteLocation>;
const routerGoMock = vi.fn();

vi.mock('vue-router', () => ({
  useRoute: () => route,
  useRouter: () => ({ go: routerGoMock }),
}));

const shortMessageSample = { id: 123 };

describe('Component Tests', () => {
  let alertService: AlertService;

  afterEach(() => {
    vi.resetAllMocks();
  });

  describe('ShortMessage Management Detail Component', () => {
    let shortMessageServiceStub: any;
    let mountOptions: MountingOptions<ShortMessageDetailsComponentType>['global'];

    beforeEach(() => {
      route = {};
      shortMessageServiceStub = {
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
          shortMessageService: () => shortMessageServiceStub,
        },
      };
    });

    describe('Navigate to details', () => {
      it('Should call load all on init', async () => {
        // GIVEN
        shortMessageServiceStub.find.mockResolvedValue(shortMessageSample);
        route = {
          params: {
            shortMessageId: `${123}`,
          },
        };
        const wrapper = shallowMount(ShortMessageDetails, { global: mountOptions });
        const comp = wrapper.vm;
        // WHEN
        await comp.$nextTick();

        // THEN
        expect(comp.shortMessage).toMatchObject(shortMessageSample);
      });
    });

    describe('Previous state', () => {
      it('Should go previous state', async () => {
        shortMessageServiceStub.find.mockResolvedValue(shortMessageSample);
        const wrapper = shallowMount(ShortMessageDetails, { global: mountOptions });
        const comp = wrapper.vm;
        await comp.$nextTick();

        comp.previousState();
        await comp.$nextTick();

        expect(routerGoMock).toHaveBeenCalledWith(-1);
      });
    });
  });
});
