import { beforeEach, describe, expect, it, vi } from 'vitest';

import axios from 'axios';
import dayjs from 'dayjs';

import { DATE_FORMAT, DATE_TIME_FORMAT } from '@/shared/composables/date-format';
import { MaterialInventoryCount } from '@/shared/model/material-inventory-count.model';

import MaterialInventoryCountService from './material-inventory-count.service';

const error = {
  response: {
    status: null,
    data: {
      type: null,
    },
  },
};

const axiosStub = {
  get: vi.spyOn(axios, 'get'),
  post: vi.spyOn(axios, 'post'),
  put: vi.spyOn(axios, 'put'),
  patch: vi.spyOn(axios, 'patch'),
  delete: vi.spyOn(axios, 'delete'),
};

describe('Service Tests', () => {
  describe('MaterialInventoryCount Service', () => {
    let service: MaterialInventoryCountService;
    let elemDefault;
    let currentDate: Date;

    beforeEach(() => {
      service = new MaterialInventoryCountService();
      currentDate = new Date();
      elemDefault = new MaterialInventoryCount(
        123,
        'AAAAAAA',
        'AAAAAAA',
        'FULL',
        'DRAFT',
        'AAAAAAA',
        currentDate,
        currentDate,
        currentDate,
        currentDate,
        currentDate,
        currentDate,
        currentDate,
        'AAAAAAA',
        'AAAAAAA',
        currentDate,
        'AAAAAAA',
        currentDate,
      );
    });

    describe('Service methods', () => {
      it('should find an element', async () => {
        const returnedFromService = {
          inventoryDate: dayjs(currentDate).format(DATE_FORMAT),
          plannedStart: dayjs(currentDate).format(DATE_TIME_FORMAT),
          plannedFinish: dayjs(currentDate).format(DATE_TIME_FORMAT),
          startedAt: dayjs(currentDate).format(DATE_TIME_FORMAT),
          submittedAt: dayjs(currentDate).format(DATE_TIME_FORMAT),
          approvedAt: dayjs(currentDate).format(DATE_TIME_FORMAT),
          closedAt: dayjs(currentDate).format(DATE_TIME_FORMAT),
          createdDate: dayjs(currentDate).format(DATE_TIME_FORMAT),
          lastModifiedDate: dayjs(currentDate).format(DATE_TIME_FORMAT),
          ...elemDefault,
        };
        axiosStub.get.mockResolvedValue({ data: returnedFromService });

        return service.find(123).then(res => {
          expect(res).toMatchObject(elemDefault);
        });
      });

      it('should not find an element', async () => {
        axiosStub.get.mockRejectedValue(error);
        return service
          .find(123)
          .then()
          .catch(err => {
            expect(err).toMatchObject(error);
          });
      });

      it('should create a MaterialInventoryCount', async () => {
        const returnedFromService = {
          id: 123,
          inventoryDate: dayjs(currentDate).format(DATE_FORMAT),
          plannedStart: dayjs(currentDate).format(DATE_TIME_FORMAT),
          plannedFinish: dayjs(currentDate).format(DATE_TIME_FORMAT),
          startedAt: dayjs(currentDate).format(DATE_TIME_FORMAT),
          submittedAt: dayjs(currentDate).format(DATE_TIME_FORMAT),
          approvedAt: dayjs(currentDate).format(DATE_TIME_FORMAT),
          closedAt: dayjs(currentDate).format(DATE_TIME_FORMAT),
          createdDate: dayjs(currentDate).format(DATE_TIME_FORMAT),
          lastModifiedDate: dayjs(currentDate).format(DATE_TIME_FORMAT),
          ...elemDefault,
        };
        const expected = {
          inventoryDate: currentDate,
          plannedStart: currentDate,
          plannedFinish: currentDate,
          startedAt: currentDate,
          submittedAt: currentDate,
          approvedAt: currentDate,
          closedAt: currentDate,
          createdDate: currentDate,
          lastModifiedDate: currentDate,
          ...returnedFromService,
        };

        axiosStub.post.mockResolvedValue({ data: returnedFromService });
        return service.create({}).then(res => {
          expect(res).toMatchObject(expected);
        });
      });

      it('should not create a MaterialInventoryCount', async () => {
        axiosStub.post.mockRejectedValue(error);

        return service
          .create({})
          .then()
          .catch(err => {
            expect(err).toMatchObject(error);
          });
      });

      it('should update a MaterialInventoryCount', async () => {
        const returnedFromService = {
          inventoryCode: 'BBBBBB',
          name: 'BBBBBB',
          inventoryType: 'BBBBBB',
          status: 'BBBBBB',
          scopeDescription: 'BBBBBB',
          inventoryDate: dayjs(currentDate).format(DATE_FORMAT),
          plannedStart: dayjs(currentDate).format(DATE_TIME_FORMAT),
          plannedFinish: dayjs(currentDate).format(DATE_TIME_FORMAT),
          startedAt: dayjs(currentDate).format(DATE_TIME_FORMAT),
          submittedAt: dayjs(currentDate).format(DATE_TIME_FORMAT),
          approvedAt: dayjs(currentDate).format(DATE_TIME_FORMAT),
          closedAt: dayjs(currentDate).format(DATE_TIME_FORMAT),
          memo: 'BBBBBB',
          createdBy: 'BBBBBB',
          createdDate: dayjs(currentDate).format(DATE_TIME_FORMAT),
          lastModifiedBy: 'BBBBBB',
          lastModifiedDate: dayjs(currentDate).format(DATE_TIME_FORMAT),
          ...elemDefault,
        };

        const expected = {
          inventoryDate: currentDate,
          plannedStart: currentDate,
          plannedFinish: currentDate,
          startedAt: currentDate,
          submittedAt: currentDate,
          approvedAt: currentDate,
          closedAt: currentDate,
          createdDate: currentDate,
          lastModifiedDate: currentDate,
          ...returnedFromService,
        };
        axiosStub.put.mockResolvedValue({ data: returnedFromService });

        return service.update(expected).then(res => {
          expect(res).toMatchObject(expected);
        });
      });

      it('should not update a MaterialInventoryCount', async () => {
        axiosStub.put.mockRejectedValue(error);

        return service
          .update({})
          .then()
          .catch(err => {
            expect(err).toMatchObject(error);
          });
      });

      it('should partial update a MaterialInventoryCount', async () => {
        const patchObject = {
          inventoryCode: 'BBBBBB',
          status: 'BBBBBB',
          scopeDescription: 'BBBBBB',
          inventoryDate: dayjs(currentDate).format(DATE_FORMAT),
          plannedStart: dayjs(currentDate).format(DATE_TIME_FORMAT),
          startedAt: dayjs(currentDate).format(DATE_TIME_FORMAT),
          memo: 'BBBBBB',
          createdBy: 'BBBBBB',
          ...new MaterialInventoryCount(),
        };
        const returnedFromService = Object.assign(patchObject, elemDefault);

        const expected = {
          inventoryDate: currentDate,
          plannedStart: currentDate,
          plannedFinish: currentDate,
          startedAt: currentDate,
          submittedAt: currentDate,
          approvedAt: currentDate,
          closedAt: currentDate,
          createdDate: currentDate,
          lastModifiedDate: currentDate,
          ...returnedFromService,
        };
        axiosStub.patch.mockResolvedValue({ data: returnedFromService });

        return service.partialUpdate(patchObject).then(res => {
          expect(res).toMatchObject(expected);
        });
      });

      it('should not partial update a MaterialInventoryCount', async () => {
        axiosStub.patch.mockRejectedValue(error);

        return service
          .partialUpdate({})
          .then()
          .catch(err => {
            expect(err).toMatchObject(error);
          });
      });

      it('should return a list of MaterialInventoryCount', async () => {
        const returnedFromService = {
          inventoryCode: 'BBBBBB',
          name: 'BBBBBB',
          inventoryType: 'BBBBBB',
          status: 'BBBBBB',
          scopeDescription: 'BBBBBB',
          inventoryDate: dayjs(currentDate).format(DATE_FORMAT),
          plannedStart: dayjs(currentDate).format(DATE_TIME_FORMAT),
          plannedFinish: dayjs(currentDate).format(DATE_TIME_FORMAT),
          startedAt: dayjs(currentDate).format(DATE_TIME_FORMAT),
          submittedAt: dayjs(currentDate).format(DATE_TIME_FORMAT),
          approvedAt: dayjs(currentDate).format(DATE_TIME_FORMAT),
          closedAt: dayjs(currentDate).format(DATE_TIME_FORMAT),
          memo: 'BBBBBB',
          createdBy: 'BBBBBB',
          createdDate: dayjs(currentDate).format(DATE_TIME_FORMAT),
          lastModifiedBy: 'BBBBBB',
          lastModifiedDate: dayjs(currentDate).format(DATE_TIME_FORMAT),
          ...elemDefault,
        };
        const expected = {
          inventoryDate: currentDate,
          plannedStart: currentDate,
          plannedFinish: currentDate,
          startedAt: currentDate,
          submittedAt: currentDate,
          approvedAt: currentDate,
          closedAt: currentDate,
          createdDate: currentDate,
          lastModifiedDate: currentDate,
          ...returnedFromService,
        };
        axiosStub.get.mockResolvedValue([returnedFromService]);
        return service.retrieve({ sort: {}, page: 0, size: 10 }).then(res => {
          expect(res).toContainEqual(expected);
        });
      });

      it('should not return a list of MaterialInventoryCount', async () => {
        axiosStub.get.mockRejectedValue(error);

        return service
          .retrieve()
          .then()
          .catch(err => {
            expect(err).toMatchObject(error);
          });
      });

      it('should delete a MaterialInventoryCount', async () => {
        axiosStub.delete.mockResolvedValue({ ok: true });
        return service.delete(123).then(res => {
          expect(res.ok).toBeTruthy();
        });
      });

      it('should not delete a MaterialInventoryCount', async () => {
        axiosStub.delete.mockRejectedValue(error);

        return service
          .delete(123)
          .then()
          .catch(err => {
            expect(err).toMatchObject(error);
          });
      });
    });
  });
});
