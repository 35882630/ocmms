import { beforeEach, describe, expect, it, vi } from 'vitest';

import axios from 'axios';
import dayjs from 'dayjs';

import { DATE_FORMAT, DATE_TIME_FORMAT } from '@/shared/composables/date-format';
import { ProjectPlan } from '@/shared/model/project-plan.model';

import ProjectPlanService from './project-plan.service';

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
  describe('ProjectPlan Service', () => {
    let service: ProjectPlanService;
    let elemDefault;
    let currentDate: Date;

    beforeEach(() => {
      service = new ProjectPlanService();
      currentDate = new Date();
      elemDefault = new ProjectPlan(
        123,
        'AAAAAAA',
        0,
        'INITIAL',
        'DRAFT',
        currentDate,
        currentDate,
        currentDate,
        currentDate,
        0,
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
          plannedStart: dayjs(currentDate).format(DATE_FORMAT),
          plannedFinish: dayjs(currentDate).format(DATE_FORMAT),
          baselineStart: dayjs(currentDate).format(DATE_FORMAT),
          baselineFinish: dayjs(currentDate).format(DATE_FORMAT),
          approvedAt: dayjs(currentDate).format(DATE_TIME_FORMAT),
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

      it('should create a ProjectPlan', async () => {
        const returnedFromService = {
          id: 123,
          plannedStart: dayjs(currentDate).format(DATE_FORMAT),
          plannedFinish: dayjs(currentDate).format(DATE_FORMAT),
          baselineStart: dayjs(currentDate).format(DATE_FORMAT),
          baselineFinish: dayjs(currentDate).format(DATE_FORMAT),
          approvedAt: dayjs(currentDate).format(DATE_TIME_FORMAT),
          createdDate: dayjs(currentDate).format(DATE_TIME_FORMAT),
          lastModifiedDate: dayjs(currentDate).format(DATE_TIME_FORMAT),
          ...elemDefault,
        };
        const expected = {
          plannedStart: currentDate,
          plannedFinish: currentDate,
          baselineStart: currentDate,
          baselineFinish: currentDate,
          approvedAt: currentDate,
          createdDate: currentDate,
          lastModifiedDate: currentDate,
          ...returnedFromService,
        };

        axiosStub.post.mockResolvedValue({ data: returnedFromService });
        return service.create({}).then(res => {
          expect(res).toMatchObject(expected);
        });
      });

      it('should not create a ProjectPlan', async () => {
        axiosStub.post.mockRejectedValue(error);

        return service
          .create({})
          .then()
          .catch(err => {
            expect(err).toMatchObject(error);
          });
      });

      it('should update a ProjectPlan', async () => {
        const returnedFromService = {
          planCode: 'BBBBBB',
          versionNumber: 1,
          planType: 'BBBBBB',
          status: 'BBBBBB',
          plannedStart: dayjs(currentDate).format(DATE_FORMAT),
          plannedFinish: dayjs(currentDate).format(DATE_FORMAT),
          baselineStart: dayjs(currentDate).format(DATE_FORMAT),
          baselineFinish: dayjs(currentDate).format(DATE_FORMAT),
          budgetBaseline: 1,
          approvedAt: dayjs(currentDate).format(DATE_TIME_FORMAT),
          changeSummary: 'BBBBBB',
          createdBy: 'BBBBBB',
          createdDate: dayjs(currentDate).format(DATE_TIME_FORMAT),
          lastModifiedBy: 'BBBBBB',
          lastModifiedDate: dayjs(currentDate).format(DATE_TIME_FORMAT),
          ...elemDefault,
        };

        const expected = {
          plannedStart: currentDate,
          plannedFinish: currentDate,
          baselineStart: currentDate,
          baselineFinish: currentDate,
          approvedAt: currentDate,
          createdDate: currentDate,
          lastModifiedDate: currentDate,
          ...returnedFromService,
        };
        axiosStub.put.mockResolvedValue({ data: returnedFromService });

        return service.update(expected).then(res => {
          expect(res).toMatchObject(expected);
        });
      });

      it('should not update a ProjectPlan', async () => {
        axiosStub.put.mockRejectedValue(error);

        return service
          .update({})
          .then()
          .catch(err => {
            expect(err).toMatchObject(error);
          });
      });

      it('should partial update a ProjectPlan', async () => {
        const patchObject = {
          plannedStart: dayjs(currentDate).format(DATE_FORMAT),
          plannedFinish: dayjs(currentDate).format(DATE_FORMAT),
          baselineStart: dayjs(currentDate).format(DATE_FORMAT),
          baselineFinish: dayjs(currentDate).format(DATE_FORMAT),
          approvedAt: dayjs(currentDate).format(DATE_TIME_FORMAT),
          createdBy: 'BBBBBB',
          ...new ProjectPlan(),
        };
        const returnedFromService = Object.assign(patchObject, elemDefault);

        const expected = {
          plannedStart: currentDate,
          plannedFinish: currentDate,
          baselineStart: currentDate,
          baselineFinish: currentDate,
          approvedAt: currentDate,
          createdDate: currentDate,
          lastModifiedDate: currentDate,
          ...returnedFromService,
        };
        axiosStub.patch.mockResolvedValue({ data: returnedFromService });

        return service.partialUpdate(patchObject).then(res => {
          expect(res).toMatchObject(expected);
        });
      });

      it('should not partial update a ProjectPlan', async () => {
        axiosStub.patch.mockRejectedValue(error);

        return service
          .partialUpdate({})
          .then()
          .catch(err => {
            expect(err).toMatchObject(error);
          });
      });

      it('should return a list of ProjectPlan', async () => {
        const returnedFromService = {
          planCode: 'BBBBBB',
          versionNumber: 1,
          planType: 'BBBBBB',
          status: 'BBBBBB',
          plannedStart: dayjs(currentDate).format(DATE_FORMAT),
          plannedFinish: dayjs(currentDate).format(DATE_FORMAT),
          baselineStart: dayjs(currentDate).format(DATE_FORMAT),
          baselineFinish: dayjs(currentDate).format(DATE_FORMAT),
          budgetBaseline: 1,
          approvedAt: dayjs(currentDate).format(DATE_TIME_FORMAT),
          changeSummary: 'BBBBBB',
          createdBy: 'BBBBBB',
          createdDate: dayjs(currentDate).format(DATE_TIME_FORMAT),
          lastModifiedBy: 'BBBBBB',
          lastModifiedDate: dayjs(currentDate).format(DATE_TIME_FORMAT),
          ...elemDefault,
        };
        const expected = {
          plannedStart: currentDate,
          plannedFinish: currentDate,
          baselineStart: currentDate,
          baselineFinish: currentDate,
          approvedAt: currentDate,
          createdDate: currentDate,
          lastModifiedDate: currentDate,
          ...returnedFromService,
        };
        axiosStub.get.mockResolvedValue([returnedFromService]);
        return service.retrieve({ sort: {}, page: 0, size: 10 }).then(res => {
          expect(res).toContainEqual(expected);
        });
      });

      it('should not return a list of ProjectPlan', async () => {
        axiosStub.get.mockRejectedValue(error);

        return service
          .retrieve()
          .then()
          .catch(err => {
            expect(err).toMatchObject(error);
          });
      });

      it('should delete a ProjectPlan', async () => {
        axiosStub.delete.mockResolvedValue({ ok: true });
        return service.delete(123).then(res => {
          expect(res.ok).toBeTruthy();
        });
      });

      it('should not delete a ProjectPlan', async () => {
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
