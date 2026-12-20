import { beforeEach, describe, expect, it, vi } from 'vitest';

import axios from 'axios';
import dayjs from 'dayjs';

import { DATE_FORMAT, DATE_TIME_FORMAT } from '@/shared/composables/date-format';
import { OvertimeRegister } from '@/shared/model/overtime-register.model';

import OvertimeRegisterService from './overtime-register.service';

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
  describe('OvertimeRegister Service', () => {
    let service: OvertimeRegisterService;
    let elemDefault;
    let currentDate: Date;

    beforeEach(() => {
      service = new OvertimeRegisterService();
      currentDate = new Date();
      elemDefault = new OvertimeRegister(
        123,
        'AAAAAAA',
        currentDate,
        currentDate,
        'AAAAAAA',
        0,
        0,
        0,
        'TIMEANDAHALF',
        'PLAN',
        'COMPENSATORYLEAVE',
        'DRAFT',
        currentDate,
        currentDate,
        currentDate,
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
          startDateTime: dayjs(currentDate).format(DATE_TIME_FORMAT),
          endDateTime: dayjs(currentDate).format(DATE_TIME_FORMAT),
          submittedAt: dayjs(currentDate).format(DATE_TIME_FORMAT),
          requestDate: dayjs(currentDate).format(DATE_FORMAT),
          requestApproveDate: dayjs(currentDate).format(DATE_FORMAT),
          confirmApproveDate: dayjs(currentDate).format(DATE_FORMAT),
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

      it('should create a OvertimeRegister', async () => {
        const returnedFromService = {
          id: 123,
          startDateTime: dayjs(currentDate).format(DATE_TIME_FORMAT),
          endDateTime: dayjs(currentDate).format(DATE_TIME_FORMAT),
          submittedAt: dayjs(currentDate).format(DATE_TIME_FORMAT),
          requestDate: dayjs(currentDate).format(DATE_FORMAT),
          requestApproveDate: dayjs(currentDate).format(DATE_FORMAT),
          confirmApproveDate: dayjs(currentDate).format(DATE_FORMAT),
          createdDate: dayjs(currentDate).format(DATE_TIME_FORMAT),
          lastModifiedDate: dayjs(currentDate).format(DATE_TIME_FORMAT),
          ...elemDefault,
        };
        const expected = {
          startDateTime: currentDate,
          endDateTime: currentDate,
          submittedAt: currentDate,
          requestDate: currentDate,
          requestApproveDate: currentDate,
          confirmApproveDate: currentDate,
          createdDate: currentDate,
          lastModifiedDate: currentDate,
          ...returnedFromService,
        };

        axiosStub.post.mockResolvedValue({ data: returnedFromService });
        return service.create({}).then(res => {
          expect(res).toMatchObject(expected);
        });
      });

      it('should not create a OvertimeRegister', async () => {
        axiosStub.post.mockRejectedValue(error);

        return service
          .create({})
          .then()
          .catch(err => {
            expect(err).toMatchObject(error);
          });
      });

      it('should update a OvertimeRegister', async () => {
        const returnedFromService = {
          requestCode: 'BBBBBB',
          startDateTime: dayjs(currentDate).format(DATE_TIME_FORMAT),
          endDateTime: dayjs(currentDate).format(DATE_TIME_FORMAT),
          description: 'BBBBBB',
          overtimeHours: 1,
          approvedHours: 1,
          confirmedHours: 1,
          payroll: 'BBBBBB',
          overtimeType: 'BBBBBB',
          compensationType: 'BBBBBB',
          status: 'BBBBBB',
          submittedAt: dayjs(currentDate).format(DATE_TIME_FORMAT),
          requestDate: dayjs(currentDate).format(DATE_FORMAT),
          requestApproveDate: dayjs(currentDate).format(DATE_FORMAT),
          confirmApproveDate: dayjs(currentDate).format(DATE_FORMAT),
          memo: 'BBBBBB',
          createdBy: 'BBBBBB',
          createdDate: dayjs(currentDate).format(DATE_TIME_FORMAT),
          lastModifiedBy: 'BBBBBB',
          lastModifiedDate: dayjs(currentDate).format(DATE_TIME_FORMAT),
          ...elemDefault,
        };

        const expected = {
          startDateTime: currentDate,
          endDateTime: currentDate,
          submittedAt: currentDate,
          requestDate: currentDate,
          requestApproveDate: currentDate,
          confirmApproveDate: currentDate,
          createdDate: currentDate,
          lastModifiedDate: currentDate,
          ...returnedFromService,
        };
        axiosStub.put.mockResolvedValue({ data: returnedFromService });

        return service.update(expected).then(res => {
          expect(res).toMatchObject(expected);
        });
      });

      it('should not update a OvertimeRegister', async () => {
        axiosStub.put.mockRejectedValue(error);

        return service
          .update({})
          .then()
          .catch(err => {
            expect(err).toMatchObject(error);
          });
      });

      it('should partial update a OvertimeRegister', async () => {
        const patchObject = {
          endDateTime: dayjs(currentDate).format(DATE_TIME_FORMAT),
          description: 'BBBBBB',
          approvedHours: 1,
          confirmedHours: 1,
          payroll: 'BBBBBB',
          overtimeType: 'BBBBBB',
          submittedAt: dayjs(currentDate).format(DATE_TIME_FORMAT),
          requestDate: dayjs(currentDate).format(DATE_FORMAT),
          requestApproveDate: dayjs(currentDate).format(DATE_FORMAT),
          confirmApproveDate: dayjs(currentDate).format(DATE_FORMAT),
          createdDate: dayjs(currentDate).format(DATE_TIME_FORMAT),
          lastModifiedBy: 'BBBBBB',
          ...new OvertimeRegister(),
        };
        const returnedFromService = Object.assign(patchObject, elemDefault);

        const expected = {
          startDateTime: currentDate,
          endDateTime: currentDate,
          submittedAt: currentDate,
          requestDate: currentDate,
          requestApproveDate: currentDate,
          confirmApproveDate: currentDate,
          createdDate: currentDate,
          lastModifiedDate: currentDate,
          ...returnedFromService,
        };
        axiosStub.patch.mockResolvedValue({ data: returnedFromService });

        return service.partialUpdate(patchObject).then(res => {
          expect(res).toMatchObject(expected);
        });
      });

      it('should not partial update a OvertimeRegister', async () => {
        axiosStub.patch.mockRejectedValue(error);

        return service
          .partialUpdate({})
          .then()
          .catch(err => {
            expect(err).toMatchObject(error);
          });
      });

      it('should return a list of OvertimeRegister', async () => {
        const returnedFromService = {
          requestCode: 'BBBBBB',
          startDateTime: dayjs(currentDate).format(DATE_TIME_FORMAT),
          endDateTime: dayjs(currentDate).format(DATE_TIME_FORMAT),
          description: 'BBBBBB',
          overtimeHours: 1,
          approvedHours: 1,
          confirmedHours: 1,
          payroll: 'BBBBBB',
          overtimeType: 'BBBBBB',
          compensationType: 'BBBBBB',
          status: 'BBBBBB',
          submittedAt: dayjs(currentDate).format(DATE_TIME_FORMAT),
          requestDate: dayjs(currentDate).format(DATE_FORMAT),
          requestApproveDate: dayjs(currentDate).format(DATE_FORMAT),
          confirmApproveDate: dayjs(currentDate).format(DATE_FORMAT),
          memo: 'BBBBBB',
          createdBy: 'BBBBBB',
          createdDate: dayjs(currentDate).format(DATE_TIME_FORMAT),
          lastModifiedBy: 'BBBBBB',
          lastModifiedDate: dayjs(currentDate).format(DATE_TIME_FORMAT),
          ...elemDefault,
        };
        const expected = {
          startDateTime: currentDate,
          endDateTime: currentDate,
          submittedAt: currentDate,
          requestDate: currentDate,
          requestApproveDate: currentDate,
          confirmApproveDate: currentDate,
          createdDate: currentDate,
          lastModifiedDate: currentDate,
          ...returnedFromService,
        };
        axiosStub.get.mockResolvedValue([returnedFromService]);
        return service.retrieve({ sort: {}, page: 0, size: 10 }).then(res => {
          expect(res).toContainEqual(expected);
        });
      });

      it('should not return a list of OvertimeRegister', async () => {
        axiosStub.get.mockRejectedValue(error);

        return service
          .retrieve()
          .then()
          .catch(err => {
            expect(err).toMatchObject(error);
          });
      });

      it('should delete a OvertimeRegister', async () => {
        axiosStub.delete.mockResolvedValue({ ok: true });
        return service.delete(123).then(res => {
          expect(res.ok).toBeTruthy();
        });
      });

      it('should not delete a OvertimeRegister', async () => {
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
