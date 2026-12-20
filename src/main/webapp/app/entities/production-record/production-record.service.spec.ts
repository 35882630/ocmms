import { beforeEach, describe, expect, it, vi } from 'vitest';

import axios from 'axios';
import dayjs from 'dayjs';

import { DATE_TIME_FORMAT } from '@/shared/composables/date-format';
import { ProductionRecord } from '@/shared/model/production-record.model';

import ProductionRecordService from './production-record.service';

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
  describe('ProductionRecord Service', () => {
    let service: ProductionRecordService;
    let elemDefault;
    let currentDate: Date;

    beforeEach(() => {
      service = new ProductionRecordService();
      currentDate = new Date();
      elemDefault = new ProductionRecord(
        123,
        'AAAAAAA',
        currentDate,
        currentDate,
        'ACTUAL',
        'AAAAAAA',
        'AAAAAAA',
        0,
        0,
        0,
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
          periodStart: dayjs(currentDate).format(DATE_TIME_FORMAT),
          periodEnd: dayjs(currentDate).format(DATE_TIME_FORMAT),
          recordedAt: dayjs(currentDate).format(DATE_TIME_FORMAT),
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

      it('should create a ProductionRecord', async () => {
        const returnedFromService = {
          id: 123,
          periodStart: dayjs(currentDate).format(DATE_TIME_FORMAT),
          periodEnd: dayjs(currentDate).format(DATE_TIME_FORMAT),
          recordedAt: dayjs(currentDate).format(DATE_TIME_FORMAT),
          createdDate: dayjs(currentDate).format(DATE_TIME_FORMAT),
          lastModifiedDate: dayjs(currentDate).format(DATE_TIME_FORMAT),
          ...elemDefault,
        };
        const expected = {
          periodStart: currentDate,
          periodEnd: currentDate,
          recordedAt: currentDate,
          createdDate: currentDate,
          lastModifiedDate: currentDate,
          ...returnedFromService,
        };

        axiosStub.post.mockResolvedValue({ data: returnedFromService });
        return service.create({}).then(res => {
          expect(res).toMatchObject(expected);
        });
      });

      it('should not create a ProductionRecord', async () => {
        axiosStub.post.mockRejectedValue(error);

        return service
          .create({})
          .then()
          .catch(err => {
            expect(err).toMatchObject(error);
          });
      });

      it('should update a ProductionRecord', async () => {
        const returnedFromService = {
          recordCode: 'BBBBBB',
          periodStart: dayjs(currentDate).format(DATE_TIME_FORMAT),
          periodEnd: dayjs(currentDate).format(DATE_TIME_FORMAT),
          productionType: 'BBBBBB',
          productCode: 'BBBBBB',
          productName: 'BBBBBB',
          producedQuantity: 1,
          goodQuantity: 1,
          scrapQuantity: 1,
          recordedAt: dayjs(currentDate).format(DATE_TIME_FORMAT),
          memo: 'BBBBBB',
          createdBy: 'BBBBBB',
          createdDate: dayjs(currentDate).format(DATE_TIME_FORMAT),
          lastModifiedBy: 'BBBBBB',
          lastModifiedDate: dayjs(currentDate).format(DATE_TIME_FORMAT),
          ...elemDefault,
        };

        const expected = {
          periodStart: currentDate,
          periodEnd: currentDate,
          recordedAt: currentDate,
          createdDate: currentDate,
          lastModifiedDate: currentDate,
          ...returnedFromService,
        };
        axiosStub.put.mockResolvedValue({ data: returnedFromService });

        return service.update(expected).then(res => {
          expect(res).toMatchObject(expected);
        });
      });

      it('should not update a ProductionRecord', async () => {
        axiosStub.put.mockRejectedValue(error);

        return service
          .update({})
          .then()
          .catch(err => {
            expect(err).toMatchObject(error);
          });
      });

      it('should partial update a ProductionRecord', async () => {
        const patchObject = {
          periodEnd: dayjs(currentDate).format(DATE_TIME_FORMAT),
          productCode: 'BBBBBB',
          productName: 'BBBBBB',
          scrapQuantity: 1,
          lastModifiedBy: 'BBBBBB',
          lastModifiedDate: dayjs(currentDate).format(DATE_TIME_FORMAT),
          ...new ProductionRecord(),
        };
        const returnedFromService = Object.assign(patchObject, elemDefault);

        const expected = {
          periodStart: currentDate,
          periodEnd: currentDate,
          recordedAt: currentDate,
          createdDate: currentDate,
          lastModifiedDate: currentDate,
          ...returnedFromService,
        };
        axiosStub.patch.mockResolvedValue({ data: returnedFromService });

        return service.partialUpdate(patchObject).then(res => {
          expect(res).toMatchObject(expected);
        });
      });

      it('should not partial update a ProductionRecord', async () => {
        axiosStub.patch.mockRejectedValue(error);

        return service
          .partialUpdate({})
          .then()
          .catch(err => {
            expect(err).toMatchObject(error);
          });
      });

      it('should return a list of ProductionRecord', async () => {
        const returnedFromService = {
          recordCode: 'BBBBBB',
          periodStart: dayjs(currentDate).format(DATE_TIME_FORMAT),
          periodEnd: dayjs(currentDate).format(DATE_TIME_FORMAT),
          productionType: 'BBBBBB',
          productCode: 'BBBBBB',
          productName: 'BBBBBB',
          producedQuantity: 1,
          goodQuantity: 1,
          scrapQuantity: 1,
          recordedAt: dayjs(currentDate).format(DATE_TIME_FORMAT),
          memo: 'BBBBBB',
          createdBy: 'BBBBBB',
          createdDate: dayjs(currentDate).format(DATE_TIME_FORMAT),
          lastModifiedBy: 'BBBBBB',
          lastModifiedDate: dayjs(currentDate).format(DATE_TIME_FORMAT),
          ...elemDefault,
        };
        const expected = {
          periodStart: currentDate,
          periodEnd: currentDate,
          recordedAt: currentDate,
          createdDate: currentDate,
          lastModifiedDate: currentDate,
          ...returnedFromService,
        };
        axiosStub.get.mockResolvedValue([returnedFromService]);
        return service.retrieve({ sort: {}, page: 0, size: 10 }).then(res => {
          expect(res).toContainEqual(expected);
        });
      });

      it('should not return a list of ProductionRecord', async () => {
        axiosStub.get.mockRejectedValue(error);

        return service
          .retrieve()
          .then()
          .catch(err => {
            expect(err).toMatchObject(error);
          });
      });

      it('should delete a ProductionRecord', async () => {
        axiosStub.delete.mockResolvedValue({ ok: true });
        return service.delete(123).then(res => {
          expect(res.ok).toBeTruthy();
        });
      });

      it('should not delete a ProductionRecord', async () => {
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
