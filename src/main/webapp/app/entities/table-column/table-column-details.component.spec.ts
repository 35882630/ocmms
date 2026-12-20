import { afterEach, beforeEach, describe, expect, it, vi } from 'vitest';
import { type RouteLocation } from 'vue-router';

import { type MountingOptions, shallowMount } from '@vue/test-utils';

import AlertService from '@/shared/alert/alert.service';

import TableColumnDetails from './table-column-details.vue';

type TableColumnDetailsComponentType = InstanceType<typeof TableColumnDetails>;

let route: Partial<RouteLocation>;
const routerGoMock = vi.fn();

vi.mock('vue-router', () => ({
  useRoute: () => route,
  useRouter: () => ({ go: routerGoMock }),
}));

const tableColumnSample = { id: 123 };

describe('Component Tests', () => {
  let alertService: AlertService;

  afterEach(() => {
    vi.resetAllMocks();
  });

  describe('TableColumn Management Detail Component', () => {
    let tableColumnServiceStub: any;
    let mountOptions: MountingOptions<TableColumnDetailsComponentType>['global'];

    beforeEach(() => {
      route = {};
      tableColumnServiceStub = {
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
          tableColumnService: () => tableColumnServiceStub,
        },
      };
    });

    describe('Navigate to details', () => {
      it('Should call load all on init', async () => {
        // GIVEN
        tableColumnServiceStub.find.mockResolvedValue(tableColumnSample);
        route = {
          params: {
            tableColumnId: `${123}`,
          },
        };
        const wrapper = shallowMount(TableColumnDetails, { global: mountOptions });
        const comp = wrapper.vm;
        // WHEN
        await comp.$nextTick();

        // THEN
        expect(comp.tableColumn).toMatchObject(tableColumnSample);
      });
    });

    describe('Previous state', () => {
      it('Should go previous state', async () => {
        tableColumnServiceStub.find.mockResolvedValue(tableColumnSample);
        const wrapper = shallowMount(TableColumnDetails, { global: mountOptions });
        const comp = wrapper.vm;
        await comp.$nextTick();

        comp.previousState();
        await comp.$nextTick();

        expect(routerGoMock).toHaveBeenCalledWith(-1);
      });
    });
  });
});
