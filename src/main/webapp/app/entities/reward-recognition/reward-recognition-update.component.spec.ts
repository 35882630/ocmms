import { afterEach, beforeEach, describe, expect, it, vi } from 'vitest';
import { type RouteLocation } from 'vue-router';

import { type MountingOptions, shallowMount } from '@vue/test-utils';

import AlertService from '@/shared/alert/alert.service';

import RewardRecognitionUpdate from './reward-recognition-update.vue';

type RewardRecognitionUpdateComponentType = InstanceType<typeof RewardRecognitionUpdate>;

let route: Partial<RouteLocation>;
const routerGoMock = vi.fn();

vi.mock('vue-router', () => ({
  useRoute: () => route,
  useRouter: () => ({ go: routerGoMock }),
}));

const rewardRecognitionSample = { id: 123 };

describe('Component Tests', () => {
  let mountOptions: MountingOptions<RewardRecognitionUpdateComponentType>['global'];
  let alertService: AlertService;

  describe('RewardRecognition Management Update Component', () => {
    let comp: RewardRecognitionUpdateComponentType;
    let rewardRecognitionServiceStub: any;

    beforeEach(() => {
      route = {};
      rewardRecognitionServiceStub = {
        retrieve: vi.fn(),
        find: vi.fn(),
        update: vi.fn(),
        create: vi.fn(),
      };
      rewardRecognitionServiceStub.retrieve.mockResolvedValueOnce([]);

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
          rewardRecognitionService: () => rewardRecognitionServiceStub,
          organizationMemberService: () => ({
            retrieve: vi.fn().mockResolvedValue({}),
          }),
          organizationService: () => ({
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
        const wrapper = shallowMount(RewardRecognitionUpdate, { global: mountOptions });
        comp = wrapper.vm;
        comp.rewardRecognition = rewardRecognitionSample;
        rewardRecognitionServiceStub.update.mockResolvedValue(rewardRecognitionSample);

        // WHEN
        comp.save();
        await comp.$nextTick();

        // THEN
        expect(rewardRecognitionServiceStub.update).toHaveBeenCalledWith(rewardRecognitionSample);
        expect(comp.isSaving).toEqual(false);
      });

      it('Should call create service on save for new entity', async () => {
        // GIVEN
        const entity = {};
        rewardRecognitionServiceStub.create.mockResolvedValue(entity);
        const wrapper = shallowMount(RewardRecognitionUpdate, { global: mountOptions });
        comp = wrapper.vm;
        comp.rewardRecognition = entity;

        // WHEN
        comp.save();
        await comp.$nextTick();

        // THEN
        expect(rewardRecognitionServiceStub.create).toHaveBeenCalledWith(entity);
        expect(comp.isSaving).toEqual(false);
      });
    });

    describe('Before route enter', () => {
      it('Should retrieve data', async () => {
        // GIVEN
        rewardRecognitionServiceStub.find.mockResolvedValue(rewardRecognitionSample);
        rewardRecognitionServiceStub.retrieve.mockResolvedValue([rewardRecognitionSample]);

        // WHEN
        route = {
          params: {
            rewardRecognitionId: `${rewardRecognitionSample.id}`,
          },
        };
        const wrapper = shallowMount(RewardRecognitionUpdate, { global: mountOptions });
        comp = wrapper.vm;
        await comp.$nextTick();

        // THEN
        expect(comp.rewardRecognition).toMatchObject(rewardRecognitionSample);
      });
    });

    describe('Previous state', () => {
      it('Should go previous state', async () => {
        rewardRecognitionServiceStub.find.mockResolvedValue(rewardRecognitionSample);
        const wrapper = shallowMount(RewardRecognitionUpdate, { global: mountOptions });
        comp = wrapper.vm;
        await comp.$nextTick();

        comp.previousState();
        await comp.$nextTick();

        expect(routerGoMock).toHaveBeenCalledWith(-1);
      });
    });
  });
});
