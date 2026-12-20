import { beforeEach, describe, expect, it, vi } from 'vitest';

import axios from 'axios';
import dayjs from 'dayjs';

import { DATE_FORMAT, DATE_TIME_FORMAT } from '@/shared/composables/date-format';
import { ProjectSummary } from '@/shared/model/project-summary.model';

import ProjectSummaryService from './project-summary.service';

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
  describe('ProjectSummary Service', () => {
    let service: ProjectSummaryService;
    let elemDefault;
    let currentDate: Date;

    beforeEach(() => {
      service = new ProjectSummaryService();
      currentDate = new Date();
      elemDefault = new ProjectSummary(
        123,
        'AAAAAAA',
        'WEEKLY',
        currentDate,
        currentDate,
        'DRAFT',
        'AAAAAAA',
        'AAAAAAA',
        'AAAAAAA',
        'AAAAAAA',
        'AAAAAAA',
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
          reportedAt: dayjs(currentDate).format(DATE_TIME_FORMAT),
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

      it('should create a ProjectSummary', async () => {
        const returnedFromService = {
          id: 123,
          periodStart: dayjs(currentDate).format(DATE_FORMAT),
          periodEnd: dayjs(currentDate).format(DATE_FORMAT),
          reportedAt: dayjs(currentDate).format(DATE_TIME_FORMAT),
          createdDate: dayjs(currentDate).format(DATE_TIME_FORMAT),
          lastModifiedDate: dayjs(currentDate).format(DATE_TIME_FORMAT),
          ...elemDefault,
        };
        const expected = {
          periodStart: currentDate,
          periodEnd: currentDate,
          reportedAt: currentDate,
          createdDate: currentDate,
          lastModifiedDate: currentDate,
          ...returnedFromService,
        };

        axiosStub.post.mockResolvedValue({ data: returnedFromService });
        return service.create({}).then(res => {
          expect(res).toMatchObject(expected);
        });
      });

      it('should not create a ProjectSummary', async () => {
        axiosStub.post.mockRejectedValue(error);

        return service
          .create({})
          .then()
          .catch(err => {
            expect(err).toMatchObject(error);
          });
      });

      it('should update a ProjectSummary', async () => {
        const returnedFromService = {
          summaryCode: 'BBBBBB',
          summaryType: 'BBBBBB',
          periodStart: dayjs(currentDate).format(DATE_FORMAT),
          periodEnd: dayjs(currentDate).format(DATE_FORMAT),
          overallStatus: 'BBBBBB',
          executiveSummary: 'BBBBBB',
          completedMilestones: 'BBBBBB',
          risksAndIssues: 'BBBBBB',
          lessonsLearned: 'BBBBBB',
          nextSteps: 'BBBBBB',
          finalCost: 1,
          reportedAt: dayjs(currentDate).format(DATE_TIME_FORMAT),
          createdBy: 'BBBBBB',
          createdDate: dayjs(currentDate).format(DATE_TIME_FORMAT),
          lastModifiedBy: 'BBBBBB',
          lastModifiedDate: dayjs(currentDate).format(DATE_TIME_FORMAT),
          ...elemDefault,
        };

        const expected = {
          periodStart: currentDate,
          periodEnd: currentDate,
          reportedAt: currentDate,
          createdDate: currentDate,
          lastModifiedDate: currentDate,
          ...returnedFromService,
        };
        axiosStub.put.mockResolvedValue({ data: returnedFromService });

        return service.update(expected).then(res => {
          expect(res).toMatchObject(expected);
        });
      });

      it('should not update a ProjectSummary', async () => {
        axiosStub.put.mockRejectedValue(error);

        return service
          .update({})
          .then()
          .catch(err => {
            expect(err).toMatchObject(error);
          });
      });

      it('should partial update a ProjectSummary', async () => {
        const patchObject = {
          periodEnd: dayjs(currentDate).format(DATE_FORMAT),
          executiveSummary: 'BBBBBB',
          lessonsLearned: 'BBBBBB',
          nextSteps: 'BBBBBB',
          reportedAt: dayjs(currentDate).format(DATE_TIME_FORMAT),
          createdBy: 'BBBBBB',
          lastModifiedDate: dayjs(currentDate).format(DATE_TIME_FORMAT),
          ...new ProjectSummary(),
        };
        const returnedFromService = Object.assign(patchObject, elemDefault);

        const expected = {
          periodStart: currentDate,
          periodEnd: currentDate,
          reportedAt: currentDate,
          createdDate: currentDate,
          lastModifiedDate: currentDate,
          ...returnedFromService,
        };
        axiosStub.patch.mockResolvedValue({ data: returnedFromService });

        return service.partialUpdate(patchObject).then(res => {
          expect(res).toMatchObject(expected);
        });
      });

      it('should not partial update a ProjectSummary', async () => {
        axiosStub.patch.mockRejectedValue(error);

        return service
          .partialUpdate({})
          .then()
          .catch(err => {
            expect(err).toMatchObject(error);
          });
      });

      it('should return a list of ProjectSummary', async () => {
        const returnedFromService = {
          summaryCode: 'BBBBBB',
          summaryType: 'BBBBBB',
          periodStart: dayjs(currentDate).format(DATE_FORMAT),
          periodEnd: dayjs(currentDate).format(DATE_FORMAT),
          overallStatus: 'BBBBBB',
          executiveSummary: 'BBBBBB',
          completedMilestones: 'BBBBBB',
          risksAndIssues: 'BBBBBB',
          lessonsLearned: 'BBBBBB',
          nextSteps: 'BBBBBB',
          finalCost: 1,
          reportedAt: dayjs(currentDate).format(DATE_TIME_FORMAT),
          createdBy: 'BBBBBB',
          createdDate: dayjs(currentDate).format(DATE_TIME_FORMAT),
          lastModifiedBy: 'BBBBBB',
          lastModifiedDate: dayjs(currentDate).format(DATE_TIME_FORMAT),
          ...elemDefault,
        };
        const expected = {
          periodStart: currentDate,
          periodEnd: currentDate,
          reportedAt: currentDate,
          createdDate: currentDate,
          lastModifiedDate: currentDate,
          ...returnedFromService,
        };
        axiosStub.get.mockResolvedValue([returnedFromService]);
        return service.retrieve({ sort: {}, page: 0, size: 10 }).then(res => {
          expect(res).toContainEqual(expected);
        });
      });

      it('should not return a list of ProjectSummary', async () => {
        axiosStub.get.mockRejectedValue(error);

        return service
          .retrieve()
          .then()
          .catch(err => {
            expect(err).toMatchObject(error);
          });
      });

      it('should delete a ProjectSummary', async () => {
        axiosStub.delete.mockResolvedValue({ ok: true });
        return service.delete(123).then(res => {
          expect(res.ok).toBeTruthy();
        });
      });

      it('should not delete a ProjectSummary', async () => {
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
