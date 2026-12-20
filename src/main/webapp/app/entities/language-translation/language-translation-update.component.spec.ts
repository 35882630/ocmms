import { afterEach, beforeEach, describe, expect, it, vi } from 'vitest';
import { type RouteLocation } from 'vue-router';

import { type MountingOptions, shallowMount } from '@vue/test-utils';
import dayjs from 'dayjs';

import AlertService from '@/shared/alert/alert.service';
import { DATE_TIME_LONG_FORMAT } from '@/shared/composables/date-format';

import LanguageTranslationUpdate from './language-translation-update.vue';

type LanguageTranslationUpdateComponentType = InstanceType<typeof LanguageTranslationUpdate>;

let route: Partial<RouteLocation>;
const routerGoMock = vi.fn();

vi.mock('vue-router', () => ({
  useRoute: () => route,
  useRouter: () => ({ go: routerGoMock }),
}));

const languageTranslationSample = { id: 123 };

describe('Component Tests', () => {
  let mountOptions: MountingOptions<LanguageTranslationUpdateComponentType>['global'];
  let alertService: AlertService;

  describe('LanguageTranslation Management Update Component', () => {
    let comp: LanguageTranslationUpdateComponentType;
    let languageTranslationServiceStub: any;

    beforeEach(() => {
      route = {};
      languageTranslationServiceStub = {
        retrieve: vi.fn(),
        find: vi.fn(),
        update: vi.fn(),
        create: vi.fn(),
      };
      languageTranslationServiceStub.retrieve.mockResolvedValueOnce([]);

      alertService = new AlertService({
        i18n: { t: vi.fn() } as any,
        toast: {
          create: vi.fn(),
        } as any,
      });

      mountOptions = {
        stubs: {
          'font-awesome-icon': true,
          'b-input-group': true,
          'b-input-group-prepend': true,
          'b-form-datepicker': true,
          'b-form-input': true,
        },
        provide: {
          alertService,
          languageTranslationService: () => languageTranslationServiceStub,
        },
      };
    });

    afterEach(() => {
      vi.resetAllMocks();
    });

    describe('load', () => {
      beforeEach(() => {
        const wrapper = shallowMount(LanguageTranslationUpdate, { global: mountOptions });
        comp = wrapper.vm;
      });
      it('Should convert date from string', () => {
        // GIVEN
        const date = new Date('2019-10-15T11:42:02Z');

        // WHEN
        const convertedDate = comp.convertDateTimeFromServer(date);

        // THEN
        expect(convertedDate).toEqual(dayjs(date).format(DATE_TIME_LONG_FORMAT));
      });

      it('Should not convert date if date is not present', () => {
        expect(comp.convertDateTimeFromServer(null)).toBeNull();
      });
    });

    describe('save', () => {
      it('Should call update service on save for existing entity', async () => {
        // GIVEN
        const wrapper = shallowMount(LanguageTranslationUpdate, { global: mountOptions });
        comp = wrapper.vm;
        comp.languageTranslation = languageTranslationSample;
        languageTranslationServiceStub.update.mockResolvedValue(languageTranslationSample);

        // WHEN
        comp.save();
        await comp.$nextTick();

        // THEN
        expect(languageTranslationServiceStub.update).toHaveBeenCalledWith(languageTranslationSample);
        expect(comp.isSaving).toEqual(false);
      });

      it('Should call create service on save for new entity', async () => {
        // GIVEN
        const entity = {};
        languageTranslationServiceStub.create.mockResolvedValue(entity);
        const wrapper = shallowMount(LanguageTranslationUpdate, { global: mountOptions });
        comp = wrapper.vm;
        comp.languageTranslation = entity;

        // WHEN
        comp.save();
        await comp.$nextTick();

        // THEN
        expect(languageTranslationServiceStub.create).toHaveBeenCalledWith(entity);
        expect(comp.isSaving).toEqual(false);
      });
    });

    describe('Before route enter', () => {
      it('Should retrieve data', async () => {
        // GIVEN
        languageTranslationServiceStub.find.mockResolvedValue(languageTranslationSample);
        languageTranslationServiceStub.retrieve.mockResolvedValue([languageTranslationSample]);

        // WHEN
        route = {
          params: {
            languageTranslationId: `${languageTranslationSample.id}`,
          },
        };
        const wrapper = shallowMount(LanguageTranslationUpdate, { global: mountOptions });
        comp = wrapper.vm;
        await comp.$nextTick();

        // THEN
        expect(comp.languageTranslation).toMatchObject(languageTranslationSample);
      });
    });

    describe('Previous state', () => {
      it('Should go previous state', async () => {
        languageTranslationServiceStub.find.mockResolvedValue(languageTranslationSample);
        const wrapper = shallowMount(LanguageTranslationUpdate, { global: mountOptions });
        comp = wrapper.vm;
        await comp.$nextTick();

        comp.previousState();
        await comp.$nextTick();

        expect(routerGoMock).toHaveBeenCalledWith(-1);
      });
    });
  });
});
