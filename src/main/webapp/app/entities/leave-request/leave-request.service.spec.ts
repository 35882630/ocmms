import { beforeEach, describe, expect, it, vi } from 'vitest';

import axios from 'axios';
import dayjs from 'dayjs';

import { DATE_FORMAT, DATE_TIME_FORMAT } from '@/shared/composables/date-format';
import { LeaveRequest } from '@/shared/model/leave-request.model';

import LeaveRequestService from './leave-request.service';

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
  describe('LeaveRequest Service', () => {
    let service: LeaveRequestService;
    let elemDefault;
    let currentDate: Date;

    beforeEach(() => {
      service = new LeaveRequestService();
      currentDate = new Date();
      elemDefault = new LeaveRequest(
        123,
        'AAAAAAA',
        'ANNUALLEAVE',
        currentDate,
        currentDate,
        currentDate,
        currentDate,
        0,
        'AAAAAAA',
        'AAAAAAA',
        'DRAFT',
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
          approveDateTime: dayjs(currentDate).format(DATE_TIME_FORMAT),
          requestDate: dayjs(currentDate).format(DATE_FORMAT),
          submittedAt: dayjs(currentDate).format(DATE_TIME_FORMAT),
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

      it('should create a LeaveRequest', async () => {
        const returnedFromService = {
          id: 123,
          startDateTime: dayjs(currentDate).format(DATE_TIME_FORMAT),
          endDateTime: dayjs(currentDate).format(DATE_TIME_FORMAT),
          approveDateTime: dayjs(currentDate).format(DATE_TIME_FORMAT),
          requestDate: dayjs(currentDate).format(DATE_FORMAT),
          submittedAt: dayjs(currentDate).format(DATE_TIME_FORMAT),
          createdDate: dayjs(currentDate).format(DATE_TIME_FORMAT),
          lastModifiedDate: dayjs(currentDate).format(DATE_TIME_FORMAT),
          ...elemDefault,
        };
        const expected = {
          startDateTime: currentDate,
          endDateTime: currentDate,
          approveDateTime: currentDate,
          requestDate: currentDate,
          submittedAt: currentDate,
          createdDate: currentDate,
          lastModifiedDate: currentDate,
          ...returnedFromService,
        };

        axiosStub.post.mockResolvedValue({ data: returnedFromService });
        return service.create({}).then(res => {
          expect(res).toMatchObject(expected);
        });
      });

      it('should not create a LeaveRequest', async () => {
        axiosStub.post.mockRejectedValue(error);

        return service
          .create({})
          .then()
          .catch(err => {
            expect(err).toMatchObject(error);
          });
      });

      it('should update a LeaveRequest', async () => {
        const returnedFromService = {
          requestCode: 'BBBBBB',
          leaveType: 'BBBBBB',
          startDateTime: dayjs(currentDate).format(DATE_TIME_FORMAT),
          endDateTime: dayjs(currentDate).format(DATE_TIME_FORMAT),
          approveDateTime: dayjs(currentDate).format(DATE_TIME_FORMAT),
          requestDate: dayjs(currentDate).format(DATE_FORMAT),
          durationHours: 1,
          description: 'BBBBBB',
          attachments: 'BBBBBB',
          status: 'BBBBBB',
          submittedAt: dayjs(currentDate).format(DATE_TIME_FORMAT),
          decisionComment: 'BBBBBB',
          createdBy: 'BBBBBB',
          createdDate: dayjs(currentDate).format(DATE_TIME_FORMAT),
          lastModifiedBy: 'BBBBBB',
          lastModifiedDate: dayjs(currentDate).format(DATE_TIME_FORMAT),
          ...elemDefault,
        };

        const expected = {
          startDateTime: currentDate,
          endDateTime: currentDate,
          approveDateTime: currentDate,
          requestDate: currentDate,
          submittedAt: currentDate,
          createdDate: currentDate,
          lastModifiedDate: currentDate,
          ...returnedFromService,
        };
        axiosStub.put.mockResolvedValue({ data: returnedFromService });

        return service.update(expected).then(res => {
          expect(res).toMatchObject(expected);
        });
      });

      it('should not update a LeaveRequest', async () => {
        axiosStub.put.mockRejectedValue(error);

        return service
          .update({})
          .then()
          .catch(err => {
            expect(err).toMatchObject(error);
          });
      });

      it('should partial update a LeaveRequest', async () => {
        const patchObject = {
          leaveType: 'BBBBBB',
          startDateTime: dayjs(currentDate).format(DATE_TIME_FORMAT),
          endDateTime: dayjs(currentDate).format(DATE_TIME_FORMAT),
          approveDateTime: dayjs(currentDate).format(DATE_TIME_FORMAT),
          durationHours: 1,
          attachments: 'BBBBBB',
          status: 'BBBBBB',
          submittedAt: dayjs(currentDate).format(DATE_TIME_FORMAT),
          createdBy: 'BBBBBB',
          createdDate: dayjs(currentDate).format(DATE_TIME_FORMAT),
          lastModifiedBy: 'BBBBBB',
          lastModifiedDate: dayjs(currentDate).format(DATE_TIME_FORMAT),
          ...new LeaveRequest(),
        };
        const returnedFromService = Object.assign(patchObject, elemDefault);

        const expected = {
          startDateTime: currentDate,
          endDateTime: currentDate,
          approveDateTime: currentDate,
          requestDate: currentDate,
          submittedAt: currentDate,
          createdDate: currentDate,
          lastModifiedDate: currentDate,
          ...returnedFromService,
        };
        axiosStub.patch.mockResolvedValue({ data: returnedFromService });

        return service.partialUpdate(patchObject).then(res => {
          expect(res).toMatchObject(expected);
        });
      });

      it('should not partial update a LeaveRequest', async () => {
        axiosStub.patch.mockRejectedValue(error);

        return service
          .partialUpdate({})
          .then()
          .catch(err => {
            expect(err).toMatchObject(error);
          });
      });

      it('should return a list of LeaveRequest', async () => {
        const returnedFromService = {
          requestCode: 'BBBBBB',
          leaveType: 'BBBBBB',
          startDateTime: dayjs(currentDate).format(DATE_TIME_FORMAT),
          endDateTime: dayjs(currentDate).format(DATE_TIME_FORMAT),
          approveDateTime: dayjs(currentDate).format(DATE_TIME_FORMAT),
          requestDate: dayjs(currentDate).format(DATE_FORMAT),
          durationHours: 1,
          description: 'BBBBBB',
          attachments: 'BBBBBB',
          status: 'BBBBBB',
          submittedAt: dayjs(currentDate).format(DATE_TIME_FORMAT),
          decisionComment: 'BBBBBB',
          createdBy: 'BBBBBB',
          createdDate: dayjs(currentDate).format(DATE_TIME_FORMAT),
          lastModifiedBy: 'BBBBBB',
          lastModifiedDate: dayjs(currentDate).format(DATE_TIME_FORMAT),
          ...elemDefault,
        };
        const expected = {
          startDateTime: currentDate,
          endDateTime: currentDate,
          approveDateTime: currentDate,
          requestDate: currentDate,
          submittedAt: currentDate,
          createdDate: currentDate,
          lastModifiedDate: currentDate,
          ...returnedFromService,
        };
        axiosStub.get.mockResolvedValue([returnedFromService]);
        return service.retrieve({ sort: {}, page: 0, size: 10 }).then(res => {
          expect(res).toContainEqual(expected);
        });
      });

      it('should not return a list of LeaveRequest', async () => {
        axiosStub.get.mockRejectedValue(error);

        return service
          .retrieve()
          .then()
          .catch(err => {
            expect(err).toMatchObject(error);
          });
      });

      it('should delete a LeaveRequest', async () => {
        axiosStub.delete.mockResolvedValue({ ok: true });
        return service.delete(123).then(res => {
          expect(res.ok).toBeTruthy();
        });
      });

      it('should not delete a LeaveRequest', async () => {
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
