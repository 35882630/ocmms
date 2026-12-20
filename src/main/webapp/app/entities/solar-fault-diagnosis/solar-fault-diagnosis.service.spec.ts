import { beforeEach, describe, expect, it, vi } from 'vitest';

import axios from 'axios';
import dayjs from 'dayjs';

import { DATE_TIME_FORMAT } from '@/shared/composables/date-format';
import { SolarFaultDiagnosis } from '@/shared/model/solar-fault-diagnosis.model';

import SolarFaultDiagnosisService from './solar-fault-diagnosis.service';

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
  describe('SolarFaultDiagnosis Service', () => {
    let service: SolarFaultDiagnosisService;
    let elemDefault;
    let currentDate: Date;

    beforeEach(() => {
      service = new SolarFaultDiagnosisService();
      currentDate = new Date();
      elemDefault = new SolarFaultDiagnosis(
        123,
        'LOW_OUTPUT',
        'INFO',
        'OPEN',
        currentDate,
        currentDate,
        currentDate,
        0,
        0,
        0,
        0,
        0,
        0,
        'AAAAAAA',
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
          detectedAt: dayjs(currentDate).format(DATE_TIME_FORMAT),
          lastDetectedAt: dayjs(currentDate).format(DATE_TIME_FORMAT),
          resolvedAt: dayjs(currentDate).format(DATE_TIME_FORMAT),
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

      it('should create a SolarFaultDiagnosis', async () => {
        const returnedFromService = {
          id: 123,
          detectedAt: dayjs(currentDate).format(DATE_TIME_FORMAT),
          lastDetectedAt: dayjs(currentDate).format(DATE_TIME_FORMAT),
          resolvedAt: dayjs(currentDate).format(DATE_TIME_FORMAT),
          createdDate: dayjs(currentDate).format(DATE_TIME_FORMAT),
          lastModifiedDate: dayjs(currentDate).format(DATE_TIME_FORMAT),
          ...elemDefault,
        };
        const expected = {
          detectedAt: currentDate,
          lastDetectedAt: currentDate,
          resolvedAt: currentDate,
          createdDate: currentDate,
          lastModifiedDate: currentDate,
          ...returnedFromService,
        };

        axiosStub.post.mockResolvedValue({ data: returnedFromService });
        return service.create({}).then(res => {
          expect(res).toMatchObject(expected);
        });
      });

      it('should not create a SolarFaultDiagnosis', async () => {
        axiosStub.post.mockRejectedValue(error);

        return service
          .create({})
          .then()
          .catch(err => {
            expect(err).toMatchObject(error);
          });
      });

      it('should update a SolarFaultDiagnosis', async () => {
        const returnedFromService = {
          diagnosisType: 'BBBBBB',
          severity: 'BBBBBB',
          status: 'BBBBBB',
          detectedAt: dayjs(currentDate).format(DATE_TIME_FORMAT),
          lastDetectedAt: dayjs(currentDate).format(DATE_TIME_FORMAT),
          resolvedAt: dayjs(currentDate).format(DATE_TIME_FORMAT),
          expectedPowerKw: 1,
          measuredPowerKw: 1,
          deviationPct: 1,
          baselinePerformanceRatioPct: 1,
          observedPerformanceRatioPct: 1,
          confidencePct: 1,
          summary: 'BBBBBB',
          recommendation: 'BBBBBB',
          evidence: 'BBBBBB',
          createdBy: 'BBBBBB',
          createdDate: dayjs(currentDate).format(DATE_TIME_FORMAT),
          lastModifiedBy: 'BBBBBB',
          lastModifiedDate: dayjs(currentDate).format(DATE_TIME_FORMAT),
          ...elemDefault,
        };

        const expected = {
          detectedAt: currentDate,
          lastDetectedAt: currentDate,
          resolvedAt: currentDate,
          createdDate: currentDate,
          lastModifiedDate: currentDate,
          ...returnedFromService,
        };
        axiosStub.put.mockResolvedValue({ data: returnedFromService });

        return service.update(expected).then(res => {
          expect(res).toMatchObject(expected);
        });
      });

      it('should not update a SolarFaultDiagnosis', async () => {
        axiosStub.put.mockRejectedValue(error);

        return service
          .update({})
          .then()
          .catch(err => {
            expect(err).toMatchObject(error);
          });
      });

      it('should partial update a SolarFaultDiagnosis', async () => {
        const patchObject = {
          severity: 'BBBBBB',
          expectedPowerKw: 1,
          deviationPct: 1,
          confidencePct: 1,
          evidence: 'BBBBBB',
          createdBy: 'BBBBBB',
          createdDate: dayjs(currentDate).format(DATE_TIME_FORMAT),
          ...new SolarFaultDiagnosis(),
        };
        const returnedFromService = Object.assign(patchObject, elemDefault);

        const expected = {
          detectedAt: currentDate,
          lastDetectedAt: currentDate,
          resolvedAt: currentDate,
          createdDate: currentDate,
          lastModifiedDate: currentDate,
          ...returnedFromService,
        };
        axiosStub.patch.mockResolvedValue({ data: returnedFromService });

        return service.partialUpdate(patchObject).then(res => {
          expect(res).toMatchObject(expected);
        });
      });

      it('should not partial update a SolarFaultDiagnosis', async () => {
        axiosStub.patch.mockRejectedValue(error);

        return service
          .partialUpdate({})
          .then()
          .catch(err => {
            expect(err).toMatchObject(error);
          });
      });

      it('should return a list of SolarFaultDiagnosis', async () => {
        const returnedFromService = {
          diagnosisType: 'BBBBBB',
          severity: 'BBBBBB',
          status: 'BBBBBB',
          detectedAt: dayjs(currentDate).format(DATE_TIME_FORMAT),
          lastDetectedAt: dayjs(currentDate).format(DATE_TIME_FORMAT),
          resolvedAt: dayjs(currentDate).format(DATE_TIME_FORMAT),
          expectedPowerKw: 1,
          measuredPowerKw: 1,
          deviationPct: 1,
          baselinePerformanceRatioPct: 1,
          observedPerformanceRatioPct: 1,
          confidencePct: 1,
          summary: 'BBBBBB',
          recommendation: 'BBBBBB',
          evidence: 'BBBBBB',
          createdBy: 'BBBBBB',
          createdDate: dayjs(currentDate).format(DATE_TIME_FORMAT),
          lastModifiedBy: 'BBBBBB',
          lastModifiedDate: dayjs(currentDate).format(DATE_TIME_FORMAT),
          ...elemDefault,
        };
        const expected = {
          detectedAt: currentDate,
          lastDetectedAt: currentDate,
          resolvedAt: currentDate,
          createdDate: currentDate,
          lastModifiedDate: currentDate,
          ...returnedFromService,
        };
        axiosStub.get.mockResolvedValue([returnedFromService]);
        return service.retrieve({ sort: {}, page: 0, size: 10 }).then(res => {
          expect(res).toContainEqual(expected);
        });
      });

      it('should not return a list of SolarFaultDiagnosis', async () => {
        axiosStub.get.mockRejectedValue(error);

        return service
          .retrieve()
          .then()
          .catch(err => {
            expect(err).toMatchObject(error);
          });
      });

      it('should delete a SolarFaultDiagnosis', async () => {
        axiosStub.delete.mockResolvedValue({ ok: true });
        return service.delete(123).then(res => {
          expect(res.ok).toBeTruthy();
        });
      });

      it('should not delete a SolarFaultDiagnosis', async () => {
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
