import { beforeEach, describe, expect, it, vi } from 'vitest';

import axios from 'axios';
import dayjs from 'dayjs';

import { DATE_TIME_FORMAT } from '@/shared/composables/date-format';
import { MaintenanceExecution } from '@/shared/model/maintenance-execution.model';

import MaintenanceExecutionService from './maintenance-execution.service';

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
  describe('MaintenanceExecution Service', () => {
    let service: MaintenanceExecutionService;
    let elemDefault;
    let currentDate: Date;

    beforeEach(() => {
      service = new MaintenanceExecutionService();
      currentDate = new Date();
      elemDefault = new MaintenanceExecution(
        123,
        'AAAAAAA',
        'NOT_STARTED',
        'PASS',
        currentDate,
        currentDate,
        'AAAAAAA',
        'AAAAAAA',
        0,
        0,
        0,
        false,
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
          actualStart: dayjs(currentDate).format(DATE_TIME_FORMAT),
          actualFinish: dayjs(currentDate).format(DATE_TIME_FORMAT),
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

      it('should create a MaintenanceExecution', async () => {
        const returnedFromService = {
          id: 123,
          actualStart: dayjs(currentDate).format(DATE_TIME_FORMAT),
          actualFinish: dayjs(currentDate).format(DATE_TIME_FORMAT),
          createdDate: dayjs(currentDate).format(DATE_TIME_FORMAT),
          lastModifiedDate: dayjs(currentDate).format(DATE_TIME_FORMAT),
          ...elemDefault,
        };
        const expected = {
          actualStart: currentDate,
          actualFinish: currentDate,
          createdDate: currentDate,
          lastModifiedDate: currentDate,
          ...returnedFromService,
        };

        axiosStub.post.mockResolvedValue({ data: returnedFromService });
        return service.create({}).then(res => {
          expect(res).toMatchObject(expected);
        });
      });

      it('should not create a MaintenanceExecution', async () => {
        axiosStub.post.mockRejectedValue(error);

        return service
          .create({})
          .then()
          .catch(err => {
            expect(err).toMatchObject(error);
          });
      });

      it('should update a MaintenanceExecution', async () => {
        const returnedFromService = {
          executionCode: 'BBBBBB',
          status: 'BBBBBB',
          result: 'BBBBBB',
          actualStart: dayjs(currentDate).format(DATE_TIME_FORMAT),
          actualFinish: dayjs(currentDate).format(DATE_TIME_FORMAT),
          findings: 'BBBBBB',
          workPerformed: 'BBBBBB',
          downtimeMinutes: 1,
          laborHours: 1,
          totalCost: 1,
          followUpRequired: true,
          followUpDescription: 'BBBBBB',
          signoffNotes: 'BBBBBB',
          createdBy: 'BBBBBB',
          createdDate: dayjs(currentDate).format(DATE_TIME_FORMAT),
          lastModifiedBy: 'BBBBBB',
          lastModifiedDate: dayjs(currentDate).format(DATE_TIME_FORMAT),
          ...elemDefault,
        };

        const expected = {
          actualStart: currentDate,
          actualFinish: currentDate,
          createdDate: currentDate,
          lastModifiedDate: currentDate,
          ...returnedFromService,
        };
        axiosStub.put.mockResolvedValue({ data: returnedFromService });

        return service.update(expected).then(res => {
          expect(res).toMatchObject(expected);
        });
      });

      it('should not update a MaintenanceExecution', async () => {
        axiosStub.put.mockRejectedValue(error);

        return service
          .update({})
          .then()
          .catch(err => {
            expect(err).toMatchObject(error);
          });
      });

      it('should partial update a MaintenanceExecution', async () => {
        const patchObject = {
          executionCode: 'BBBBBB',
          result: 'BBBBBB',
          workPerformed: 'BBBBBB',
          downtimeMinutes: 1,
          followUpRequired: true,
          signoffNotes: 'BBBBBB',
          createdBy: 'BBBBBB',
          createdDate: dayjs(currentDate).format(DATE_TIME_FORMAT),
          lastModifiedBy: 'BBBBBB',
          lastModifiedDate: dayjs(currentDate).format(DATE_TIME_FORMAT),
          ...new MaintenanceExecution(),
        };
        const returnedFromService = Object.assign(patchObject, elemDefault);

        const expected = {
          actualStart: currentDate,
          actualFinish: currentDate,
          createdDate: currentDate,
          lastModifiedDate: currentDate,
          ...returnedFromService,
        };
        axiosStub.patch.mockResolvedValue({ data: returnedFromService });

        return service.partialUpdate(patchObject).then(res => {
          expect(res).toMatchObject(expected);
        });
      });

      it('should not partial update a MaintenanceExecution', async () => {
        axiosStub.patch.mockRejectedValue(error);

        return service
          .partialUpdate({})
          .then()
          .catch(err => {
            expect(err).toMatchObject(error);
          });
      });

      it('should return a list of MaintenanceExecution', async () => {
        const returnedFromService = {
          executionCode: 'BBBBBB',
          status: 'BBBBBB',
          result: 'BBBBBB',
          actualStart: dayjs(currentDate).format(DATE_TIME_FORMAT),
          actualFinish: dayjs(currentDate).format(DATE_TIME_FORMAT),
          findings: 'BBBBBB',
          workPerformed: 'BBBBBB',
          downtimeMinutes: 1,
          laborHours: 1,
          totalCost: 1,
          followUpRequired: true,
          followUpDescription: 'BBBBBB',
          signoffNotes: 'BBBBBB',
          createdBy: 'BBBBBB',
          createdDate: dayjs(currentDate).format(DATE_TIME_FORMAT),
          lastModifiedBy: 'BBBBBB',
          lastModifiedDate: dayjs(currentDate).format(DATE_TIME_FORMAT),
          ...elemDefault,
        };
        const expected = {
          actualStart: currentDate,
          actualFinish: currentDate,
          createdDate: currentDate,
          lastModifiedDate: currentDate,
          ...returnedFromService,
        };
        axiosStub.get.mockResolvedValue([returnedFromService]);
        return service.retrieve().then(res => {
          expect(res).toContainEqual(expected);
        });
      });

      it('should not return a list of MaintenanceExecution', async () => {
        axiosStub.get.mockRejectedValue(error);

        return service
          .retrieve()
          .then()
          .catch(err => {
            expect(err).toMatchObject(error);
          });
      });

      it('should delete a MaintenanceExecution', async () => {
        axiosStub.delete.mockResolvedValue({ ok: true });
        return service.delete(123).then(res => {
          expect(res.ok).toBeTruthy();
        });
      });

      it('should not delete a MaintenanceExecution', async () => {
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
