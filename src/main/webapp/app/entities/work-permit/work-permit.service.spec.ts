import { beforeEach, describe, expect, it, vi } from 'vitest';

import axios from 'axios';
import dayjs from 'dayjs';

import { DATE_TIME_FORMAT } from '@/shared/composables/date-format';
import { WorkPermit } from '@/shared/model/work-permit.model';

import WorkPermitService from './work-permit.service';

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
  describe('WorkPermit Service', () => {
    let service: WorkPermitService;
    let elemDefault;
    let currentDate: Date;

    beforeEach(() => {
      service = new WorkPermitService();
      currentDate = new Date();
      elemDefault = new WorkPermit(
        123,
        'AAAAAAA',
        'AAAAAAA',
        'AAAAAAA',
        'AAAAAAA',
        'HOT_WORK',
        'DRAFT',
        currentDate,
        currentDate,
        currentDate,
        currentDate,
        currentDate,
        false,
        'AAAAAAA',
        currentDate,
        'AAAAAAA',
        currentDate,
      );
    });

    describe('Service methods', () => {
      it('should find an element', async () => {
        const returnedFromService = {
          plannedStart: dayjs(currentDate).format(DATE_TIME_FORMAT),
          plannedEnd: dayjs(currentDate).format(DATE_TIME_FORMAT),
          submittedAt: dayjs(currentDate).format(DATE_TIME_FORMAT),
          approvedAt: dayjs(currentDate).format(DATE_TIME_FORMAT),
          closedAt: dayjs(currentDate).format(DATE_TIME_FORMAT),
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

      it('should create a WorkPermit', async () => {
        const returnedFromService = {
          id: 123,
          plannedStart: dayjs(currentDate).format(DATE_TIME_FORMAT),
          plannedEnd: dayjs(currentDate).format(DATE_TIME_FORMAT),
          submittedAt: dayjs(currentDate).format(DATE_TIME_FORMAT),
          approvedAt: dayjs(currentDate).format(DATE_TIME_FORMAT),
          closedAt: dayjs(currentDate).format(DATE_TIME_FORMAT),
          createdDate: dayjs(currentDate).format(DATE_TIME_FORMAT),
          lastModifiedDate: dayjs(currentDate).format(DATE_TIME_FORMAT),
          ...elemDefault,
        };
        const expected = {
          plannedStart: currentDate,
          plannedEnd: currentDate,
          submittedAt: currentDate,
          approvedAt: currentDate,
          closedAt: currentDate,
          createdDate: currentDate,
          lastModifiedDate: currentDate,
          ...returnedFromService,
        };

        axiosStub.post.mockResolvedValue({ data: returnedFromService });
        return service.create({}).then(res => {
          expect(res).toMatchObject(expected);
        });
      });

      it('should not create a WorkPermit', async () => {
        axiosStub.post.mockRejectedValue(error);

        return service
          .create({})
          .then()
          .catch(err => {
            expect(err).toMatchObject(error);
          });
      });

      it('should update a WorkPermit', async () => {
        const returnedFromService = {
          permitNumber: 'BBBBBB',
          title: 'BBBBBB',
          workDescription: 'BBBBBB',
          worksite: 'BBBBBB',
          permitType: 'BBBBBB',
          status: 'BBBBBB',
          plannedStart: dayjs(currentDate).format(DATE_TIME_FORMAT),
          plannedEnd: dayjs(currentDate).format(DATE_TIME_FORMAT),
          submittedAt: dayjs(currentDate).format(DATE_TIME_FORMAT),
          approvedAt: dayjs(currentDate).format(DATE_TIME_FORMAT),
          closedAt: dayjs(currentDate).format(DATE_TIME_FORMAT),
          emergency: true,
          createdBy: 'BBBBBB',
          createdDate: dayjs(currentDate).format(DATE_TIME_FORMAT),
          lastModifiedBy: 'BBBBBB',
          lastModifiedDate: dayjs(currentDate).format(DATE_TIME_FORMAT),
          ...elemDefault,
        };

        const expected = {
          plannedStart: currentDate,
          plannedEnd: currentDate,
          submittedAt: currentDate,
          approvedAt: currentDate,
          closedAt: currentDate,
          createdDate: currentDate,
          lastModifiedDate: currentDate,
          ...returnedFromService,
        };
        axiosStub.put.mockResolvedValue({ data: returnedFromService });

        return service.update(expected).then(res => {
          expect(res).toMatchObject(expected);
        });
      });

      it('should not update a WorkPermit', async () => {
        axiosStub.put.mockRejectedValue(error);

        return service
          .update({})
          .then()
          .catch(err => {
            expect(err).toMatchObject(error);
          });
      });

      it('should partial update a WorkPermit', async () => {
        const patchObject = {
          title: 'BBBBBB',
          plannedStart: dayjs(currentDate).format(DATE_TIME_FORMAT),
          submittedAt: dayjs(currentDate).format(DATE_TIME_FORMAT),
          closedAt: dayjs(currentDate).format(DATE_TIME_FORMAT),
          createdBy: 'BBBBBB',
          createdDate: dayjs(currentDate).format(DATE_TIME_FORMAT),
          lastModifiedBy: 'BBBBBB',
          ...new WorkPermit(),
        };
        const returnedFromService = Object.assign(patchObject, elemDefault);

        const expected = {
          plannedStart: currentDate,
          plannedEnd: currentDate,
          submittedAt: currentDate,
          approvedAt: currentDate,
          closedAt: currentDate,
          createdDate: currentDate,
          lastModifiedDate: currentDate,
          ...returnedFromService,
        };
        axiosStub.patch.mockResolvedValue({ data: returnedFromService });

        return service.partialUpdate(patchObject).then(res => {
          expect(res).toMatchObject(expected);
        });
      });

      it('should not partial update a WorkPermit', async () => {
        axiosStub.patch.mockRejectedValue(error);

        return service
          .partialUpdate({})
          .then()
          .catch(err => {
            expect(err).toMatchObject(error);
          });
      });

      it('should return a list of WorkPermit', async () => {
        const returnedFromService = {
          permitNumber: 'BBBBBB',
          title: 'BBBBBB',
          workDescription: 'BBBBBB',
          worksite: 'BBBBBB',
          permitType: 'BBBBBB',
          status: 'BBBBBB',
          plannedStart: dayjs(currentDate).format(DATE_TIME_FORMAT),
          plannedEnd: dayjs(currentDate).format(DATE_TIME_FORMAT),
          submittedAt: dayjs(currentDate).format(DATE_TIME_FORMAT),
          approvedAt: dayjs(currentDate).format(DATE_TIME_FORMAT),
          closedAt: dayjs(currentDate).format(DATE_TIME_FORMAT),
          emergency: true,
          createdBy: 'BBBBBB',
          createdDate: dayjs(currentDate).format(DATE_TIME_FORMAT),
          lastModifiedBy: 'BBBBBB',
          lastModifiedDate: dayjs(currentDate).format(DATE_TIME_FORMAT),
          ...elemDefault,
        };
        const expected = {
          plannedStart: currentDate,
          plannedEnd: currentDate,
          submittedAt: currentDate,
          approvedAt: currentDate,
          closedAt: currentDate,
          createdDate: currentDate,
          lastModifiedDate: currentDate,
          ...returnedFromService,
        };
        axiosStub.get.mockResolvedValue([returnedFromService]);
        return service.retrieve({ sort: {}, page: 0, size: 10 }).then(res => {
          expect(res).toContainEqual(expected);
        });
      });

      it('should not return a list of WorkPermit', async () => {
        axiosStub.get.mockRejectedValue(error);

        return service
          .retrieve()
          .then()
          .catch(err => {
            expect(err).toMatchObject(error);
          });
      });

      it('should delete a WorkPermit', async () => {
        axiosStub.delete.mockResolvedValue({ ok: true });
        return service.delete(123).then(res => {
          expect(res.ok).toBeTruthy();
        });
      });

      it('should not delete a WorkPermit', async () => {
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
