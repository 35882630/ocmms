import { afterEach, beforeEach, describe, expect, it, vi } from 'vitest';
import { type RouteLocation } from 'vue-router';

import { type MountingOptions, shallowMount } from '@vue/test-utils';
import dayjs from 'dayjs';

import AlertService from '@/shared/alert/alert.service';
import { DATE_TIME_LONG_FORMAT } from '@/shared/composables/date-format';

import DocumentUpdate from './document-update.vue';

type DocumentUpdateComponentType = InstanceType<typeof DocumentUpdate>;

let route: Partial<RouteLocation>;
const routerGoMock = vi.fn();

vi.mock('vue-router', () => ({
  useRoute: () => route,
  useRouter: () => ({ go: routerGoMock }),
}));

const documentSample = { id: 123 };

describe('Component Tests', () => {
  let mountOptions: MountingOptions<DocumentUpdateComponentType>['global'];
  let alertService: AlertService;

  describe('Document Management Update Component', () => {
    let comp: DocumentUpdateComponentType;
    let documentServiceStub: any;

    beforeEach(() => {
      route = {};
      documentServiceStub = {
        retrieve: vi.fn(),
        find: vi.fn(),
        update: vi.fn(),
        create: vi.fn(),
      };
      documentServiceStub.retrieve.mockResolvedValueOnce([]);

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
          documentService: () => documentServiceStub,
          organizationMemberService: () => ({
            retrieve: vi.fn().mockResolvedValue({}),
          }),
          workPermitService: () => ({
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
        const wrapper = shallowMount(DocumentUpdate, { global: mountOptions });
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
        const wrapper = shallowMount(DocumentUpdate, { global: mountOptions });
        comp = wrapper.vm;
        comp.document = documentSample;
        documentServiceStub.update.mockResolvedValue(documentSample);

        // WHEN
        comp.save();
        await comp.$nextTick();

        // THEN
        expect(documentServiceStub.update).toHaveBeenCalledWith(documentSample);
        expect(comp.isSaving).toEqual(false);
      });

      it('Should call create service on save for new entity', async () => {
        // GIVEN
        const entity = {};
        documentServiceStub.create.mockResolvedValue(entity);
        const wrapper = shallowMount(DocumentUpdate, { global: mountOptions });
        comp = wrapper.vm;
        comp.document = entity;

        // WHEN
        comp.save();
        await comp.$nextTick();

        // THEN
        expect(documentServiceStub.create).toHaveBeenCalledWith(entity);
        expect(comp.isSaving).toEqual(false);
      });
    });

    describe('Before route enter', () => {
      it('Should retrieve data', async () => {
        // GIVEN
        documentServiceStub.find.mockResolvedValue(documentSample);
        documentServiceStub.retrieve.mockResolvedValue([documentSample]);

        // WHEN
        route = {
          params: {
            documentId: `${documentSample.id}`,
          },
        };
        const wrapper = shallowMount(DocumentUpdate, { global: mountOptions });
        comp = wrapper.vm;
        await comp.$nextTick();

        // THEN
        expect(comp.document).toMatchObject(documentSample);
      });
    });

    describe('Previous state', () => {
      it('Should go previous state', async () => {
        documentServiceStub.find.mockResolvedValue(documentSample);
        const wrapper = shallowMount(DocumentUpdate, { global: mountOptions });
        comp = wrapper.vm;
        await comp.$nextTick();

        comp.previousState();
        await comp.$nextTick();

        expect(routerGoMock).toHaveBeenCalledWith(-1);
      });
    });
  });
});
