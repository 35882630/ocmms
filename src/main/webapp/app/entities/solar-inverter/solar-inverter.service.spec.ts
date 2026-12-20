import { beforeEach, describe, expect, it, vi } from 'vitest';

import axios from 'axios';
import dayjs from 'dayjs';

import { DATE_FORMAT, DATE_TIME_FORMAT } from '@/shared/composables/date-format';
import { SolarInverter } from '@/shared/model/solar-inverter.model';

import SolarInverterService from './solar-inverter.service';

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
  describe('SolarInverter Service', () => {
    let service: SolarInverterService;
    let elemDefault;
    let currentDate: Date;

    beforeEach(() => {
      service = new SolarInverterService();
      currentDate = new Date();
      elemDefault = new SolarInverter(
        123,
        'AAAAAAA',
        'AAAAAAA',
        'AAAAAAA',
        'AAAAAAA',
        0,
        0,
        0,
        0,
        currentDate,
        'ONLINE',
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
          commissionedAt: dayjs(currentDate).format(DATE_FORMAT),
          lastCommunicationAt: dayjs(currentDate).format(DATE_TIME_FORMAT),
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

      it('should create a SolarInverter', async () => {
        const returnedFromService = {
          id: 123,
          commissionedAt: dayjs(currentDate).format(DATE_FORMAT),
          lastCommunicationAt: dayjs(currentDate).format(DATE_TIME_FORMAT),
          createdDate: dayjs(currentDate).format(DATE_TIME_FORMAT),
          lastModifiedDate: dayjs(currentDate).format(DATE_TIME_FORMAT),
          ...elemDefault,
        };
        const expected = {
          commissionedAt: currentDate,
          lastCommunicationAt: currentDate,
          createdDate: currentDate,
          lastModifiedDate: currentDate,
          ...returnedFromService,
        };

        axiosStub.post.mockResolvedValue({ data: returnedFromService });
        return service.create({}).then(res => {
          expect(res).toMatchObject(expected);
        });
      });

      it('should not create a SolarInverter', async () => {
        axiosStub.post.mockRejectedValue(error);

        return service
          .create({})
          .then()
          .catch(err => {
            expect(err).toMatchObject(error);
          });
      });

      it('should update a SolarInverter', async () => {
        const returnedFromService = {
          inverterCode: 'BBBBBB',
          serialNumber: 'BBBBBB',
          manufacturer: 'BBBBBB',
          model: 'BBBBBB',
          ratedAcPowerKw: 1,
          maxDcInputPowerKw: 1,
          ratedEfficiencyPct: 1,
          mpptCount: 1,
          commissionedAt: dayjs(currentDate).format(DATE_FORMAT),
          status: 'BBBBBB',
          lastCommunicationAt: dayjs(currentDate).format(DATE_TIME_FORMAT),
          createdBy: 'BBBBBB',
          createdDate: dayjs(currentDate).format(DATE_TIME_FORMAT),
          lastModifiedBy: 'BBBBBB',
          lastModifiedDate: dayjs(currentDate).format(DATE_TIME_FORMAT),
          ...elemDefault,
        };

        const expected = {
          commissionedAt: currentDate,
          lastCommunicationAt: currentDate,
          createdDate: currentDate,
          lastModifiedDate: currentDate,
          ...returnedFromService,
        };
        axiosStub.put.mockResolvedValue({ data: returnedFromService });

        return service.update(expected).then(res => {
          expect(res).toMatchObject(expected);
        });
      });

      it('should not update a SolarInverter', async () => {
        axiosStub.put.mockRejectedValue(error);

        return service
          .update({})
          .then()
          .catch(err => {
            expect(err).toMatchObject(error);
          });
      });

      it('should partial update a SolarInverter', async () => {
        const patchObject = {
          serialNumber: 'BBBBBB',
          manufacturer: 'BBBBBB',
          model: 'BBBBBB',
          ratedAcPowerKw: 1,
          maxDcInputPowerKw: 1,
          ratedEfficiencyPct: 1,
          mpptCount: 1,
          commissionedAt: dayjs(currentDate).format(DATE_FORMAT),
          createdDate: dayjs(currentDate).format(DATE_TIME_FORMAT),
          lastModifiedBy: 'BBBBBB',
          ...new SolarInverter(),
        };
        const returnedFromService = Object.assign(patchObject, elemDefault);

        const expected = {
          commissionedAt: currentDate,
          lastCommunicationAt: currentDate,
          createdDate: currentDate,
          lastModifiedDate: currentDate,
          ...returnedFromService,
        };
        axiosStub.patch.mockResolvedValue({ data: returnedFromService });

        return service.partialUpdate(patchObject).then(res => {
          expect(res).toMatchObject(expected);
        });
      });

      it('should not partial update a SolarInverter', async () => {
        axiosStub.patch.mockRejectedValue(error);

        return service
          .partialUpdate({})
          .then()
          .catch(err => {
            expect(err).toMatchObject(error);
          });
      });

      it('should return a list of SolarInverter', async () => {
        const returnedFromService = {
          inverterCode: 'BBBBBB',
          serialNumber: 'BBBBBB',
          manufacturer: 'BBBBBB',
          model: 'BBBBBB',
          ratedAcPowerKw: 1,
          maxDcInputPowerKw: 1,
          ratedEfficiencyPct: 1,
          mpptCount: 1,
          commissionedAt: dayjs(currentDate).format(DATE_FORMAT),
          status: 'BBBBBB',
          lastCommunicationAt: dayjs(currentDate).format(DATE_TIME_FORMAT),
          createdBy: 'BBBBBB',
          createdDate: dayjs(currentDate).format(DATE_TIME_FORMAT),
          lastModifiedBy: 'BBBBBB',
          lastModifiedDate: dayjs(currentDate).format(DATE_TIME_FORMAT),
          ...elemDefault,
        };
        const expected = {
          commissionedAt: currentDate,
          lastCommunicationAt: currentDate,
          createdDate: currentDate,
          lastModifiedDate: currentDate,
          ...returnedFromService,
        };
        axiosStub.get.mockResolvedValue([returnedFromService]);
        return service.retrieve({ sort: {}, page: 0, size: 10 }).then(res => {
          expect(res).toContainEqual(expected);
        });
      });

      it('should not return a list of SolarInverter', async () => {
        axiosStub.get.mockRejectedValue(error);

        return service
          .retrieve()
          .then()
          .catch(err => {
            expect(err).toMatchObject(error);
          });
      });

      it('should delete a SolarInverter', async () => {
        axiosStub.delete.mockResolvedValue({ ok: true });
        return service.delete(123).then(res => {
          expect(res.ok).toBeTruthy();
        });
      });

      it('should not delete a SolarInverter', async () => {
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
