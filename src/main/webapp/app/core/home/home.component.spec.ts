import { beforeEach, describe, expect, it } from 'vitest';
import { nextTick, ref, type Ref } from 'vue';
import { shallowMount, type VueWrapper } from '@vue/test-utils';

import AuthenticatedHome from './home-authenticated.vue';
import Home from './home.vue';
import PublicHome from './home-public.vue';

type HomeComponentType = InstanceType<typeof Home>;

describe('Home', () => {
  let home: HomeComponentType;
  let authenticated: Ref<boolean>;
  let wrapper: VueWrapper;

  beforeEach(() => {
    authenticated = ref(false);
    wrapper = shallowMount(Home, {
      global: {
        stubs: { AuthenticatedHome: true, PublicHome: true },
        provide: {
          authenticated,
        },
      },
    });
    home = wrapper.vm;
  });

  it('should show the public home when the user is not authenticated', () => {
    expect(home.authenticated).toBe(false);
    expect(wrapper.findComponent(PublicHome).exists()).toBe(true);
    expect(wrapper.findComponent(AuthenticatedHome).exists()).toBe(false);
  });

  it('should switch to the dashboard after authentication', async () => {
    authenticated.value = true;
    await nextTick();

    expect(home.authenticated).toBe(true);
    expect(wrapper.findComponent(AuthenticatedHome).exists()).toBe(true);
    expect(wrapper.findComponent(PublicHome).exists()).toBe(false);
  });
});
