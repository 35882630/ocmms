import { beforeEach, describe, expect, it, vi } from 'vitest';

import axios from 'axios';
import dayjs from 'dayjs';

import { DATE_FORMAT, DATE_TIME_FORMAT } from '@/shared/composables/date-format';
import { UtilityMeter } from '@/shared/model/utility-meter.model';

import UtilityMeterService from './utility-meter.service';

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
  describe('UtilityMeter Service', () => {
    let service: UtilityMeterService;
    let elemDefault;
    let currentDate: Date;

    beforeEach(() => {
      service = new UtilityMeterService();
      currentDate = new Date();
      elemDefault = new UtilityMeter(
        123,
        'AAAAAAA',
        'AAAAAAA',
        'ELECTRICITY',
        'AAAAAAA',
        'CUMULATIVE',
        0,
        currentDate,
        false,
        currentDate,
        'AAAAAAA',
        currentDate,
        'AAAAAAA',
        currentDate,
      );
    });

    describe('Service methods', () => {
      it('should find an element', async () => {
        const returnedFromService = {
          installationDate: dayjs(currentDate).format(DATE_FORMAT),
          lastReadingAt: dayjs(currentDate).format(DATE_TIME_FORMAT),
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

      it('should create a UtilityMeter', async () => {
        const returnedFromService = {
          id: 123,
          installationDate: dayjs(currentDate).format(DATE_FORMAT),
          lastReadingAt: dayjs(currentDate).format(DATE_TIME_FORMAT),
          createdDate: dayjs(currentDate).format(DATE_TIME_FORMAT),
          lastModifiedDate: dayjs(currentDate).format(DATE_TIME_FORMAT),
          ...elemDefault,
        };
        const expected = {
          installationDate: currentDate,
          lastReadingAt: currentDate,
          createdDate: currentDate,
          lastModifiedDate: currentDate,
          ...returnedFromService,
        };

        axiosStub.post.mockResolvedValue({ data: returnedFromService });
        return service.create({}).then(res => {
          expect(res).toMatchObject(expected);
        });
      });

      it('should not create a UtilityMeter', async () => {
        axiosStub.post.mockRejectedValue(error);

        return service
          .create({})
          .then()
          .catch(err => {
            expect(err).toMatchObject(error);
          });
      });

      it('should update a UtilityMeter', async () => {
        const returnedFromService = {
          meterCode: 'BBBBBB',
          name: 'BBBBBB',
          utilityType: 'BBBBBB',
          serialNumber: 'BBBBBB',
          readingMode: 'BBBBBB',
          multiplier: 1,
          installationDate: dayjs(currentDate).format(DATE_FORMAT),
          active: true,
          lastReadingAt: dayjs(currentDate).format(DATE_TIME_FORMAT),
          createdBy: 'BBBBBB',
          createdDate: dayjs(currentDate).format(DATE_TIME_FORMAT),
          lastModifiedBy: 'BBBBBB',
          lastModifiedDate: dayjs(currentDate).format(DATE_TIME_FORMAT),
          ...elemDefault,
        };

        const expected = {
          installationDate: currentDate,
          lastReadingAt: currentDate,
          createdDate: currentDate,
          lastModifiedDate: currentDate,
          ...returnedFromService,
        };
        axiosStub.put.mockResolvedValue({ data: returnedFromService });

        return service.update(expected).then(res => {
          expect(res).toMatchObject(expected);
        });
      });

      it('should not update a UtilityMeter', async () => {
        axiosStub.put.mockRejectedValue(error);

        return service
          .update({})
          .then()
          .catch(err => {
            expect(err).toMatchObject(error);
          });
      });

      it('should partial update a UtilityMeter', async () => {
        const patchObject = {
          meterCode: 'BBBBBB',
          name: 'BBBBBB',
          utilityType: 'BBBBBB',
          readingMode: 'BBBBBB',
          installationDate: dayjs(currentDate).format(DATE_FORMAT),
          lastReadingAt: dayjs(currentDate).format(DATE_TIME_FORMAT),
          createdDate: dayjs(currentDate).format(DATE_TIME_FORMAT),
          ...new UtilityMeter(),
        };
        const returnedFromService = Object.assign(patchObject, elemDefault);

        const expected = {
          installationDate: currentDate,
          lastReadingAt: currentDate,
          createdDate: currentDate,
          lastModifiedDate: currentDate,
          ...returnedFromService,
        };
        axiosStub.patch.mockResolvedValue({ data: returnedFromService });

        return service.partialUpdate(patchObject).then(res => {
          expect(res).toMatchObject(expected);
        });
      });

      it('should not partial update a UtilityMeter', async () => {
        axiosStub.patch.mockRejectedValue(error);

        return service
          .partialUpdate({})
          .then()
          .catch(err => {
            expect(err).toMatchObject(error);
          });
      });

      it('should return a list of UtilityMeter', async () => {
        const returnedFromService = {
          meterCode: 'BBBBBB',
          name: 'BBBBBB',
          utilityType: 'BBBBBB',
          serialNumber: 'BBBBBB',
          readingMode: 'BBBBBB',
          multiplier: 1,
          installationDate: dayjs(currentDate).format(DATE_FORMAT),
          active: true,
          lastReadingAt: dayjs(currentDate).format(DATE_TIME_FORMAT),
          createdBy: 'BBBBBB',
          createdDate: dayjs(currentDate).format(DATE_TIME_FORMAT),
          lastModifiedBy: 'BBBBBB',
          lastModifiedDate: dayjs(currentDate).format(DATE_TIME_FORMAT),
          ...elemDefault,
        };
        const expected = {
          installationDate: currentDate,
          lastReadingAt: currentDate,
          createdDate: currentDate,
          lastModifiedDate: currentDate,
          ...returnedFromService,
        };
        axiosStub.get.mockResolvedValue([returnedFromService]);
        return service.retrieve({ sort: {}, page: 0, size: 10 }).then(res => {
          expect(res).toContainEqual(expected);
        });
      });

      it('should not return a list of UtilityMeter', async () => {
        axiosStub.get.mockRejectedValue(error);

        return service
          .retrieve()
          .then()
          .catch(err => {
            expect(err).toMatchObject(error);
          });
      });

      it('should delete a UtilityMeter', async () => {
        axiosStub.delete.mockResolvedValue({ ok: true });
        return service.delete(123).then(res => {
          expect(res.ok).toBeTruthy();
        });
      });

      it('should not delete a UtilityMeter', async () => {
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
