import { beforeEach, describe, expect, it, vi } from 'vitest';

import axios from 'axios';
import dayjs from 'dayjs';

import { DATE_FORMAT, DATE_TIME_FORMAT } from '@/shared/composables/date-format';
import { WorkHourSummary } from '@/shared/model/work-hour-summary.model';

import WorkHourSummaryService from './work-hour-summary.service';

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
  describe('WorkHourSummary Service', () => {
    let service: WorkHourSummaryService;
    let elemDefault;
    let currentDate: Date;

    beforeEach(() => {
      service = new WorkHourSummaryService();
      currentDate = new Date();
      elemDefault = new WorkHourSummary(
        123,
        'DAY',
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
          periodStart: dayjs(currentDate).format(DATE_FORMAT),
          periodEnd: dayjs(currentDate).format(DATE_FORMAT),
          calculatedAt: dayjs(currentDate).format(DATE_TIME_FORMAT),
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

      it('should create a WorkHourSummary', async () => {
        const returnedFromService = {
          id: 123,
          periodStart: dayjs(currentDate).format(DATE_FORMAT),
          periodEnd: dayjs(currentDate).format(DATE_FORMAT),
          calculatedAt: dayjs(currentDate).format(DATE_TIME_FORMAT),
          createdDate: dayjs(currentDate).format(DATE_TIME_FORMAT),
          lastModifiedDate: dayjs(currentDate).format(DATE_TIME_FORMAT),
          ...elemDefault,
        };
        const expected = {
          periodStart: currentDate,
          periodEnd: currentDate,
          calculatedAt: currentDate,
          createdDate: currentDate,
          lastModifiedDate: currentDate,
          ...returnedFromService,
        };

        axiosStub.post.mockResolvedValue({ data: returnedFromService });
        return service.create({}).then(res => {
          expect(res).toMatchObject(expected);
        });
      });

      it('should not create a WorkHourSummary', async () => {
        axiosStub.post.mockRejectedValue(error);

        return service
          .create({})
          .then()
          .catch(err => {
            expect(err).toMatchObject(error);
          });
      });

      it('should update a WorkHourSummary', async () => {
        const returnedFromService = {
          periodType: 'BBBBBB',
          periodStart: dayjs(currentDate).format(DATE_FORMAT),
          periodEnd: dayjs(currentDate).format(DATE_FORMAT),
          scheduledHours: 1,
          actualHours: 1,
          regularHours: 1,
          overtimeHours: 1,
          approvedOvertimeHours: 1,
          leaveHours: 1,
          absenceHours: 1,
          lateCount: 1,
          calculatedAt: dayjs(currentDate).format(DATE_TIME_FORMAT),
          createdBy: 'BBBBBB',
          createdDate: dayjs(currentDate).format(DATE_TIME_FORMAT),
          lastModifiedBy: 'BBBBBB',
          lastModifiedDate: dayjs(currentDate).format(DATE_TIME_FORMAT),
          ...elemDefault,
        };

        const expected = {
          periodStart: currentDate,
          periodEnd: currentDate,
          calculatedAt: currentDate,
          createdDate: currentDate,
          lastModifiedDate: currentDate,
          ...returnedFromService,
        };
        axiosStub.put.mockResolvedValue({ data: returnedFromService });

        return service.update(expected).then(res => {
          expect(res).toMatchObject(expected);
        });
      });

      it('should not update a WorkHourSummary', async () => {
        axiosStub.put.mockRejectedValue(error);

        return service
          .update({})
          .then()
          .catch(err => {
            expect(err).toMatchObject(error);
          });
      });

      it('should partial update a WorkHourSummary', async () => {
        const patchObject = {
          periodStart: dayjs(currentDate).format(DATE_FORMAT),
          regularHours: 1,
          overtimeHours: 1,
          approvedOvertimeHours: 1,
          absenceHours: 1,
          lateCount: 1,
          createdBy: 'BBBBBB',
          createdDate: dayjs(currentDate).format(DATE_TIME_FORMAT),
          lastModifiedDate: dayjs(currentDate).format(DATE_TIME_FORMAT),
          ...new WorkHourSummary(),
        };
        const returnedFromService = Object.assign(patchObject, elemDefault);

        const expected = {
          periodStart: currentDate,
          periodEnd: currentDate,
          calculatedAt: currentDate,
          createdDate: currentDate,
          lastModifiedDate: currentDate,
          ...returnedFromService,
        };
        axiosStub.patch.mockResolvedValue({ data: returnedFromService });

        return service.partialUpdate(patchObject).then(res => {
          expect(res).toMatchObject(expected);
        });
      });

      it('should not partial update a WorkHourSummary', async () => {
        axiosStub.patch.mockRejectedValue(error);

        return service
          .partialUpdate({})
          .then()
          .catch(err => {
            expect(err).toMatchObject(error);
          });
      });

      it('should return a list of WorkHourSummary', async () => {
        const returnedFromService = {
          periodType: 'BBBBBB',
          periodStart: dayjs(currentDate).format(DATE_FORMAT),
          periodEnd: dayjs(currentDate).format(DATE_FORMAT),
          scheduledHours: 1,
          actualHours: 1,
          regularHours: 1,
          overtimeHours: 1,
          approvedOvertimeHours: 1,
          leaveHours: 1,
          absenceHours: 1,
          lateCount: 1,
          calculatedAt: dayjs(currentDate).format(DATE_TIME_FORMAT),
          createdBy: 'BBBBBB',
          createdDate: dayjs(currentDate).format(DATE_TIME_FORMAT),
          lastModifiedBy: 'BBBBBB',
          lastModifiedDate: dayjs(currentDate).format(DATE_TIME_FORMAT),
          ...elemDefault,
        };
        const expected = {
          periodStart: currentDate,
          periodEnd: currentDate,
          calculatedAt: currentDate,
          createdDate: currentDate,
          lastModifiedDate: currentDate,
          ...returnedFromService,
        };
        axiosStub.get.mockResolvedValue([returnedFromService]);
        return service.retrieve({ sort: {}, page: 0, size: 10 }).then(res => {
          expect(res).toContainEqual(expected);
        });
      });

      it('should not return a list of WorkHourSummary', async () => {
        axiosStub.get.mockRejectedValue(error);

        return service
          .retrieve()
          .then()
          .catch(err => {
            expect(err).toMatchObject(error);
          });
      });

      it('should delete a WorkHourSummary', async () => {
        axiosStub.delete.mockResolvedValue({ ok: true });
        return service.delete(123).then(res => {
          expect(res.ok).toBeTruthy();
        });
      });

      it('should not delete a WorkHourSummary', async () => {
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
