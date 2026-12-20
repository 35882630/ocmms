import { beforeEach, describe, expect, it, vi } from 'vitest';

import axios from 'axios';
import dayjs from 'dayjs';

import { DATE_FORMAT, DATE_TIME_FORMAT } from '@/shared/composables/date-format';
import { ProductionShiftSchedule } from '@/shared/model/production-shift-schedule.model';

import ProductionShiftScheduleService from './production-shift-schedule.service';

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
  describe('ProductionShiftSchedule Service', () => {
    let service: ProductionShiftScheduleService;
    let elemDefault;
    let currentDate: Date;

    beforeEach(() => {
      service = new ProductionShiftScheduleService();
      currentDate = new Date();
      elemDefault = new ProductionShiftSchedule(
        123,
        'AAAAAAA',
        currentDate,
        currentDate,
        currentDate,
        0,
        'PLANNED',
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
          plannedStart: dayjs(currentDate).format(DATE_TIME_FORMAT),
          plannedEnd: dayjs(currentDate).format(DATE_TIME_FORMAT),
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

      it('should create a ProductionShiftSchedule', async () => {
        const returnedFromService = {
          id: 123,
          workDate: dayjs(currentDate).format(DATE_FORMAT),
          plannedStart: dayjs(currentDate).format(DATE_TIME_FORMAT),
          plannedEnd: dayjs(currentDate).format(DATE_TIME_FORMAT),
          createdDate: dayjs(currentDate).format(DATE_TIME_FORMAT),
          lastModifiedDate: dayjs(currentDate).format(DATE_TIME_FORMAT),
          ...elemDefault,
        };
        const expected = {
          workDate: currentDate,
          plannedStart: currentDate,
          plannedEnd: currentDate,
          createdDate: currentDate,
          lastModifiedDate: currentDate,
          ...returnedFromService,
        };

        axiosStub.post.mockResolvedValue({ data: returnedFromService });
        return service.create({}).then(res => {
          expect(res).toMatchObject(expected);
        });
      });

      it('should not create a ProductionShiftSchedule', async () => {
        axiosStub.post.mockRejectedValue(error);

        return service
          .create({})
          .then()
          .catch(err => {
            expect(err).toMatchObject(error);
          });
      });

      it('should update a ProductionShiftSchedule', async () => {
        const returnedFromService = {
          scheduleCode: 'BBBBBB',
          workDate: dayjs(currentDate).format(DATE_FORMAT),
          plannedStart: dayjs(currentDate).format(DATE_TIME_FORMAT),
          plannedEnd: dayjs(currentDate).format(DATE_TIME_FORMAT),
          plannedQuantity: 1,
          status: 'BBBBBB',
          memo: 'BBBBBB',
          createdBy: 'BBBBBB',
          createdDate: dayjs(currentDate).format(DATE_TIME_FORMAT),
          lastModifiedBy: 'BBBBBB',
          lastModifiedDate: dayjs(currentDate).format(DATE_TIME_FORMAT),
          ...elemDefault,
        };

        const expected = {
          workDate: currentDate,
          plannedStart: currentDate,
          plannedEnd: currentDate,
          createdDate: currentDate,
          lastModifiedDate: currentDate,
          ...returnedFromService,
        };
        axiosStub.put.mockResolvedValue({ data: returnedFromService });

        return service.update(expected).then(res => {
          expect(res).toMatchObject(expected);
        });
      });

      it('should not update a ProductionShiftSchedule', async () => {
        axiosStub.put.mockRejectedValue(error);

        return service
          .update({})
          .then()
          .catch(err => {
            expect(err).toMatchObject(error);
          });
      });

      it('should partial update a ProductionShiftSchedule', async () => {
        const patchObject = {
          scheduleCode: 'BBBBBB',
          workDate: dayjs(currentDate).format(DATE_FORMAT),
          plannedEnd: dayjs(currentDate).format(DATE_TIME_FORMAT),
          memo: 'BBBBBB',
          createdBy: 'BBBBBB',
          lastModifiedDate: dayjs(currentDate).format(DATE_TIME_FORMAT),
          ...new ProductionShiftSchedule(),
        };
        const returnedFromService = Object.assign(patchObject, elemDefault);

        const expected = {
          workDate: currentDate,
          plannedStart: currentDate,
          plannedEnd: currentDate,
          createdDate: currentDate,
          lastModifiedDate: currentDate,
          ...returnedFromService,
        };
        axiosStub.patch.mockResolvedValue({ data: returnedFromService });

        return service.partialUpdate(patchObject).then(res => {
          expect(res).toMatchObject(expected);
        });
      });

      it('should not partial update a ProductionShiftSchedule', async () => {
        axiosStub.patch.mockRejectedValue(error);

        return service
          .partialUpdate({})
          .then()
          .catch(err => {
            expect(err).toMatchObject(error);
          });
      });

      it('should return a list of ProductionShiftSchedule', async () => {
        const returnedFromService = {
          scheduleCode: 'BBBBBB',
          workDate: dayjs(currentDate).format(DATE_FORMAT),
          plannedStart: dayjs(currentDate).format(DATE_TIME_FORMAT),
          plannedEnd: dayjs(currentDate).format(DATE_TIME_FORMAT),
          plannedQuantity: 1,
          status: 'BBBBBB',
          memo: 'BBBBBB',
          createdBy: 'BBBBBB',
          createdDate: dayjs(currentDate).format(DATE_TIME_FORMAT),
          lastModifiedBy: 'BBBBBB',
          lastModifiedDate: dayjs(currentDate).format(DATE_TIME_FORMAT),
          ...elemDefault,
        };
        const expected = {
          workDate: currentDate,
          plannedStart: currentDate,
          plannedEnd: currentDate,
          createdDate: currentDate,
          lastModifiedDate: currentDate,
          ...returnedFromService,
        };
        axiosStub.get.mockResolvedValue([returnedFromService]);
        return service.retrieve({ sort: {}, page: 0, size: 10 }).then(res => {
          expect(res).toContainEqual(expected);
        });
      });

      it('should not return a list of ProductionShiftSchedule', async () => {
        axiosStub.get.mockRejectedValue(error);

        return service
          .retrieve()
          .then()
          .catch(err => {
            expect(err).toMatchObject(error);
          });
      });

      it('should delete a ProductionShiftSchedule', async () => {
        axiosStub.delete.mockResolvedValue({ ok: true });
        return service.delete(123).then(res => {
          expect(res.ok).toBeTruthy();
        });
      });

      it('should not delete a ProductionShiftSchedule', async () => {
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
