import { beforeEach, describe, expect, it, vi } from 'vitest';

import axios from 'axios';
import dayjs from 'dayjs';

import { DATE_TIME_FORMAT } from '@/shared/composables/date-format';
import { SolarInverterRealtimeData } from '@/shared/model/solar-inverter-realtime-data.model';

import SolarInverterRealtimeDataService from './solar-inverter-realtime-data.service';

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
  describe('SolarInverterRealtimeData Service', () => {
    let service: SolarInverterRealtimeDataService;
    let elemDefault;
    let currentDate: Date;

    beforeEach(() => {
      service = new SolarInverterRealtimeDataService();
      currentDate = new Date();
      elemDefault = new SolarInverterRealtimeData(
        123,
        currentDate,
        currentDate,
        0,
        0,
        0,
        0,
        0,
        0,
        0,
        0,
        0,
        0,
        0,
        0,
        0,
        'RUNNING',
        'ONLINE',
        'AAAAAAA',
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
          sampledAt: dayjs(currentDate).format(DATE_TIME_FORMAT),
          receivedAt: dayjs(currentDate).format(DATE_TIME_FORMAT),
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

      it('should create a SolarInverterRealtimeData', async () => {
        const returnedFromService = {
          id: 123,
          sampledAt: dayjs(currentDate).format(DATE_TIME_FORMAT),
          receivedAt: dayjs(currentDate).format(DATE_TIME_FORMAT),
          createdDate: dayjs(currentDate).format(DATE_TIME_FORMAT),
          lastModifiedDate: dayjs(currentDate).format(DATE_TIME_FORMAT),
          ...elemDefault,
        };
        const expected = {
          sampledAt: currentDate,
          receivedAt: currentDate,
          createdDate: currentDate,
          lastModifiedDate: currentDate,
          ...returnedFromService,
        };

        axiosStub.post.mockResolvedValue({ data: returnedFromService });
        return service.create({}).then(res => {
          expect(res).toMatchObject(expected);
        });
      });

      it('should not create a SolarInverterRealtimeData', async () => {
        axiosStub.post.mockRejectedValue(error);

        return service
          .create({})
          .then()
          .catch(err => {
            expect(err).toMatchObject(error);
          });
      });

      it('should update a SolarInverterRealtimeData', async () => {
        const returnedFromService = {
          sampledAt: dayjs(currentDate).format(DATE_TIME_FORMAT),
          receivedAt: dayjs(currentDate).format(DATE_TIME_FORMAT),
          dcPowerKw: 1,
          acPowerKw: 1,
          dailyEnergyKwh: 1,
          totalEnergyKwh: 1,
          irradianceWm2: 1,
          moduleTemperatureC: 1,
          ambientTemperatureC: 1,
          gridVoltageV: 1,
          gridFrequencyHz: 1,
          powerFactor: 1,
          conversionEfficiencyPct: 1,
          performanceRatioPct: 1,
          installedDcCapacityKwSnapshot: 1,
          operationState: 'BBBBBB',
          communicationStatus: 'BBBBBB',
          faultCode: 'BBBBBB',
          dataQuality: 'BBBBBB',
          createdBy: 'BBBBBB',
          createdDate: dayjs(currentDate).format(DATE_TIME_FORMAT),
          lastModifiedBy: 'BBBBBB',
          lastModifiedDate: dayjs(currentDate).format(DATE_TIME_FORMAT),
          ...elemDefault,
        };

        const expected = {
          sampledAt: currentDate,
          receivedAt: currentDate,
          createdDate: currentDate,
          lastModifiedDate: currentDate,
          ...returnedFromService,
        };
        axiosStub.put.mockResolvedValue({ data: returnedFromService });

        return service.update(expected).then(res => {
          expect(res).toMatchObject(expected);
        });
      });

      it('should not update a SolarInverterRealtimeData', async () => {
        axiosStub.put.mockRejectedValue(error);

        return service
          .update({})
          .then()
          .catch(err => {
            expect(err).toMatchObject(error);
          });
      });

      it('should partial update a SolarInverterRealtimeData', async () => {
        const patchObject = {
          receivedAt: dayjs(currentDate).format(DATE_TIME_FORMAT),
          dailyEnergyKwh: 1,
          ambientTemperatureC: 1,
          gridVoltageV: 1,
          gridFrequencyHz: 1,
          performanceRatioPct: 1,
          faultCode: 'BBBBBB',
          dataQuality: 'BBBBBB',
          ...new SolarInverterRealtimeData(),
        };
        const returnedFromService = Object.assign(patchObject, elemDefault);

        const expected = {
          sampledAt: currentDate,
          receivedAt: currentDate,
          createdDate: currentDate,
          lastModifiedDate: currentDate,
          ...returnedFromService,
        };
        axiosStub.patch.mockResolvedValue({ data: returnedFromService });

        return service.partialUpdate(patchObject).then(res => {
          expect(res).toMatchObject(expected);
        });
      });

      it('should not partial update a SolarInverterRealtimeData', async () => {
        axiosStub.patch.mockRejectedValue(error);

        return service
          .partialUpdate({})
          .then()
          .catch(err => {
            expect(err).toMatchObject(error);
          });
      });

      it('should return a list of SolarInverterRealtimeData', async () => {
        const returnedFromService = {
          sampledAt: dayjs(currentDate).format(DATE_TIME_FORMAT),
          receivedAt: dayjs(currentDate).format(DATE_TIME_FORMAT),
          dcPowerKw: 1,
          acPowerKw: 1,
          dailyEnergyKwh: 1,
          totalEnergyKwh: 1,
          irradianceWm2: 1,
          moduleTemperatureC: 1,
          ambientTemperatureC: 1,
          gridVoltageV: 1,
          gridFrequencyHz: 1,
          powerFactor: 1,
          conversionEfficiencyPct: 1,
          performanceRatioPct: 1,
          installedDcCapacityKwSnapshot: 1,
          operationState: 'BBBBBB',
          communicationStatus: 'BBBBBB',
          faultCode: 'BBBBBB',
          dataQuality: 'BBBBBB',
          createdBy: 'BBBBBB',
          createdDate: dayjs(currentDate).format(DATE_TIME_FORMAT),
          lastModifiedBy: 'BBBBBB',
          lastModifiedDate: dayjs(currentDate).format(DATE_TIME_FORMAT),
          ...elemDefault,
        };
        const expected = {
          sampledAt: currentDate,
          receivedAt: currentDate,
          createdDate: currentDate,
          lastModifiedDate: currentDate,
          ...returnedFromService,
        };
        axiosStub.get.mockResolvedValue([returnedFromService]);
        return service.retrieve({ sort: {}, page: 0, size: 10 }).then(res => {
          expect(res).toContainEqual(expected);
        });
      });

      it('should not return a list of SolarInverterRealtimeData', async () => {
        axiosStub.get.mockRejectedValue(error);

        return service
          .retrieve()
          .then()
          .catch(err => {
            expect(err).toMatchObject(error);
          });
      });

      it('should delete a SolarInverterRealtimeData', async () => {
        axiosStub.delete.mockResolvedValue({ ok: true });
        return service.delete(123).then(res => {
          expect(res.ok).toBeTruthy();
        });
      });

      it('should not delete a SolarInverterRealtimeData', async () => {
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
