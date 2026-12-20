import { beforeEach, describe, expect, it, vi } from 'vitest';

import axios from 'axios';
import dayjs from 'dayjs';

import { DATE_TIME_FORMAT } from '@/shared/composables/date-format';
import { MaterialInventoryCountItem } from '@/shared/model/material-inventory-count-item.model';

import MaterialInventoryCountItemService from './material-inventory-count-item.service';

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
  describe('MaterialInventoryCountItem Service', () => {
    let service: MaterialInventoryCountItemService;
    let elemDefault;
    let currentDate: Date;

    beforeEach(() => {
      service = new MaterialInventoryCountItemService();
      currentDate = new Date();
      elemDefault = new MaterialInventoryCountItem(
        123,
        0,
        'PENDING',
        'MANUAL',
        'AAAAAAA',
        'AAAAAAA',
        'AAAAAAA',
        'AAAAAAA',
        'AAAAAAA',
        'AAAAAAA',
        'AAAAAAA',
        'AAAAAAA',
        'AAAAAAA',
        'AAAAAAA',
        'AAAAAAA',
        'AAAAAAA',
        'UNKNOWN',
        false,
        false,
        false,
        false,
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
          countedAt: dayjs(currentDate).format(DATE_TIME_FORMAT),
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

      it('should create a MaterialInventoryCountItem', async () => {
        const returnedFromService = {
          id: 123,
          countedAt: dayjs(currentDate).format(DATE_TIME_FORMAT),
          createdDate: dayjs(currentDate).format(DATE_TIME_FORMAT),
          lastModifiedDate: dayjs(currentDate).format(DATE_TIME_FORMAT),
          ...elemDefault,
        };
        const expected = { countedAt: currentDate, createdDate: currentDate, lastModifiedDate: currentDate, ...returnedFromService };

        axiosStub.post.mockResolvedValue({ data: returnedFromService });
        return service.create({}).then(res => {
          expect(res).toMatchObject(expected);
        });
      });

      it('should not create a MaterialInventoryCountItem', async () => {
        axiosStub.post.mockRejectedValue(error);

        return service
          .create({})
          .then()
          .catch(err => {
            expect(err).toMatchObject(error);
          });
      });

      it('should update a MaterialInventoryCountItem', async () => {
        const returnedFromService = {
          lineNumber: 1,
          resultStatus: 'BBBBBB',
          inventoryMethod: 'BBBBBB',
          expectedDepartment: 'BBBBBB',
          actualDepartment: 'BBBBBB',
          expectedLocation: 'BBBBBB',
          actualLocation: 'BBBBBB',
          expectedRoom: 'BBBBBB',
          actualRoom: 'BBBBBB',
          expectedCustodian: 'BBBBBB',
          actualCustodian: 'BBBBBB',
          expectedMaterialStatus: 'BBBBBB',
          observedMaterialCode: 'BBBBBB',
          observedDescription: 'BBBBBB',
          observedSerialNumber: 'BBBBBB',
          observedCondition: 'BBBBBB',
          locationMatches: true,
          custodianMatches: true,
          conditionMatches: true,
          tagVerified: true,
          countedAt: dayjs(currentDate).format(DATE_TIME_FORMAT),
          notes: 'BBBBBB',
          createdBy: 'BBBBBB',
          createdDate: dayjs(currentDate).format(DATE_TIME_FORMAT),
          lastModifiedBy: 'BBBBBB',
          lastModifiedDate: dayjs(currentDate).format(DATE_TIME_FORMAT),
          ...elemDefault,
        };

        const expected = { countedAt: currentDate, createdDate: currentDate, lastModifiedDate: currentDate, ...returnedFromService };
        axiosStub.put.mockResolvedValue({ data: returnedFromService });

        return service.update(expected).then(res => {
          expect(res).toMatchObject(expected);
        });
      });

      it('should not update a MaterialInventoryCountItem', async () => {
        axiosStub.put.mockRejectedValue(error);

        return service
          .update({})
          .then()
          .catch(err => {
            expect(err).toMatchObject(error);
          });
      });

      it('should partial update a MaterialInventoryCountItem', async () => {
        const patchObject = {
          lineNumber: 1,
          resultStatus: 'BBBBBB',
          inventoryMethod: 'BBBBBB',
          actualLocation: 'BBBBBB',
          expectedRoom: 'BBBBBB',
          expectedCustodian: 'BBBBBB',
          actualCustodian: 'BBBBBB',
          expectedMaterialStatus: 'BBBBBB',
          observedDescription: 'BBBBBB',
          locationMatches: true,
          conditionMatches: true,
          lastModifiedBy: 'BBBBBB',
          ...new MaterialInventoryCountItem(),
        };
        const returnedFromService = Object.assign(patchObject, elemDefault);

        const expected = { countedAt: currentDate, createdDate: currentDate, lastModifiedDate: currentDate, ...returnedFromService };
        axiosStub.patch.mockResolvedValue({ data: returnedFromService });

        return service.partialUpdate(patchObject).then(res => {
          expect(res).toMatchObject(expected);
        });
      });

      it('should not partial update a MaterialInventoryCountItem', async () => {
        axiosStub.patch.mockRejectedValue(error);

        return service
          .partialUpdate({})
          .then()
          .catch(err => {
            expect(err).toMatchObject(error);
          });
      });

      it('should return a list of MaterialInventoryCountItem', async () => {
        const returnedFromService = {
          lineNumber: 1,
          resultStatus: 'BBBBBB',
          inventoryMethod: 'BBBBBB',
          expectedDepartment: 'BBBBBB',
          actualDepartment: 'BBBBBB',
          expectedLocation: 'BBBBBB',
          actualLocation: 'BBBBBB',
          expectedRoom: 'BBBBBB',
          actualRoom: 'BBBBBB',
          expectedCustodian: 'BBBBBB',
          actualCustodian: 'BBBBBB',
          expectedMaterialStatus: 'BBBBBB',
          observedMaterialCode: 'BBBBBB',
          observedDescription: 'BBBBBB',
          observedSerialNumber: 'BBBBBB',
          observedCondition: 'BBBBBB',
          locationMatches: true,
          custodianMatches: true,
          conditionMatches: true,
          tagVerified: true,
          countedAt: dayjs(currentDate).format(DATE_TIME_FORMAT),
          notes: 'BBBBBB',
          createdBy: 'BBBBBB',
          createdDate: dayjs(currentDate).format(DATE_TIME_FORMAT),
          lastModifiedBy: 'BBBBBB',
          lastModifiedDate: dayjs(currentDate).format(DATE_TIME_FORMAT),
          ...elemDefault,
        };
        const expected = { countedAt: currentDate, createdDate: currentDate, lastModifiedDate: currentDate, ...returnedFromService };
        axiosStub.get.mockResolvedValue([returnedFromService]);
        return service.retrieve({ sort: {}, page: 0, size: 10 }).then(res => {
          expect(res).toContainEqual(expected);
        });
      });

      it('should not return a list of MaterialInventoryCountItem', async () => {
        axiosStub.get.mockRejectedValue(error);

        return service
          .retrieve()
          .then()
          .catch(err => {
            expect(err).toMatchObject(error);
          });
      });

      it('should delete a MaterialInventoryCountItem', async () => {
        axiosStub.delete.mockResolvedValue({ ok: true });
        return service.delete(123).then(res => {
          expect(res.ok).toBeTruthy();
        });
      });

      it('should not delete a MaterialInventoryCountItem', async () => {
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
