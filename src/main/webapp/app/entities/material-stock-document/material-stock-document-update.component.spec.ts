import { afterEach, beforeEach, describe, expect, it, vi } from 'vitest';
import { type RouteLocation } from 'vue-router';

import { type MountingOptions, shallowMount } from '@vue/test-utils';
import dayjs from 'dayjs';

import AlertService from '@/shared/alert/alert.service';
import { DATE_TIME_LONG_FORMAT } from '@/shared/composables/date-format';

import MaterialStockDocumentUpdate from './material-stock-document-update.vue';

type MaterialStockDocumentUpdateComponentType = InstanceType<typeof MaterialStockDocumentUpdate>;

let route: Partial<RouteLocation>;
const routerGoMock = vi.fn();

vi.mock('vue-router', () => ({
  useRoute: () => route,
  useRouter: () => ({ go: routerGoMock }),
}));

const materialStockDocumentSample = { id: 123 };

describe('Component Tests', () => {
  let mountOptions: MountingOptions<MaterialStockDocumentUpdateComponentType>['global'];
  let alertService: AlertService;

  describe('MaterialStockDocument Management Update Component', () => {
    let comp: MaterialStockDocumentUpdateComponentType;
    let materialStockDocumentServiceStub: any;

    beforeEach(() => {
      route = {};
      materialStockDocumentServiceStub = {
        retrieve: vi.fn(),
        find: vi.fn(),
        update: vi.fn(),
        create: vi.fn(),
      };
      materialStockDocumentServiceStub.retrieve.mockResolvedValueOnce([]);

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
          materialStockDocumentService: () => materialStockDocumentServiceStub,
        },
      };
    });

    afterEach(() => {
      vi.resetAllMocks();
    });

    describe('load', () => {
      beforeEach(() => {
        const wrapper = shallowMount(MaterialStockDocumentUpdate, { global: mountOptions });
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
        const wrapper = shallowMount(MaterialStockDocumentUpdate, { global: mountOptions });
        comp = wrapper.vm;
        comp.materialStockDocument = materialStockDocumentSample;
        materialStockDocumentServiceStub.update.mockResolvedValue(materialStockDocumentSample);

        // WHEN
        comp.save();
        await comp.$nextTick();

        // THEN
        expect(materialStockDocumentServiceStub.update).toHaveBeenCalledWith(materialStockDocumentSample);
        expect(comp.isSaving).toEqual(false);
      });

      it('Should call create service on save for new entity', async () => {
        // GIVEN
        const entity = {};
        materialStockDocumentServiceStub.create.mockResolvedValue(entity);
        const wrapper = shallowMount(MaterialStockDocumentUpdate, { global: mountOptions });
        comp = wrapper.vm;
        comp.materialStockDocument = entity;

        // WHEN
        comp.save();
        await comp.$nextTick();

        // THEN
        expect(materialStockDocumentServiceStub.create).toHaveBeenCalledWith(entity);
        expect(comp.isSaving).toEqual(false);
      });
    });

    describe('Before route enter', () => {
      it('Should retrieve data', async () => {
        // GIVEN
        materialStockDocumentServiceStub.find.mockResolvedValue(materialStockDocumentSample);
        materialStockDocumentServiceStub.retrieve.mockResolvedValue([materialStockDocumentSample]);

        // WHEN
        route = {
          params: {
            materialStockDocumentId: `${materialStockDocumentSample.id}`,
          },
        };
        const wrapper = shallowMount(MaterialStockDocumentUpdate, { global: mountOptions });
        comp = wrapper.vm;
        await comp.$nextTick();

        // THEN
        expect(comp.materialStockDocument).toMatchObject(materialStockDocumentSample);
      });
    });

    describe('Previous state', () => {
      it('Should go previous state', async () => {
        materialStockDocumentServiceStub.find.mockResolvedValue(materialStockDocumentSample);
        const wrapper = shallowMount(MaterialStockDocumentUpdate, { global: mountOptions });
        comp = wrapper.vm;
        await comp.$nextTick();

        comp.previousState();
        await comp.$nextTick();

        expect(routerGoMock).toHaveBeenCalledWith(-1);
      });
    });
  });
});
