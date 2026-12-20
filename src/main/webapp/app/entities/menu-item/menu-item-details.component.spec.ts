import { afterEach, beforeEach, describe, expect, it, vi } from 'vitest';
import { type RouteLocation } from 'vue-router';

import { type MountingOptions, shallowMount } from '@vue/test-utils';

import AlertService from '@/shared/alert/alert.service';

import MenuItemDetails from './menu-item-details.vue';

type MenuItemDetailsComponentType = InstanceType<typeof MenuItemDetails>;

let route: Partial<RouteLocation>;
const routerGoMock = vi.fn();

vi.mock('vue-router', () => ({
  useRoute: () => route,
  useRouter: () => ({ go: routerGoMock }),
}));

const menuItemSample = { id: 123 };

describe('Component Tests', () => {
  let alertService: AlertService;

  afterEach(() => {
    vi.resetAllMocks();
  });

  describe('MenuItem Management Detail Component', () => {
    let menuItemServiceStub: any;
    let mountOptions: MountingOptions<MenuItemDetailsComponentType>['global'];

    beforeEach(() => {
      route = {};
      menuItemServiceStub = {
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
          menuItemService: () => menuItemServiceStub,
        },
      };
    });

    describe('Navigate to details', () => {
      it('Should call load all on init', async () => {
        // GIVEN
        menuItemServiceStub.find.mockResolvedValue(menuItemSample);
        route = {
          params: {
            menuItemId: `${123}`,
          },
        };
        const wrapper = shallowMount(MenuItemDetails, { global: mountOptions });
        const comp = wrapper.vm;
        // WHEN
        await comp.$nextTick();

        // THEN
        expect(comp.menuItem).toMatchObject(menuItemSample);
      });
    });

    describe('Previous state', () => {
      it('Should go previous state', async () => {
        menuItemServiceStub.find.mockResolvedValue(menuItemSample);
        const wrapper = shallowMount(MenuItemDetails, { global: mountOptions });
        const comp = wrapper.vm;
        await comp.$nextTick();

        comp.previousState();
        await comp.$nextTick();

        expect(routerGoMock).toHaveBeenCalledWith(-1);
      });
    });
  });
});
