import { beforeEach, describe, expect, it, vi } from 'vitest';

import axios from 'axios';
import dayjs from 'dayjs';

import { DATE_FORMAT, DATE_TIME_FORMAT } from '@/shared/composables/date-format';
import { AttendanceRecord } from '@/shared/model/attendance-record.model';

import AttendanceRecordService from './attendance-record.service';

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
  describe('AttendanceRecord Service', () => {
    let service: AttendanceRecordService;
    let elemDefault;
    let currentDate: Date;

    beforeEach(() => {
      service = new AttendanceRecordService();
      currentDate = new Date();
      elemDefault = new AttendanceRecord(
        123,
        'AAAAAAA',
        currentDate,
        currentDate,
        currentDate,
        0,
        0,
        0,
        0,
        0,
        'PRESENT',
        'RFID',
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
          workDate: dayjs(currentDate).format(DATE_FORMAT),
          checkInAt: dayjs(currentDate).format(DATE_TIME_FORMAT),
          checkOutAt: dayjs(currentDate).format(DATE_TIME_FORMAT),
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

      it('should create a AttendanceRecord', async () => {
        const returnedFromService = {
          id: 123,
          workDate: dayjs(currentDate).format(DATE_FORMAT),
          checkInAt: dayjs(currentDate).format(DATE_TIME_FORMAT),
          checkOutAt: dayjs(currentDate).format(DATE_TIME_FORMAT),
          createdDate: dayjs(currentDate).format(DATE_TIME_FORMAT),
          lastModifiedDate: dayjs(currentDate).format(DATE_TIME_FORMAT),
          ...elemDefault,
        };
        const expected = {
          workDate: currentDate,
          checkInAt: currentDate,
          checkOutAt: currentDate,
          createdDate: currentDate,
          lastModifiedDate: currentDate,
          ...returnedFromService,
        };

        axiosStub.post.mockResolvedValue({ data: returnedFromService });
        return service.create({}).then(res => {
          expect(res).toMatchObject(expected);
        });
      });

      it('should not create a AttendanceRecord', async () => {
        axiosStub.post.mockRejectedValue(error);

        return service
          .create({})
          .then()
          .catch(err => {
            expect(err).toMatchObject(error);
          });
      });

      it('should update a AttendanceRecord', async () => {
        const returnedFromService = {
          recordCode: 'BBBBBB',
          workDate: dayjs(currentDate).format(DATE_FORMAT),
          checkInAt: dayjs(currentDate).format(DATE_TIME_FORMAT),
          checkOutAt: dayjs(currentDate).format(DATE_TIME_FORMAT),
          breakMinutes: 1,
          workedMinutes: 1,
          overtimeMinutes: 1,
          lateMinutes: 1,
          earlyLeaveMinutes: 1,
          status: 'BBBBBB',
          source: 'BBBBBB',
          correctionReason: 'BBBBBB',
          createdBy: 'BBBBBB',
          createdDate: dayjs(currentDate).format(DATE_TIME_FORMAT),
          lastModifiedBy: 'BBBBBB',
          lastModifiedDate: dayjs(currentDate).format(DATE_TIME_FORMAT),
          ...elemDefault,
        };

        const expected = {
          workDate: currentDate,
          checkInAt: currentDate,
          checkOutAt: currentDate,
          createdDate: currentDate,
          lastModifiedDate: currentDate,
          ...returnedFromService,
        };
        axiosStub.put.mockResolvedValue({ data: returnedFromService });

        return service.update(expected).then(res => {
          expect(res).toMatchObject(expected);
        });
      });

      it('should not update a AttendanceRecord', async () => {
        axiosStub.put.mockRejectedValue(error);

        return service
          .update({})
          .then()
          .catch(err => {
            expect(err).toMatchObject(error);
          });
      });

      it('should partial update a AttendanceRecord', async () => {
        const patchObject = {
          checkInAt: dayjs(currentDate).format(DATE_TIME_FORMAT),
          overtimeMinutes: 1,
          earlyLeaveMinutes: 1,
          correctionReason: 'BBBBBB',
          createdBy: 'BBBBBB',
          createdDate: dayjs(currentDate).format(DATE_TIME_FORMAT),
          lastModifiedDate: dayjs(currentDate).format(DATE_TIME_FORMAT),
          ...new AttendanceRecord(),
        };
        const returnedFromService = Object.assign(patchObject, elemDefault);

        const expected = {
          workDate: currentDate,
          checkInAt: currentDate,
          checkOutAt: currentDate,
          createdDate: currentDate,
          lastModifiedDate: currentDate,
          ...returnedFromService,
        };
        axiosStub.patch.mockResolvedValue({ data: returnedFromService });

        return service.partialUpdate(patchObject).then(res => {
          expect(res).toMatchObject(expected);
        });
      });

      it('should not partial update a AttendanceRecord', async () => {
        axiosStub.patch.mockRejectedValue(error);

        return service
          .partialUpdate({})
          .then()
          .catch(err => {
            expect(err).toMatchObject(error);
          });
      });

      it('should return a list of AttendanceRecord', async () => {
        const returnedFromService = {
          recordCode: 'BBBBBB',
          workDate: dayjs(currentDate).format(DATE_FORMAT),
          checkInAt: dayjs(currentDate).format(DATE_TIME_FORMAT),
          checkOutAt: dayjs(currentDate).format(DATE_TIME_FORMAT),
          breakMinutes: 1,
          workedMinutes: 1,
          overtimeMinutes: 1,
          lateMinutes: 1,
          earlyLeaveMinutes: 1,
          status: 'BBBBBB',
          source: 'BBBBBB',
          correctionReason: 'BBBBBB',
          createdBy: 'BBBBBB',
          createdDate: dayjs(currentDate).format(DATE_TIME_FORMAT),
          lastModifiedBy: 'BBBBBB',
          lastModifiedDate: dayjs(currentDate).format(DATE_TIME_FORMAT),
          ...elemDefault,
        };
        const expected = {
          workDate: currentDate,
          checkInAt: currentDate,
          checkOutAt: currentDate,
          createdDate: currentDate,
          lastModifiedDate: currentDate,
          ...returnedFromService,
        };
        axiosStub.get.mockResolvedValue([returnedFromService]);
        return service.retrieve({ sort: {}, page: 0, size: 10 }).then(res => {
          expect(res).toContainEqual(expected);
        });
      });

      it('should not return a list of AttendanceRecord', async () => {
        axiosStub.get.mockRejectedValue(error);

        return service
          .retrieve()
          .then()
          .catch(err => {
            expect(err).toMatchObject(error);
          });
      });

      it('should delete a AttendanceRecord', async () => {
        axiosStub.delete.mockResolvedValue({ ok: true });
        return service.delete(123).then(res => {
          expect(res.ok).toBeTruthy();
        });
      });

      it('should not delete a AttendanceRecord', async () => {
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
