import { beforeEach, describe, expect, it, vi } from 'vitest';

import axios from 'axios';
import dayjs from 'dayjs';

import { DATE_FORMAT, DATE_TIME_FORMAT } from '@/shared/composables/date-format';
import { ProjectResourceAllocation } from '@/shared/model/project-resource-allocation.model';

import ProjectResourceAllocationService from './project-resource-allocation.service';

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
  describe('ProjectResourceAllocation Service', () => {
    let service: ProjectResourceAllocationService;
    let elemDefault;
    let currentDate: Date;

    beforeEach(() => {
      service = new ProjectResourceAllocationService();
      currentDate = new Date();
      elemDefault = new ProjectResourceAllocation(
        123,
        'AAAAAAA',
        'PERSONNEL',
        'AAAAAAA',
        0,
        0,
        'AAAAAAA',
        0,
        0,
        0,
        0,
        currentDate,
        currentDate,
        'PLANNED',
        'AAAAAAA',
        currentDate,
        'AAAAAAA',
        currentDate,
      );
    });

    describe('Service methods', () => {
      it('should find an element', async () => {
        const returnedFromService = {
          assignedFrom: dayjs(currentDate).format(DATE_FORMAT),
          assignedTo: dayjs(currentDate).format(DATE_FORMAT),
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

      it('should create a ProjectResourceAllocation', async () => {
        const returnedFromService = {
          id: 123,
          assignedFrom: dayjs(currentDate).format(DATE_FORMAT),
          assignedTo: dayjs(currentDate).format(DATE_FORMAT),
          createdDate: dayjs(currentDate).format(DATE_TIME_FORMAT),
          lastModifiedDate: dayjs(currentDate).format(DATE_TIME_FORMAT),
          ...elemDefault,
        };
        const expected = {
          assignedFrom: currentDate,
          assignedTo: currentDate,
          createdDate: currentDate,
          lastModifiedDate: currentDate,
          ...returnedFromService,
        };

        axiosStub.post.mockResolvedValue({ data: returnedFromService });
        return service.create({}).then(res => {
          expect(res).toMatchObject(expected);
        });
      });

      it('should not create a ProjectResourceAllocation', async () => {
        axiosStub.post.mockRejectedValue(error);

        return service
          .create({})
          .then()
          .catch(err => {
            expect(err).toMatchObject(error);
          });
      });

      it('should update a ProjectResourceAllocation', async () => {
        const returnedFromService = {
          allocationCode: 'BBBBBB',
          resourceType: 'BBBBBB',
          resourceName: 'BBBBBB',
          plannedQuantity: 1,
          actualQuantity: 1,
          unit: 'BBBBBB',
          plannedHours: 1,
          actualHours: 1,
          plannedCost: 1,
          actualCost: 1,
          assignedFrom: dayjs(currentDate).format(DATE_FORMAT),
          assignedTo: dayjs(currentDate).format(DATE_FORMAT),
          status: 'BBBBBB',
          createdBy: 'BBBBBB',
          createdDate: dayjs(currentDate).format(DATE_TIME_FORMAT),
          lastModifiedBy: 'BBBBBB',
          lastModifiedDate: dayjs(currentDate).format(DATE_TIME_FORMAT),
          ...elemDefault,
        };

        const expected = {
          assignedFrom: currentDate,
          assignedTo: currentDate,
          createdDate: currentDate,
          lastModifiedDate: currentDate,
          ...returnedFromService,
        };
        axiosStub.put.mockResolvedValue({ data: returnedFromService });

        return service.update(expected).then(res => {
          expect(res).toMatchObject(expected);
        });
      });

      it('should not update a ProjectResourceAllocation', async () => {
        axiosStub.put.mockRejectedValue(error);

        return service
          .update({})
          .then()
          .catch(err => {
            expect(err).toMatchObject(error);
          });
      });

      it('should partial update a ProjectResourceAllocation', async () => {
        const patchObject = {
          allocationCode: 'BBBBBB',
          plannedQuantity: 1,
          plannedHours: 1,
          actualHours: 1,
          plannedCost: 1,
          actualCost: 1,
          assignedFrom: dayjs(currentDate).format(DATE_FORMAT),
          status: 'BBBBBB',
          createdBy: 'BBBBBB',
          lastModifiedBy: 'BBBBBB',
          ...new ProjectResourceAllocation(),
        };
        const returnedFromService = Object.assign(patchObject, elemDefault);

        const expected = {
          assignedFrom: currentDate,
          assignedTo: currentDate,
          createdDate: currentDate,
          lastModifiedDate: currentDate,
          ...returnedFromService,
        };
        axiosStub.patch.mockResolvedValue({ data: returnedFromService });

        return service.partialUpdate(patchObject).then(res => {
          expect(res).toMatchObject(expected);
        });
      });

      it('should not partial update a ProjectResourceAllocation', async () => {
        axiosStub.patch.mockRejectedValue(error);

        return service
          .partialUpdate({})
          .then()
          .catch(err => {
            expect(err).toMatchObject(error);
          });
      });

      it('should return a list of ProjectResourceAllocation', async () => {
        const returnedFromService = {
          allocationCode: 'BBBBBB',
          resourceType: 'BBBBBB',
          resourceName: 'BBBBBB',
          plannedQuantity: 1,
          actualQuantity: 1,
          unit: 'BBBBBB',
          plannedHours: 1,
          actualHours: 1,
          plannedCost: 1,
          actualCost: 1,
          assignedFrom: dayjs(currentDate).format(DATE_FORMAT),
          assignedTo: dayjs(currentDate).format(DATE_FORMAT),
          status: 'BBBBBB',
          createdBy: 'BBBBBB',
          createdDate: dayjs(currentDate).format(DATE_TIME_FORMAT),
          lastModifiedBy: 'BBBBBB',
          lastModifiedDate: dayjs(currentDate).format(DATE_TIME_FORMAT),
          ...elemDefault,
        };
        const expected = {
          assignedFrom: currentDate,
          assignedTo: currentDate,
          createdDate: currentDate,
          lastModifiedDate: currentDate,
          ...returnedFromService,
        };
        axiosStub.get.mockResolvedValue([returnedFromService]);
        return service.retrieve({ sort: {}, page: 0, size: 10 }).then(res => {
          expect(res).toContainEqual(expected);
        });
      });

      it('should not return a list of ProjectResourceAllocation', async () => {
        axiosStub.get.mockRejectedValue(error);

        return service
          .retrieve()
          .then()
          .catch(err => {
            expect(err).toMatchObject(error);
          });
      });

      it('should delete a ProjectResourceAllocation', async () => {
        axiosStub.delete.mockResolvedValue({ ok: true });
        return service.delete(123).then(res => {
          expect(res.ok).toBeTruthy();
        });
      });

      it('should not delete a ProjectResourceAllocation', async () => {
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
