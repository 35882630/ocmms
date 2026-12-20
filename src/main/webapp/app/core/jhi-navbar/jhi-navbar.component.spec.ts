import { beforeEach, describe, expect, it, vi } from 'vitest';
import { computed, ref } from 'vue';
import { routerKey } from 'vue-router';

import { createTestingPinia } from '@pinia/testing';
import { flushPromises, shallowMount } from '@vue/test-utils';

import { useLoginModal } from '@/account/login-modal';
import { useStore } from '@/store';

import JhiNavbar from './jhi-navbar.vue';
import type { EntityMenuConfiguration } from './entity-menu-data';

type JhiNavbarComponentType = InstanceType<typeof JhiNavbar>;

const pinia = createTestingPinia({ stubActions: false });
const store = useStore();
const createTestRouter = () => {
  const currentRoute = ref({ path: '/' });
  return {
    currentRoute,
    push: vi.fn(async (path: string) => {
      currentRoute.value = { path };
    }),
  };
};

describe('JhiNavbar', () => {
  let jhiNavbar: JhiNavbarComponentType;
  let login: ReturnType<typeof useLoginModal>;
  const accountService = { hasAnyAuthorityAndCheckAuth: vi.fn().mockImplementation(() => Promise.resolve(true)) };
  const menuConfiguration: EntityMenuConfiguration = {
    groups: [{ id: 1, code: 'assets', labelKey: 'groups.assets', authorities: '', displayOrder: 0, active: true }],
    subgroups: [
      {
        id: 1,
        code: 'records',
        groupId: 1,
        groupCode: 'assets',
        labelKey: 'subgroups.records',
        authorities: '',
        displayOrder: 0,
        active: true,
      },
    ],
    entries: [
      {
        id: 1,
        path: '/asset-status',
        labelKey: 'entities.assetStatus',
        subgroupId: 1,
        subgroupCode: 'records',
        groupCode: 'assets',
        authorities: 'ROLE_USER',
        displayOrder: 0,
        newWindow: false,
        active: true,
      },
    ],
  };
  const entityMenuService = { getVisibleConfiguration: vi.fn().mockResolvedValue(menuConfiguration) };
  const alertService = { showError: vi.fn(), showHttpError: vi.fn() };
  const changeLanguage = vi.fn();
  let router: ReturnType<typeof createTestRouter>;

  beforeEach(() => {
    store.logout();
    router = createTestRouter();
    const wrapper = shallowMount(JhiNavbar, {
      global: {
        plugins: [pinia],
        stubs: {
          'font-awesome-icon': true,
          'b-navbar': true,
          'b-navbar-nav': true,
          'b-dropdown-item': true,
          'b-collapse': true,
          'b-nav-item': true,
          'b-nav-item-dropdown': true,
          'b-navbar-toggle': true,
          'b-navbar-brand': true,
        },
        provide: {
          [routerKey]: router,
          currentLanguage: computed(() => 'foo'),
          changeLanguage,
          accountService,
          entityMenuService,
          alertService,
        },
      },
    });
    jhiNavbar = wrapper.vm;
    login = useLoginModal();
  });

  it('should not have user data set', () => {
    expect(jhiNavbar.authenticated).toBeFalsy();
    expect(jhiNavbar.visibleEntityMenuEntries).toHaveLength(0);
    expect(jhiNavbar.openAPIEnabled).toBeFalsy();
    expect(jhiNavbar.inProduction).toBeFalsy();
  });

  it('should filter data directory entries by account authorities', async () => {
    store.setAuthentication({ login: 'test', authorities: ['ROLE_USER'] });
    await flushPromises();

    expect(jhiNavbar.visibleEntityMenuEntries.map(entry => entry.path)).toContain('/asset-status');

    store.setAuthentication({ login: 'test', authorities: ['ROLE_ADMIN'] });
    await flushPromises();

    expect(jhiNavbar.visibleEntityMenuEntries.map(entry => entry.path)).not.toContain('/asset-status');
  });

  it('should have user data set after authentication', () => {
    store.setAuthentication({ login: 'test' });

    expect(jhiNavbar.authenticated).toBeTruthy();
  });

  it('should have profile info set after info retrieved', () => {
    store.setActiveProfiles(['prod', 'api-docs']);

    expect(jhiNavbar.openAPIEnabled).toBeTruthy();
    expect(jhiNavbar.inProduction).toBeTruthy();
  });

  it('should use login service', () => {
    jhiNavbar.showLogin();

    expect(login.showLogin).toHaveBeenCalled();
  });

  it('should use account service', () => {
    jhiNavbar.hasAnyAuthority('auth');

    expect(accountService.hasAnyAuthorityAndCheckAuth).toHaveBeenCalled();
  });

  it('logout should clear credentials and return to the home page when no provider URL is returned', async () => {
    store.setAuthentication({ login: 'test' });

    await jhiNavbar.logout();

    expect(jhiNavbar.authenticated).toBeFalsy();
  });

  it('should determine active route', async () => {
    await router.push('/forbidden');

    expect(jhiNavbar.subIsActive('/titi')).toBeFalsy();
    expect(jhiNavbar.subIsActive('/forbidden')).toBeTruthy();
    expect(jhiNavbar.subIsActive(['/forbidden', 'forbidden'])).toBeTruthy();
  });

  it('should call translationService when changing language', () => {
    jhiNavbar.changeLanguage('fr');

    expect(changeLanguage).toHaveBeenCalled();
  });

  it('should check for correct language', () => {
    expect(jhiNavbar.isActiveLanguage('en')).toBeFalsy();
    expect(jhiNavbar.isActiveLanguage('foo')).toBeTruthy();
  });
});
