import { afterEach, beforeEach, describe, expect, it, vi } from 'vitest';
import { type RouteLocation } from 'vue-router';

import { type MountingOptions, shallowMount } from '@vue/test-utils';
import dayjs from 'dayjs';

import AlertService from '@/shared/alert/alert.service';
import { DATE_TIME_LONG_FORMAT } from '@/shared/composables/date-format';

import MailTemplateUpdate from './mail-template-update.vue';

type MailTemplateUpdateComponentType = InstanceType<typeof MailTemplateUpdate>;

let route: Partial<RouteLocation>;
const routerGoMock = vi.fn();

vi.mock('vue-router', () => ({
  useRoute: () => route,
  useRouter: () => ({ go: routerGoMock }),
}));

const mailTemplateSample = { id: 123 };

describe('Component Tests', () => {
  let mountOptions: MountingOptions<MailTemplateUpdateComponentType>['global'];
  let alertService: AlertService;

  describe('MailTemplate Management Update Component', () => {
    let comp: MailTemplateUpdateComponentType;
    let mailTemplateServiceStub: any;

    beforeEach(() => {
      route = {};
      mailTemplateServiceStub = {
        retrieve: vi.fn(),
        find: vi.fn(),
        update: vi.fn(),
        create: vi.fn(),
      };
      mailTemplateServiceStub.retrieve.mockResolvedValueOnce([]);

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
          mailTemplateService: () => mailTemplateServiceStub,
          reportTemplateService: () => ({
            retrieve: vi.fn().mockResolvedValue({}),
          }),
        },
      };
    });

    afterEach(() => {
      vi.resetAllMocks();
    });

    describe('load', () => {
      beforeEach(() => {
        const wrapper = shallowMount(MailTemplateUpdate, { global: mountOptions });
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
        const wrapper = shallowMount(MailTemplateUpdate, { global: mountOptions });
        comp = wrapper.vm;
        comp.mailTemplate = mailTemplateSample;
        mailTemplateServiceStub.update.mockResolvedValue(mailTemplateSample);

        // WHEN
        comp.save();
        await comp.$nextTick();

        // THEN
        expect(mailTemplateServiceStub.update).toHaveBeenCalledWith(mailTemplateSample);
        expect(comp.isSaving).toEqual(false);
      });

      it('Should call create service on save for new entity', async () => {
        // GIVEN
        const entity = {};
        mailTemplateServiceStub.create.mockResolvedValue(entity);
        const wrapper = shallowMount(MailTemplateUpdate, { global: mountOptions });
        comp = wrapper.vm;
        comp.mailTemplate = entity;

        // WHEN
        comp.save();
        await comp.$nextTick();

        // THEN
        expect(mailTemplateServiceStub.create).toHaveBeenCalledWith(entity);
        expect(comp.isSaving).toEqual(false);
      });
    });

    describe('Before route enter', () => {
      it('Should retrieve data', async () => {
        // GIVEN
        mailTemplateServiceStub.find.mockResolvedValue(mailTemplateSample);
        mailTemplateServiceStub.retrieve.mockResolvedValue([mailTemplateSample]);

        // WHEN
        route = {
          params: {
            mailTemplateId: `${mailTemplateSample.id}`,
          },
        };
        const wrapper = shallowMount(MailTemplateUpdate, { global: mountOptions });
        comp = wrapper.vm;
        await comp.$nextTick();

        // THEN
        expect(comp.mailTemplate).toMatchObject(mailTemplateSample);
      });
    });

    describe('Previous state', () => {
      it('Should go previous state', async () => {
        mailTemplateServiceStub.find.mockResolvedValue(mailTemplateSample);
        const wrapper = shallowMount(MailTemplateUpdate, { global: mountOptions });
        comp = wrapper.vm;
        await comp.$nextTick();

        comp.previousState();
        await comp.$nextTick();

        expect(routerGoMock).toHaveBeenCalledWith(-1);
      });
    });
  });
});
