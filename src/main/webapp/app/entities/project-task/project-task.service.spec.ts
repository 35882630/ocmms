import { beforeEach, describe, expect, it, vi } from 'vitest';

import axios from 'axios';
import dayjs from 'dayjs';

import { DATE_FORMAT, DATE_TIME_FORMAT } from '@/shared/composables/date-format';
import { ProjectTask } from '@/shared/model/project-task.model';

import ProjectTaskService from './project-task.service';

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
  describe('ProjectTask Service', () => {
    let service: ProjectTaskService;
    let elemDefault;
    let currentDate: Date;

    beforeEach(() => {
      service = new ProjectTaskService();
      currentDate = new Date();
      elemDefault = new ProjectTask(
        123,
        'AAAAAAA',
        'AAAAAAA',
        'AAAAAAA',
        'AAAAAAA',
        'TASK',
        'NOT_STARTED',
        'LOW',
        0,
        currentDate,
        currentDate,
        currentDate,
        currentDate,
        currentDate,
        currentDate,
        0,
        0,
        0,
        0,
        0,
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
          actualStart: dayjs(currentDate).format(DATE_FORMAT),
          actualFinish: dayjs(currentDate).format(DATE_FORMAT),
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

      it('should create a ProjectTask', async () => {
        const returnedFromService = {
          id: 123,
          plannedStart: dayjs(currentDate).format(DATE_FORMAT),
          plannedFinish: dayjs(currentDate).format(DATE_FORMAT),
          baselineStart: dayjs(currentDate).format(DATE_FORMAT),
          baselineFinish: dayjs(currentDate).format(DATE_FORMAT),
          actualStart: dayjs(currentDate).format(DATE_FORMAT),
          actualFinish: dayjs(currentDate).format(DATE_FORMAT),
          createdDate: dayjs(currentDate).format(DATE_TIME_FORMAT),
          lastModifiedDate: dayjs(currentDate).format(DATE_TIME_FORMAT),
          ...elemDefault,
        };
        const expected = {
          plannedStart: currentDate,
          plannedFinish: currentDate,
          baselineStart: currentDate,
          baselineFinish: currentDate,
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

      it('should not create a ProjectTask', async () => {
        axiosStub.post.mockRejectedValue(error);

        return service
          .create({})
          .then()
          .catch(err => {
            expect(err).toMatchObject(error);
          });
      });

      it('should update a ProjectTask', async () => {
        const returnedFromService = {
          taskCode: 'BBBBBB',
          wbsCode: 'BBBBBB',
          name: 'BBBBBB',
          description: 'BBBBBB',
          taskType: 'BBBBBB',
          status: 'BBBBBB',
          priority: 'BBBBBB',
          sortOrder: 1,
          plannedStart: dayjs(currentDate).format(DATE_FORMAT),
          plannedFinish: dayjs(currentDate).format(DATE_FORMAT),
          baselineStart: dayjs(currentDate).format(DATE_FORMAT),
          baselineFinish: dayjs(currentDate).format(DATE_FORMAT),
          actualStart: dayjs(currentDate).format(DATE_FORMAT),
          actualFinish: dayjs(currentDate).format(DATE_FORMAT),
          progressPct: 1,
          estimatedHours: 1,
          actualHours: 1,
          plannedCost: 1,
          actualCost: 1,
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

      it('should not update a ProjectTask', async () => {
        axiosStub.put.mockRejectedValue(error);

        return service
          .update({})
          .then()
          .catch(err => {
            expect(err).toMatchObject(error);
          });
      });

      it('should partial update a ProjectTask', async () => {
        const patchObject = {
          taskCode: 'BBBBBB',
          name: 'BBBBBB',
          description: 'BBBBBB',
          status: 'BBBBBB',
          priority: 'BBBBBB',
          plannedStart: dayjs(currentDate).format(DATE_FORMAT),
          baselineStart: dayjs(currentDate).format(DATE_FORMAT),
          baselineFinish: dayjs(currentDate).format(DATE_FORMAT),
          actualStart: dayjs(currentDate).format(DATE_FORMAT),
          actualCost: 1,
          createdBy: 'BBBBBB',
          lastModifiedBy: 'BBBBBB',
          ...new ProjectTask(),
        };
        const returnedFromService = Object.assign(patchObject, elemDefault);

        const expected = {
          plannedStart: currentDate,
          plannedFinish: currentDate,
          baselineStart: currentDate,
          baselineFinish: currentDate,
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

      it('should not partial update a ProjectTask', async () => {
        axiosStub.patch.mockRejectedValue(error);

        return service
          .partialUpdate({})
          .then()
          .catch(err => {
            expect(err).toMatchObject(error);
          });
      });

      it('should return a list of ProjectTask', async () => {
        const returnedFromService = {
          taskCode: 'BBBBBB',
          wbsCode: 'BBBBBB',
          name: 'BBBBBB',
          description: 'BBBBBB',
          taskType: 'BBBBBB',
          status: 'BBBBBB',
          priority: 'BBBBBB',
          sortOrder: 1,
          plannedStart: dayjs(currentDate).format(DATE_FORMAT),
          plannedFinish: dayjs(currentDate).format(DATE_FORMAT),
          baselineStart: dayjs(currentDate).format(DATE_FORMAT),
          baselineFinish: dayjs(currentDate).format(DATE_FORMAT),
          actualStart: dayjs(currentDate).format(DATE_FORMAT),
          actualFinish: dayjs(currentDate).format(DATE_FORMAT),
          progressPct: 1,
          estimatedHours: 1,
          actualHours: 1,
          plannedCost: 1,
          actualCost: 1,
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
          actualStart: currentDate,
          actualFinish: currentDate,
          createdDate: currentDate,
          lastModifiedDate: currentDate,
          ...returnedFromService,
        };
        axiosStub.get.mockResolvedValue([returnedFromService]);
        return service.retrieve({ sort: {}, page: 0, size: 10 }).then(res => {
          expect(res).toContainEqual(expected);
        });
      });

      it('should not return a list of ProjectTask', async () => {
        axiosStub.get.mockRejectedValue(error);

        return service
          .retrieve()
          .then()
          .catch(err => {
            expect(err).toMatchObject(error);
          });
      });

      it('should delete a ProjectTask', async () => {
        axiosStub.delete.mockResolvedValue({ ok: true });
        return service.delete(123).then(res => {
          expect(res.ok).toBeTruthy();
        });
      });

      it('should not delete a ProjectTask', async () => {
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
