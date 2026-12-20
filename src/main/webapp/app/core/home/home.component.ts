import { computed, type ComputedRef, defineComponent, inject } from 'vue';

import AuthenticatedHome from './home-authenticated.vue';
import PublicHome from './home-public.vue';

export default defineComponent({
  components: {
    AuthenticatedHome,
    PublicHome,
  },
  setup() {
    const authenticated = inject<ComputedRef<boolean>>(
      'authenticated',
      computed(() => false),
    );

    return {
      authenticated,
    };
  },
});
