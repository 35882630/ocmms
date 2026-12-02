import { afterEach, beforeEach, describe, expect, it, vi } from 'vitest';
import { type RouteLocation } from 'vue-router';

import { type MountingOptions, shallowMount } from '@vue/test-utils';

import AlertService from '@/shared/alert/alert.service';

import PurchaseRequestPriorityUpdate from './purchase-request-priority-update.vue';

type PurchaseRequestPriorityUpdateComponentType = InstanceType<typeof PurchaseRequestPriorityUpdate>;

let route: Partial<RouteLocation>;
const routerGoMock = vi.fn();

vi.mock('vue-router', () => ({
  useRoute: () => route,
  useRouter: () => ({ go: routerGoMock }),
}));

const purchaseRequestPrioritySample = { id: 123 };

describe('Component Tests', () => {
  let mountOptions: MountingOptions<PurchaseRequestPriorityUpdateComponentType>['global'];
  let alertService: AlertService;

  describe('PurchaseRequestPriority Management Update Component', () => {
    let comp: PurchaseRequestPriorityUpdateComponentType;
    let purchaseRequestPriorityServiceStub: any;

    beforeEach(() => {
      route = {};
      purchaseRequestPriorityServiceStub = {
        retrieve: vi.fn(),
        find: vi.fn(),
        update: vi.fn(),
        create: vi.fn(),
      };
      purchaseRequestPriorityServiceStub.retrieve.mockResolvedValueOnce([]);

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
          purchaseRequestPriorityService: () => purchaseRequestPriorityServiceStub,
        },
      };
    });

    afterEach(() => {
      vi.resetAllMocks();
    });

    describe('save', () => {
      it('Should call update service on save for existing entity', async () => {
        // GIVEN
        const wrapper = shallowMount(PurchaseRequestPriorityUpdate, { global: mountOptions });
        comp = wrapper.vm;
        comp.purchaseRequestPriority = purchaseRequestPrioritySample;
        purchaseRequestPriorityServiceStub.update.mockResolvedValue(purchaseRequestPrioritySample);

        // WHEN
        comp.save();
        await comp.$nextTick();

        // THEN
        expect(purchaseRequestPriorityServiceStub.update).toHaveBeenCalledWith(purchaseRequestPrioritySample);
        expect(comp.isSaving).toEqual(false);
      });

      it('Should call create service on save for new entity', async () => {
        // GIVEN
        const entity = {};
        purchaseRequestPriorityServiceStub.create.mockResolvedValue(entity);
        const wrapper = shallowMount(PurchaseRequestPriorityUpdate, { global: mountOptions });
        comp = wrapper.vm;
        comp.purchaseRequestPriority = entity;

        // WHEN
        comp.save();
        await comp.$nextTick();

        // THEN
        expect(purchaseRequestPriorityServiceStub.create).toHaveBeenCalledWith(entity);
        expect(comp.isSaving).toEqual(false);
      });
    });

    describe('Before route enter', () => {
      it('Should retrieve data', async () => {
        // GIVEN
        purchaseRequestPriorityServiceStub.find.mockResolvedValue(purchaseRequestPrioritySample);
        purchaseRequestPriorityServiceStub.retrieve.mockResolvedValue([purchaseRequestPrioritySample]);

        // WHEN
        route = {
          params: {
            purchaseRequestPriorityId: `${purchaseRequestPrioritySample.id}`,
          },
        };
        const wrapper = shallowMount(PurchaseRequestPriorityUpdate, { global: mountOptions });
        comp = wrapper.vm;
        await comp.$nextTick();

        // THEN
        expect(comp.purchaseRequestPriority).toMatchObject(purchaseRequestPrioritySample);
      });
    });

    describe('Previous state', () => {
      it('Should go previous state', async () => {
        purchaseRequestPriorityServiceStub.find.mockResolvedValue(purchaseRequestPrioritySample);
        const wrapper = shallowMount(PurchaseRequestPriorityUpdate, { global: mountOptions });
        comp = wrapper.vm;
        await comp.$nextTick();

        comp.previousState();
        await comp.$nextTick();

        expect(routerGoMock).toHaveBeenCalledWith(-1);
      });
    });
  });
});
