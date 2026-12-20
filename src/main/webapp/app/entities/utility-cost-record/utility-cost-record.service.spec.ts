import { beforeEach, describe, expect, it, vi } from 'vitest';

import axios from 'axios';
import dayjs from 'dayjs';

import { DATE_TIME_FORMAT } from '@/shared/composables/date-format';
import { UtilityCostRecord } from '@/shared/model/utility-cost-record.model';

import UtilityCostRecordService from './utility-cost-record.service';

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
  describe('UtilityCostRecord Service', () => {
    let service: UtilityCostRecordService;
    let elemDefault;
    let currentDate: Date;

    beforeEach(() => {
      service = new UtilityCostRecordService();
      currentDate = new Date();
      elemDefault = new UtilityCostRecord(
        123,
        'AAAAAAA',
        'ELECTRICITY',
        'CONSUMPTION',
        currentDate,
        currentDate,
        0,
        0,
        0,
        0,
        0,
        'AAAAAAA',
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

      it('should create a UtilityCostRecord', async () => {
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

      it('should not create a UtilityCostRecord', async () => {
        axiosStub.post.mockRejectedValue(error);

        return service
          .create({})
          .then()
          .catch(err => {
            expect(err).toMatchObject(error);
          });
      });

      it('should update a UtilityCostRecord', async () => {
        const returnedFromService = {
          costRecordCode: 'BBBBBB',
          utilityType: 'BBBBBB',
          costType: 'BBBBBB',
          periodStart: dayjs(currentDate).format(DATE_TIME_FORMAT),
          periodEnd: dayjs(currentDate).format(DATE_TIME_FORMAT),
          usageQuantity: 1,
          unitPrice: 1,
          fixedCharge: 1,
          taxAmount: 1,
          totalAmount: 1,
          invoiceNumber: 'BBBBBB',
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

      it('should not update a UtilityCostRecord', async () => {
        axiosStub.put.mockRejectedValue(error);

        return service
          .update({})
          .then()
          .catch(err => {
            expect(err).toMatchObject(error);
          });
      });

      it('should partial update a UtilityCostRecord', async () => {
        const patchObject = {
          utilityType: 'BBBBBB',
          costType: 'BBBBBB',
          periodStart: dayjs(currentDate).format(DATE_TIME_FORMAT),
          periodEnd: dayjs(currentDate).format(DATE_TIME_FORMAT),
          usageQuantity: 1,
          unitPrice: 1,
          fixedCharge: 1,
          totalAmount: 1,
          invoiceNumber: 'BBBBBB',
          recordedAt: dayjs(currentDate).format(DATE_TIME_FORMAT),
          createdDate: dayjs(currentDate).format(DATE_TIME_FORMAT),
          lastModifiedBy: 'BBBBBB',
          lastModifiedDate: dayjs(currentDate).format(DATE_TIME_FORMAT),
          ...new UtilityCostRecord(),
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

      it('should not partial update a UtilityCostRecord', async () => {
        axiosStub.patch.mockRejectedValue(error);

        return service
          .partialUpdate({})
          .then()
          .catch(err => {
            expect(err).toMatchObject(error);
          });
      });

      it('should return a list of UtilityCostRecord', async () => {
        const returnedFromService = {
          costRecordCode: 'BBBBBB',
          utilityType: 'BBBBBB',
          costType: 'BBBBBB',
          periodStart: dayjs(currentDate).format(DATE_TIME_FORMAT),
          periodEnd: dayjs(currentDate).format(DATE_TIME_FORMAT),
          usageQuantity: 1,
          unitPrice: 1,
          fixedCharge: 1,
          taxAmount: 1,
          totalAmount: 1,
          invoiceNumber: 'BBBBBB',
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

      it('should not return a list of UtilityCostRecord', async () => {
        axiosStub.get.mockRejectedValue(error);

        return service
          .retrieve()
          .then()
          .catch(err => {
            expect(err).toMatchObject(error);
          });
      });

      it('should delete a UtilityCostRecord', async () => {
        axiosStub.delete.mockResolvedValue({ ok: true });
        return service.delete(123).then(res => {
          expect(res.ok).toBeTruthy();
        });
      });

      it('should not delete a UtilityCostRecord', async () => {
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
