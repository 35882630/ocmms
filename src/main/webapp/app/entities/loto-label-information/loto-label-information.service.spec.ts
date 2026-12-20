import { beforeEach, describe, expect, it, vi } from 'vitest';

import axios from 'axios';
import dayjs from 'dayjs';

import { DATE_FORMAT, DATE_TIME_FORMAT } from '@/shared/composables/date-format';
import { LotoLabelInformation } from '@/shared/model/loto-label-information.model';

import LotoLabelInformationService from './loto-label-information.service';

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
  describe('LotoLabelInformation Service', () => {
    let service: LotoLabelInformationService;
    let elemDefault;
    let currentDate: Date;

    beforeEach(() => {
      service = new LotoLabelInformationService();
      currentDate = new Date();
      elemDefault = new LotoLabelInformation(
        123,
        'AAAAAAA',
        'AAAAAAA',
        currentDate,
        'AAAAAAA',
        'AAAAAAA',
        'AAAAAAA',
        'AAAAAAA',
        'DRAFT',
        currentDate,
        currentDate,
        'AAAAAAA',
        currentDate,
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
          nextReviewDate: dayjs(currentDate).format(DATE_FORMAT),
          developedDate: dayjs(currentDate).format(DATE_TIME_FORMAT),
          reviewedDate: dayjs(currentDate).format(DATE_TIME_FORMAT),
          releasedDate: dayjs(currentDate).format(DATE_TIME_FORMAT),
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

      it('should create a LotoLabelInformation', async () => {
        const returnedFromService = {
          id: 123,
          nextReviewDate: dayjs(currentDate).format(DATE_FORMAT),
          developedDate: dayjs(currentDate).format(DATE_TIME_FORMAT),
          reviewedDate: dayjs(currentDate).format(DATE_TIME_FORMAT),
          releasedDate: dayjs(currentDate).format(DATE_TIME_FORMAT),
          createdDate: dayjs(currentDate).format(DATE_TIME_FORMAT),
          lastModifiedDate: dayjs(currentDate).format(DATE_TIME_FORMAT),
          ...elemDefault,
        };
        const expected = {
          nextReviewDate: currentDate,
          developedDate: currentDate,
          reviewedDate: currentDate,
          releasedDate: currentDate,
          createdDate: currentDate,
          lastModifiedDate: currentDate,
          ...returnedFromService,
        };

        axiosStub.post.mockResolvedValue({ data: returnedFromService });
        return service.create({}).then(res => {
          expect(res).toMatchObject(expected);
        });
      });

      it('should not create a LotoLabelInformation', async () => {
        axiosStub.post.mockRejectedValue(error);

        return service
          .create({})
          .then()
          .catch(err => {
            expect(err).toMatchObject(error);
          });
      });

      it('should update a LotoLabelInformation', async () => {
        const returnedFromService = {
          barContent: 'BBBBBB',
          lotoTag: 'BBBBBB',
          nextReviewDate: dayjs(currentDate).format(DATE_FORMAT),
          note: 'BBBBBB',
          deviceDescription: 'BBBBBB',
          location: 'BBBBBB',
          memo: 'BBBBBB',
          status: 'BBBBBB',
          developedDate: dayjs(currentDate).format(DATE_TIME_FORMAT),
          reviewedDate: dayjs(currentDate).format(DATE_TIME_FORMAT),
          processComment: 'BBBBBB',
          releasedDate: dayjs(currentDate).format(DATE_TIME_FORMAT),
          version: 1,
          createdBy: 'BBBBBB',
          createdDate: dayjs(currentDate).format(DATE_TIME_FORMAT),
          lastModifiedBy: 'BBBBBB',
          lastModifiedDate: dayjs(currentDate).format(DATE_TIME_FORMAT),
          ...elemDefault,
        };

        const expected = {
          nextReviewDate: currentDate,
          developedDate: currentDate,
          reviewedDate: currentDate,
          releasedDate: currentDate,
          createdDate: currentDate,
          lastModifiedDate: currentDate,
          ...returnedFromService,
        };
        axiosStub.put.mockResolvedValue({ data: returnedFromService });

        return service.update(expected).then(res => {
          expect(res).toMatchObject(expected);
        });
      });

      it('should not update a LotoLabelInformation', async () => {
        axiosStub.put.mockRejectedValue(error);

        return service
          .update({})
          .then()
          .catch(err => {
            expect(err).toMatchObject(error);
          });
      });

      it('should partial update a LotoLabelInformation', async () => {
        const patchObject = {
          note: 'BBBBBB',
          memo: 'BBBBBB',
          releasedDate: dayjs(currentDate).format(DATE_TIME_FORMAT),
          createdBy: 'BBBBBB',
          lastModifiedBy: 'BBBBBB',
          ...new LotoLabelInformation(),
        };
        const returnedFromService = Object.assign(patchObject, elemDefault);

        const expected = {
          nextReviewDate: currentDate,
          developedDate: currentDate,
          reviewedDate: currentDate,
          releasedDate: currentDate,
          createdDate: currentDate,
          lastModifiedDate: currentDate,
          ...returnedFromService,
        };
        axiosStub.patch.mockResolvedValue({ data: returnedFromService });

        return service.partialUpdate(patchObject).then(res => {
          expect(res).toMatchObject(expected);
        });
      });

      it('should not partial update a LotoLabelInformation', async () => {
        axiosStub.patch.mockRejectedValue(error);

        return service
          .partialUpdate({})
          .then()
          .catch(err => {
            expect(err).toMatchObject(error);
          });
      });

      it('should return a list of LotoLabelInformation', async () => {
        const returnedFromService = {
          barContent: 'BBBBBB',
          lotoTag: 'BBBBBB',
          nextReviewDate: dayjs(currentDate).format(DATE_FORMAT),
          note: 'BBBBBB',
          deviceDescription: 'BBBBBB',
          location: 'BBBBBB',
          memo: 'BBBBBB',
          status: 'BBBBBB',
          developedDate: dayjs(currentDate).format(DATE_TIME_FORMAT),
          reviewedDate: dayjs(currentDate).format(DATE_TIME_FORMAT),
          processComment: 'BBBBBB',
          releasedDate: dayjs(currentDate).format(DATE_TIME_FORMAT),
          version: 1,
          createdBy: 'BBBBBB',
          createdDate: dayjs(currentDate).format(DATE_TIME_FORMAT),
          lastModifiedBy: 'BBBBBB',
          lastModifiedDate: dayjs(currentDate).format(DATE_TIME_FORMAT),
          ...elemDefault,
        };
        const expected = {
          nextReviewDate: currentDate,
          developedDate: currentDate,
          reviewedDate: currentDate,
          releasedDate: currentDate,
          createdDate: currentDate,
          lastModifiedDate: currentDate,
          ...returnedFromService,
        };
        axiosStub.get.mockResolvedValue([returnedFromService]);
        return service.retrieve({ sort: {}, page: 0, size: 10 }).then(res => {
          expect(res).toContainEqual(expected);
        });
      });

      it('should not return a list of LotoLabelInformation', async () => {
        axiosStub.get.mockRejectedValue(error);

        return service
          .retrieve()
          .then()
          .catch(err => {
            expect(err).toMatchObject(error);
          });
      });

      it('should delete a LotoLabelInformation', async () => {
        axiosStub.delete.mockResolvedValue({ ok: true });
        return service.delete(123).then(res => {
          expect(res.ok).toBeTruthy();
        });
      });

      it('should not delete a LotoLabelInformation', async () => {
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
