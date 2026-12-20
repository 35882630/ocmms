import { afterEach, beforeEach, describe, expect, it, vi } from 'vitest';
import { type RouteLocation } from 'vue-router';

import { type MountingOptions, shallowMount } from '@vue/test-utils';

import AlertService from '@/shared/alert/alert.service';

import LanguageTranslationDetails from './language-translation-details.vue';

type LanguageTranslationDetailsComponentType = InstanceType<typeof LanguageTranslationDetails>;

let route: Partial<RouteLocation>;
const routerGoMock = vi.fn();

vi.mock('vue-router', () => ({
  useRoute: () => route,
  useRouter: () => ({ go: routerGoMock }),
}));

const languageTranslationSample = { id: 123 };

describe('Component Tests', () => {
  let alertService: AlertService;

  afterEach(() => {
    vi.resetAllMocks();
  });

  describe('LanguageTranslation Management Detail Component', () => {
    let languageTranslationServiceStub: any;
    let mountOptions: MountingOptions<LanguageTranslationDetailsComponentType>['global'];

    beforeEach(() => {
      route = {};
      languageTranslationServiceStub = {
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
          languageTranslationService: () => languageTranslationServiceStub,
        },
      };
    });

    describe('Navigate to details', () => {
      it('Should call load all on init', async () => {
        // GIVEN
        languageTranslationServiceStub.find.mockResolvedValue(languageTranslationSample);
        route = {
          params: {
            languageTranslationId: `${123}`,
          },
        };
        const wrapper = shallowMount(LanguageTranslationDetails, { global: mountOptions });
        const comp = wrapper.vm;
        // WHEN
        await comp.$nextTick();

        // THEN
        expect(comp.languageTranslation).toMatchObject(languageTranslationSample);
      });
    });

    describe('Previous state', () => {
      it('Should go previous state', async () => {
        languageTranslationServiceStub.find.mockResolvedValue(languageTranslationSample);
        const wrapper = shallowMount(LanguageTranslationDetails, { global: mountOptions });
        const comp = wrapper.vm;
        await comp.$nextTick();

        comp.previousState();
        await comp.$nextTick();

        expect(routerGoMock).toHaveBeenCalledWith(-1);
      });
    });
  });
});
