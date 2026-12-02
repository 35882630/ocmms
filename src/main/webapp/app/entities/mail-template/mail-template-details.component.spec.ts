import { afterEach, beforeEach, describe, expect, it, vi } from 'vitest';
import { type RouteLocation } from 'vue-router';

import { type MountingOptions, shallowMount } from '@vue/test-utils';

import AlertService from '@/shared/alert/alert.service';

import MailTemplateDetails from './mail-template-details.vue';

type MailTemplateDetailsComponentType = InstanceType<typeof MailTemplateDetails>;

let route: Partial<RouteLocation>;
const routerGoMock = vi.fn();

vi.mock('vue-router', () => ({
  useRoute: () => route,
  useRouter: () => ({ go: routerGoMock }),
}));

const mailTemplateSample = { id: 123 };

describe('Component Tests', () => {
  let alertService: AlertService;

  afterEach(() => {
    vi.resetAllMocks();
  });

  describe('MailTemplate Management Detail Component', () => {
    let mailTemplateServiceStub: any;
    let mountOptions: MountingOptions<MailTemplateDetailsComponentType>['global'];

    beforeEach(() => {
      route = {};
      mailTemplateServiceStub = {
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
          mailTemplateService: () => mailTemplateServiceStub,
        },
      };
    });

    describe('Navigate to details', () => {
      it('Should call load all on init', async () => {
        // GIVEN
        mailTemplateServiceStub.find.mockResolvedValue(mailTemplateSample);
        route = {
          params: {
            mailTemplateId: `${123}`,
          },
        };
        const wrapper = shallowMount(MailTemplateDetails, { global: mountOptions });
        const comp = wrapper.vm;
        // WHEN
        await comp.$nextTick();

        // THEN
        expect(comp.mailTemplate).toMatchObject(mailTemplateSample);
      });
    });

    describe('Previous state', () => {
      it('Should go previous state', async () => {
        mailTemplateServiceStub.find.mockResolvedValue(mailTemplateSample);
        const wrapper = shallowMount(MailTemplateDetails, { global: mountOptions });
        const comp = wrapper.vm;
        await comp.$nextTick();

        comp.previousState();
        await comp.$nextTick();

        expect(routerGoMock).toHaveBeenCalledWith(-1);
      });
    });
  });
});
