import { afterEach, beforeEach, describe, expect, it, vi } from 'vitest';
import { type RouteLocation } from 'vue-router';

import { type MountingOptions, shallowMount } from '@vue/test-utils';

import AlertService from '@/shared/alert/alert.service';

import FunctionalLocationUpdate from './functional-location-update.vue';

type FunctionalLocationUpdateComponentType = InstanceType<typeof FunctionalLocationUpdate>;

let route: Partial<RouteLocation>;
const routerGoMock = vi.fn();

vi.mock('vue-router', () => ({
  useRoute: () => route,
  useRouter: () => ({ go: routerGoMock }),
}));

const functionalLocationSample = { id: 123 };

describe('Component Tests', () => {
  let mountOptions: MountingOptions<FunctionalLocationUpdateComponentType>['global'];
  let alertService: AlertService;

  describe('FunctionalLocation Management Update Component', () => {
    let comp: FunctionalLocationUpdateComponentType;
    let functionalLocationServiceStub: any;

    beforeEach(() => {
      route = {};
      functionalLocationServiceStub = {
        retrieve: vi.fn(),
        find: vi.fn(),
        update: vi.fn(),
        create: vi.fn(),
      };
      functionalLocationServiceStub.retrieve.mockResolvedValueOnce([]);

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
          functionalLocationService: () => functionalLocationServiceStub,
          abcIndicatorService: () => ({
            retrieve: vi.fn().mockResolvedValue({}),
          }),
          organizationService: () => ({
            retrieve: vi.fn().mockResolvedValue({}),
          }),
          plantSectionService: () => ({
            retrieve: vi.fn().mockResolvedValue({}),
          }),
          plantLocationService: () => ({
            retrieve: vi.fn().mockResolvedValue({}),
          }),
          organizationMemberService: () => ({
            retrieve: vi.fn().mockResolvedValue({}),
          }),
        },
      };
    });

    afterEach(() => {
      vi.resetAllMocks();
    });

    describe('save', () => {
      it('Should call update service on save for existing entity', async () => {
        // GIVEN
        const wrapper = shallowMount(FunctionalLocationUpdate, { global: mountOptions });
        comp = wrapper.vm;
        comp.functionalLocation = functionalLocationSample;
        functionalLocationServiceStub.update.mockResolvedValue(functionalLocationSample);

        // WHEN
        comp.save();
        await comp.$nextTick();

        // THEN
        expect(functionalLocationServiceStub.update).toHaveBeenCalledWith(functionalLocationSample);
        expect(comp.isSaving).toEqual(false);
      });

      it('Should call create service on save for new entity', async () => {
        // GIVEN
        const entity = {};
        functionalLocationServiceStub.create.mockResolvedValue(entity);
        const wrapper = shallowMount(FunctionalLocationUpdate, { global: mountOptions });
        comp = wrapper.vm;
        comp.functionalLocation = entity;

        // WHEN
        comp.save();
        await comp.$nextTick();

        // THEN
        expect(functionalLocationServiceStub.create).toHaveBeenCalledWith(entity);
        expect(comp.isSaving).toEqual(false);
      });
    });

    describe('Before route enter', () => {
      it('Should retrieve data', async () => {
        // GIVEN
        functionalLocationServiceStub.find.mockResolvedValue(functionalLocationSample);
        functionalLocationServiceStub.retrieve.mockResolvedValue([functionalLocationSample]);

        // WHEN
        route = {
          params: {
            functionalLocationId: `${functionalLocationSample.id}`,
          },
        };
        const wrapper = shallowMount(FunctionalLocationUpdate, { global: mountOptions });
        comp = wrapper.vm;
        await comp.$nextTick();

        // THEN
        expect(comp.functionalLocation).toMatchObject(functionalLocationSample);
      });
    });

    describe('Previous state', () => {
      it('Should go previous state', async () => {
        functionalLocationServiceStub.find.mockResolvedValue(functionalLocationSample);
        const wrapper = shallowMount(FunctionalLocationUpdate, { global: mountOptions });
        comp = wrapper.vm;
        await comp.$nextTick();

        comp.previousState();
        await comp.$nextTick();

        expect(routerGoMock).toHaveBeenCalledWith(-1);
      });
    });
  });
});
