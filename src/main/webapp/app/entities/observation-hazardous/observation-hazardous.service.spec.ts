import { beforeEach, describe, expect, it, vi } from 'vitest';

import axios from 'axios';
import dayjs from 'dayjs';

import { DATE_FORMAT, DATE_TIME_FORMAT } from '@/shared/composables/date-format';
import { ObservationHazardous } from '@/shared/model/observation-hazardous.model';

import ObservationHazardousService from './observation-hazardous.service';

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
  describe('ObservationHazardous Service', () => {
    let service: ObservationHazardousService;
    let elemDefault;
    let currentDate: Date;

    beforeEach(() => {
      service = new ObservationHazardousService();
      currentDate = new Date();
      elemDefault = new ObservationHazardous(
        123,
        'AAAAAAA',
        currentDate,
        currentDate,
        false,
        'AAAAAAA',
        0,
        currentDate,
        false,
        currentDate,
        'AAAAAAA',
        'A',
        'SAFETYOBSERVATION',
        'SAFETY',
        'NEW',
        'AAAAAAA',
        currentDate,
        'AAAAAAA',
        currentDate,
      );
    });

    describe('Service methods', () => {
      it('should find an element', async () => {
        const returnedFromService = {
          submitDate: dayjs(currentDate).format(DATE_FORMAT),
          observationDateTime: dayjs(currentDate).format(DATE_TIME_FORMAT),
          plannedCompletionTime: dayjs(currentDate).format(DATE_TIME_FORMAT),
          actualCompletionTime: dayjs(currentDate).format(DATE_TIME_FORMAT),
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

      it('should create a ObservationHazardous', async () => {
        const returnedFromService = {
          id: 123,
          submitDate: dayjs(currentDate).format(DATE_FORMAT),
          observationDateTime: dayjs(currentDate).format(DATE_TIME_FORMAT),
          plannedCompletionTime: dayjs(currentDate).format(DATE_TIME_FORMAT),
          actualCompletionTime: dayjs(currentDate).format(DATE_TIME_FORMAT),
          createdDate: dayjs(currentDate).format(DATE_TIME_FORMAT),
          lastModifiedDate: dayjs(currentDate).format(DATE_TIME_FORMAT),
          ...elemDefault,
        };
        const expected = {
          submitDate: currentDate,
          observationDateTime: currentDate,
          plannedCompletionTime: currentDate,
          actualCompletionTime: currentDate,
          createdDate: currentDate,
          lastModifiedDate: currentDate,
          ...returnedFromService,
        };

        axiosStub.post.mockResolvedValue({ data: returnedFromService });
        return service.create({}).then(res => {
          expect(res).toMatchObject(expected);
        });
      });

      it('should not create a ObservationHazardous', async () => {
        axiosStub.post.mockRejectedValue(error);

        return service
          .create({})
          .then()
          .catch(err => {
            expect(err).toMatchObject(error);
          });
      });

      it('should update a ObservationHazardous', async () => {
        const returnedFromService = {
          description: 'BBBBBB',
          submitDate: dayjs(currentDate).format(DATE_FORMAT),
          observationDateTime: dayjs(currentDate).format(DATE_TIME_FORMAT),
          highPotential: true,
          memo: 'BBBBBB',
          rewardPoint: 1,
          plannedCompletionTime: dayjs(currentDate).format(DATE_TIME_FORMAT),
          overDue: true,
          actualCompletionTime: dayjs(currentDate).format(DATE_TIME_FORMAT),
          code: 'BBBBBB',
          severity: 'BBBBBB',
          category: 'BBBBBB',
          type: 'BBBBBB',
          status: 'BBBBBB',
          createdBy: 'BBBBBB',
          createdDate: dayjs(currentDate).format(DATE_TIME_FORMAT),
          lastModifiedBy: 'BBBBBB',
          lastModifiedDate: dayjs(currentDate).format(DATE_TIME_FORMAT),
          ...elemDefault,
        };

        const expected = {
          submitDate: currentDate,
          observationDateTime: currentDate,
          plannedCompletionTime: currentDate,
          actualCompletionTime: currentDate,
          createdDate: currentDate,
          lastModifiedDate: currentDate,
          ...returnedFromService,
        };
        axiosStub.put.mockResolvedValue({ data: returnedFromService });

        return service.update(expected).then(res => {
          expect(res).toMatchObject(expected);
        });
      });

      it('should not update a ObservationHazardous', async () => {
        axiosStub.put.mockRejectedValue(error);

        return service
          .update({})
          .then()
          .catch(err => {
            expect(err).toMatchObject(error);
          });
      });

      it('should partial update a ObservationHazardous', async () => {
        const patchObject = {
          plannedCompletionTime: dayjs(currentDate).format(DATE_TIME_FORMAT),
          actualCompletionTime: dayjs(currentDate).format(DATE_TIME_FORMAT),
          code: 'BBBBBB',
          severity: 'BBBBBB',
          type: 'BBBBBB',
          status: 'BBBBBB',
          lastModifiedDate: dayjs(currentDate).format(DATE_TIME_FORMAT),
          ...new ObservationHazardous(),
        };
        const returnedFromService = Object.assign(patchObject, elemDefault);

        const expected = {
          submitDate: currentDate,
          observationDateTime: currentDate,
          plannedCompletionTime: currentDate,
          actualCompletionTime: currentDate,
          createdDate: currentDate,
          lastModifiedDate: currentDate,
          ...returnedFromService,
        };
        axiosStub.patch.mockResolvedValue({ data: returnedFromService });

        return service.partialUpdate(patchObject).then(res => {
          expect(res).toMatchObject(expected);
        });
      });

      it('should not partial update a ObservationHazardous', async () => {
        axiosStub.patch.mockRejectedValue(error);

        return service
          .partialUpdate({})
          .then()
          .catch(err => {
            expect(err).toMatchObject(error);
          });
      });

      it('should return a list of ObservationHazardous', async () => {
        const returnedFromService = {
          description: 'BBBBBB',
          submitDate: dayjs(currentDate).format(DATE_FORMAT),
          observationDateTime: dayjs(currentDate).format(DATE_TIME_FORMAT),
          highPotential: true,
          memo: 'BBBBBB',
          rewardPoint: 1,
          plannedCompletionTime: dayjs(currentDate).format(DATE_TIME_FORMAT),
          overDue: true,
          actualCompletionTime: dayjs(currentDate).format(DATE_TIME_FORMAT),
          code: 'BBBBBB',
          severity: 'BBBBBB',
          category: 'BBBBBB',
          type: 'BBBBBB',
          status: 'BBBBBB',
          createdBy: 'BBBBBB',
          createdDate: dayjs(currentDate).format(DATE_TIME_FORMAT),
          lastModifiedBy: 'BBBBBB',
          lastModifiedDate: dayjs(currentDate).format(DATE_TIME_FORMAT),
          ...elemDefault,
        };
        const expected = {
          submitDate: currentDate,
          observationDateTime: currentDate,
          plannedCompletionTime: currentDate,
          actualCompletionTime: currentDate,
          createdDate: currentDate,
          lastModifiedDate: currentDate,
          ...returnedFromService,
        };
        axiosStub.get.mockResolvedValue([returnedFromService]);
        return service.retrieve({ sort: {}, page: 0, size: 10 }).then(res => {
          expect(res).toContainEqual(expected);
        });
      });

      it('should not return a list of ObservationHazardous', async () => {
        axiosStub.get.mockRejectedValue(error);

        return service
          .retrieve()
          .then()
          .catch(err => {
            expect(err).toMatchObject(error);
          });
      });

      it('should delete a ObservationHazardous', async () => {
        axiosStub.delete.mockResolvedValue({ ok: true });
        return service.delete(123).then(res => {
          expect(res.ok).toBeTruthy();
        });
      });

      it('should not delete a ObservationHazardous', async () => {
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
