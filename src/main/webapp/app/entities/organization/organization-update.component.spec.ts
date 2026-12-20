import { afterEach, beforeEach, describe, expect, it, vi } from 'vitest';
import { type RouteLocation } from 'vue-router';

import { type MountingOptions, shallowMount } from '@vue/test-utils';
import dayjs from 'dayjs';

import AlertService from '@/shared/alert/alert.service';
import { DATE_TIME_LONG_FORMAT } from '@/shared/composables/date-format';

import OrganizationUpdate from './organization-update.vue';

type OrganizationUpdateComponentType = InstanceType<typeof OrganizationUpdate>;

let route: Partial<RouteLocation>;
const routerGoMock = vi.fn();

vi.mock('vue-router', () => ({
  useRoute: () => route,
  useRouter: () => ({ go: routerGoMock }),
}));

const organizationSample = { id: 123 };

describe('Component Tests', () => {
  let mountOptions: MountingOptions<OrganizationUpdateComponentType>['global'];
  let alertService: AlertService;

  describe('Organization Management Update Component', () => {
    let comp: OrganizationUpdateComponentType;
    let organizationServiceStub: any;

    beforeEach(() => {
      route = {};
      organizationServiceStub = {
        retrieve: vi.fn(),
        find: vi.fn(),
        update: vi.fn(),
        create: vi.fn(),
      };
      organizationServiceStub.retrieve.mockResolvedValueOnce([]);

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
          organizationService: () => organizationServiceStub,
        },
      };
    });

    afterEach(() => {
      vi.resetAllMocks();
    });

    describe('load', () => {
      beforeEach(() => {
        const wrapper = shallowMount(OrganizationUpdate, { global: mountOptions });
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
        const wrapper = shallowMount(OrganizationUpdate, { global: mountOptions });
        comp = wrapper.vm;
        comp.organization = organizationSample;
        organizationServiceStub.update.mockResolvedValue(organizationSample);

        // WHEN
        comp.save();
        await comp.$nextTick();

        // THEN
        expect(organizationServiceStub.update).toHaveBeenCalledWith(organizationSample);
        expect(comp.isSaving).toEqual(false);
      });

      it('Should call create service on save for new entity', async () => {
        // GIVEN
        const entity = {};
        organizationServiceStub.create.mockResolvedValue(entity);
        const wrapper = shallowMount(OrganizationUpdate, { global: mountOptions });
        comp = wrapper.vm;
        comp.organization = entity;

        // WHEN
        comp.save();
        await comp.$nextTick();

        // THEN
        expect(organizationServiceStub.create).toHaveBeenCalledWith(entity);
        expect(comp.isSaving).toEqual(false);
      });
    });

    describe('Before route enter', () => {
      it('Should retrieve data', async () => {
        // GIVEN
        organizationServiceStub.find.mockResolvedValue(organizationSample);
        organizationServiceStub.retrieve.mockResolvedValue([organizationSample]);

        // WHEN
        route = {
          params: {
            organizationId: `${organizationSample.id}`,
          },
        };
        const wrapper = shallowMount(OrganizationUpdate, { global: mountOptions });
        comp = wrapper.vm;
        await comp.$nextTick();

        // THEN
        expect(comp.organization).toMatchObject(organizationSample);
      });
    });

    describe('Previous state', () => {
      it('Should go previous state', async () => {
        organizationServiceStub.find.mockResolvedValue(organizationSample);
        const wrapper = shallowMount(OrganizationUpdate, { global: mountOptions });
        comp = wrapper.vm;
        await comp.$nextTick();

        comp.previousState();
        await comp.$nextTick();

        expect(routerGoMock).toHaveBeenCalledWith(-1);
      });
    });
  });
});
