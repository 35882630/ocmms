import { beforeEach, describe, expect, it, vi } from 'vitest';

import axios from 'axios';
import dayjs from 'dayjs';

import { DATE_TIME_FORMAT } from '@/shared/composables/date-format';
import { WaterIntensity } from '@/shared/model/water-intensity.model';

import WaterIntensityService from './water-intensity.service';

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
  describe('WaterIntensity Service', () => {
    let service: WaterIntensityService;
    let elemDefault;
    let currentDate: Date;

    beforeEach(() => {
      service = new WaterIntensityService();
      currentDate = new Date();
      elemDefault = new WaterIntensity(
        123,
        0,
        currentDate,
        'AAAAAAA',
        currentDate,
        currentDate,
        0,
        0,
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

      it('should create a WaterIntensity', async () => {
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

      it('should not create a WaterIntensity', async () => {
        axiosStub.post.mockRejectedValue(error);

        return service
          .create({})
          .then()
          .catch(err => {
            expect(err).toMatchObject(error);
          });
      });

      it('should update a WaterIntensity', async () => {
        const returnedFromService = {
          resultValue: 1,
          dataRecordTime: dayjs(currentDate).format(DATE_TIME_FORMAT),
          memo: 'BBBBBB',
          periodStart: dayjs(currentDate).format(DATE_TIME_FORMAT),
          periodEnd: dayjs(currentDate).format(DATE_TIME_FORMAT),
          consumptionM3: 1,
          productionQuantity: 1,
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

      it('should not update a WaterIntensity', async () => {
        axiosStub.put.mockRejectedValue(error);

        return service
          .update({})
          .then()
          .catch(err => {
            expect(err).toMatchObject(error);
          });
      });

      it('should partial update a WaterIntensity', async () => {
        const patchObject = {
          dataRecordTime: dayjs(currentDate).format(DATE_TIME_FORMAT),
          consumptionM3: 1,
          createdBy: 'BBBBBB',
          createdDate: dayjs(currentDate).format(DATE_TIME_FORMAT),
          lastModifiedDate: dayjs(currentDate).format(DATE_TIME_FORMAT),
          ...new WaterIntensity(),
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

      it('should not partial update a WaterIntensity', async () => {
        axiosStub.patch.mockRejectedValue(error);

        return service
          .partialUpdate({})
          .then()
          .catch(err => {
            expect(err).toMatchObject(error);
          });
      });

      it('should return a list of WaterIntensity', async () => {
        const returnedFromService = {
          resultValue: 1,
          dataRecordTime: dayjs(currentDate).format(DATE_TIME_FORMAT),
          memo: 'BBBBBB',
          periodStart: dayjs(currentDate).format(DATE_TIME_FORMAT),
          periodEnd: dayjs(currentDate).format(DATE_TIME_FORMAT),
          consumptionM3: 1,
          productionQuantity: 1,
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

      it('should not return a list of WaterIntensity', async () => {
        axiosStub.get.mockRejectedValue(error);

        return service
          .retrieve()
          .then()
          .catch(err => {
            expect(err).toMatchObject(error);
          });
      });

      it('should delete a WaterIntensity', async () => {
        axiosStub.delete.mockResolvedValue({ ok: true });
        return service.delete(123).then(res => {
          expect(res.ok).toBeTruthy();
        });
      });

      it('should not delete a WaterIntensity', async () => {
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
