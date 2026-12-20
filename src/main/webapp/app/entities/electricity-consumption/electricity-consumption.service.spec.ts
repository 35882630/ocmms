import { beforeEach, describe, expect, it, vi } from 'vitest';

import axios from 'axios';
import dayjs from 'dayjs';

import { DATE_TIME_FORMAT } from '@/shared/composables/date-format';
import { ElectricityConsumption } from '@/shared/model/electricity-consumption.model';

import ElectricityConsumptionService from './electricity-consumption.service';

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
  describe('ElectricityConsumption Service', () => {
    let service: ElectricityConsumptionService;
    let elemDefault;
    let currentDate: Date;

    beforeEach(() => {
      service = new ElectricityConsumptionService();
      currentDate = new Date();
      elemDefault = new ElectricityConsumption(
        123,
        currentDate,
        0,
        'AAAAAAA',
        'EXTERNAL_GREEN_POWER',
        currentDate,
        currentDate,
        0,
        0,
        0,
        'ACTUAL',
        'AAAAAAA',
        currentDate,
        'AAAAAAA',
        currentDate,
      );
    });

    describe('Service methods', () => {
      it('should find an element', async () => {
        const returnedFromService = {
          dataRecordTime: dayjs(currentDate).format(DATE_TIME_FORMAT),
          periodStart: dayjs(currentDate).format(DATE_TIME_FORMAT),
          periodEnd: dayjs(currentDate).format(DATE_TIME_FORMAT),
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

      it('should create a ElectricityConsumption', async () => {
        const returnedFromService = {
          id: 123,
          dataRecordTime: dayjs(currentDate).format(DATE_TIME_FORMAT),
          periodStart: dayjs(currentDate).format(DATE_TIME_FORMAT),
          periodEnd: dayjs(currentDate).format(DATE_TIME_FORMAT),
          createdDate: dayjs(currentDate).format(DATE_TIME_FORMAT),
          lastModifiedDate: dayjs(currentDate).format(DATE_TIME_FORMAT),
          ...elemDefault,
        };
        const expected = {
          dataRecordTime: currentDate,
          periodStart: currentDate,
          periodEnd: currentDate,
          createdDate: currentDate,
          lastModifiedDate: currentDate,
          ...returnedFromService,
        };

        axiosStub.post.mockResolvedValue({ data: returnedFromService });
        return service.create({}).then(res => {
          expect(res).toMatchObject(expected);
        });
      });

      it('should not create a ElectricityConsumption', async () => {
        axiosStub.post.mockRejectedValue(error);

        return service
          .create({})
          .then()
          .catch(err => {
            expect(err).toMatchObject(error);
          });
      });

      it('should update a ElectricityConsumption', async () => {
        const returnedFromService = {
          dataRecordTime: dayjs(currentDate).format(DATE_TIME_FORMAT),
          resultValue: 1,
          memo: 'BBBBBB',
          electricityType: 'BBBBBB',
          periodStart: dayjs(currentDate).format(DATE_TIME_FORMAT),
          periodEnd: dayjs(currentDate).format(DATE_TIME_FORMAT),
          previousReading: 1,
          currentReading: 1,
          consumptionKwh: 1,
          recordQuality: 'BBBBBB',
          createdBy: 'BBBBBB',
          createdDate: dayjs(currentDate).format(DATE_TIME_FORMAT),
          lastModifiedBy: 'BBBBBB',
          lastModifiedDate: dayjs(currentDate).format(DATE_TIME_FORMAT),
          ...elemDefault,
        };

        const expected = {
          dataRecordTime: currentDate,
          periodStart: currentDate,
          periodEnd: currentDate,
          createdDate: currentDate,
          lastModifiedDate: currentDate,
          ...returnedFromService,
        };
        axiosStub.put.mockResolvedValue({ data: returnedFromService });

        return service.update(expected).then(res => {
          expect(res).toMatchObject(expected);
        });
      });

      it('should not update a ElectricityConsumption', async () => {
        axiosStub.put.mockRejectedValue(error);

        return service
          .update({})
          .then()
          .catch(err => {
            expect(err).toMatchObject(error);
          });
      });

      it('should partial update a ElectricityConsumption', async () => {
        const patchObject = {
          dataRecordTime: dayjs(currentDate).format(DATE_TIME_FORMAT),
          memo: 'BBBBBB',
          electricityType: 'BBBBBB',
          periodEnd: dayjs(currentDate).format(DATE_TIME_FORMAT),
          previousReading: 1,
          consumptionKwh: 1,
          recordQuality: 'BBBBBB',
          lastModifiedBy: 'BBBBBB',
          ...new ElectricityConsumption(),
        };
        const returnedFromService = Object.assign(patchObject, elemDefault);

        const expected = {
          dataRecordTime: currentDate,
          periodStart: currentDate,
          periodEnd: currentDate,
          createdDate: currentDate,
          lastModifiedDate: currentDate,
          ...returnedFromService,
        };
        axiosStub.patch.mockResolvedValue({ data: returnedFromService });

        return service.partialUpdate(patchObject).then(res => {
          expect(res).toMatchObject(expected);
        });
      });

      it('should not partial update a ElectricityConsumption', async () => {
        axiosStub.patch.mockRejectedValue(error);

        return service
          .partialUpdate({})
          .then()
          .catch(err => {
            expect(err).toMatchObject(error);
          });
      });

      it('should return a list of ElectricityConsumption', async () => {
        const returnedFromService = {
          dataRecordTime: dayjs(currentDate).format(DATE_TIME_FORMAT),
          resultValue: 1,
          memo: 'BBBBBB',
          electricityType: 'BBBBBB',
          periodStart: dayjs(currentDate).format(DATE_TIME_FORMAT),
          periodEnd: dayjs(currentDate).format(DATE_TIME_FORMAT),
          previousReading: 1,
          currentReading: 1,
          consumptionKwh: 1,
          recordQuality: 'BBBBBB',
          createdBy: 'BBBBBB',
          createdDate: dayjs(currentDate).format(DATE_TIME_FORMAT),
          lastModifiedBy: 'BBBBBB',
          lastModifiedDate: dayjs(currentDate).format(DATE_TIME_FORMAT),
          ...elemDefault,
        };
        const expected = {
          dataRecordTime: currentDate,
          periodStart: currentDate,
          periodEnd: currentDate,
          createdDate: currentDate,
          lastModifiedDate: currentDate,
          ...returnedFromService,
        };
        axiosStub.get.mockResolvedValue([returnedFromService]);
        return service.retrieve({ sort: {}, page: 0, size: 10 }).then(res => {
          expect(res).toContainEqual(expected);
        });
      });

      it('should not return a list of ElectricityConsumption', async () => {
        axiosStub.get.mockRejectedValue(error);

        return service
          .retrieve()
          .then()
          .catch(err => {
            expect(err).toMatchObject(error);
          });
      });

      it('should delete a ElectricityConsumption', async () => {
        axiosStub.delete.mockResolvedValue({ ok: true });
        return service.delete(123).then(res => {
          expect(res.ok).toBeTruthy();
        });
      });

      it('should not delete a ElectricityConsumption', async () => {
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
