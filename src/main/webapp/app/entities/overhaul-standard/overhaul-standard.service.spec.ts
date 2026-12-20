import { beforeEach, describe, expect, it, vi } from 'vitest';

import axios from 'axios';
import dayjs from 'dayjs';

import { DATE_FORMAT, DATE_TIME_FORMAT } from '@/shared/composables/date-format';
import { OverhaulStandard } from '@/shared/model/overhaul-standard.model';

import OverhaulStandardService from './overhaul-standard.service';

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
  describe('OverhaulStandard Service', () => {
    let service: OverhaulStandardService;
    let elemDefault;
    let currentDate: Date;

    beforeEach(() => {
      service = new OverhaulStandardService();
      currentDate = new Date();
      elemDefault = new OverhaulStandard(
        123,
        'AAAAAAA',
        'AAAAAAA',
        0,
        'DRAFT',
        'AAAAAAA',
        'AAAAAAA',
        'AAAAAAA',
        0,
        currentDate,
        currentDate,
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
          validFrom: dayjs(currentDate).format(DATE_FORMAT),
          validTo: dayjs(currentDate).format(DATE_FORMAT),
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

      it('should create a OverhaulStandard', async () => {
        const returnedFromService = {
          id: 123,
          validFrom: dayjs(currentDate).format(DATE_FORMAT),
          validTo: dayjs(currentDate).format(DATE_FORMAT),
          approvedAt: dayjs(currentDate).format(DATE_TIME_FORMAT),
          createdDate: dayjs(currentDate).format(DATE_TIME_FORMAT),
          lastModifiedDate: dayjs(currentDate).format(DATE_TIME_FORMAT),
          ...elemDefault,
        };
        const expected = {
          validFrom: currentDate,
          validTo: currentDate,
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

      it('should not create a OverhaulStandard', async () => {
        axiosStub.post.mockRejectedValue(error);

        return service
          .create({})
          .then()
          .catch(err => {
            expect(err).toMatchObject(error);
          });
      });

      it('should update a OverhaulStandard', async () => {
        const returnedFromService = {
          standardCode: 'BBBBBB',
          name: 'BBBBBB',
          version: 1,
          status: 'BBBBBB',
          scope: 'BBBBBB',
          acceptanceCriteria: 'BBBBBB',
          safetyRequirements: 'BBBBBB',
          estimatedDurationHours: 1,
          validFrom: dayjs(currentDate).format(DATE_FORMAT),
          validTo: dayjs(currentDate).format(DATE_FORMAT),
          approvedAt: dayjs(currentDate).format(DATE_TIME_FORMAT),
          notes: 'BBBBBB',
          createdBy: 'BBBBBB',
          createdDate: dayjs(currentDate).format(DATE_TIME_FORMAT),
          lastModifiedBy: 'BBBBBB',
          lastModifiedDate: dayjs(currentDate).format(DATE_TIME_FORMAT),
          ...elemDefault,
        };

        const expected = {
          validFrom: currentDate,
          validTo: currentDate,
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

      it('should not update a OverhaulStandard', async () => {
        axiosStub.put.mockRejectedValue(error);

        return service
          .update({})
          .then()
          .catch(err => {
            expect(err).toMatchObject(error);
          });
      });

      it('should partial update a OverhaulStandard', async () => {
        const patchObject = {
          standardCode: 'BBBBBB',
          version: 1,
          status: 'BBBBBB',
          safetyRequirements: 'BBBBBB',
          validFrom: dayjs(currentDate).format(DATE_FORMAT),
          createdDate: dayjs(currentDate).format(DATE_TIME_FORMAT),
          lastModifiedBy: 'BBBBBB',
          lastModifiedDate: dayjs(currentDate).format(DATE_TIME_FORMAT),
          ...new OverhaulStandard(),
        };
        const returnedFromService = Object.assign(patchObject, elemDefault);

        const expected = {
          validFrom: currentDate,
          validTo: currentDate,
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

      it('should not partial update a OverhaulStandard', async () => {
        axiosStub.patch.mockRejectedValue(error);

        return service
          .partialUpdate({})
          .then()
          .catch(err => {
            expect(err).toMatchObject(error);
          });
      });

      it('should return a list of OverhaulStandard', async () => {
        const returnedFromService = {
          standardCode: 'BBBBBB',
          name: 'BBBBBB',
          version: 1,
          status: 'BBBBBB',
          scope: 'BBBBBB',
          acceptanceCriteria: 'BBBBBB',
          safetyRequirements: 'BBBBBB',
          estimatedDurationHours: 1,
          validFrom: dayjs(currentDate).format(DATE_FORMAT),
          validTo: dayjs(currentDate).format(DATE_FORMAT),
          approvedAt: dayjs(currentDate).format(DATE_TIME_FORMAT),
          notes: 'BBBBBB',
          createdBy: 'BBBBBB',
          createdDate: dayjs(currentDate).format(DATE_TIME_FORMAT),
          lastModifiedBy: 'BBBBBB',
          lastModifiedDate: dayjs(currentDate).format(DATE_TIME_FORMAT),
          ...elemDefault,
        };
        const expected = {
          validFrom: currentDate,
          validTo: currentDate,
          approvedAt: currentDate,
          createdDate: currentDate,
          lastModifiedDate: currentDate,
          ...returnedFromService,
        };
        axiosStub.get.mockResolvedValue([returnedFromService]);
        return service.retrieve().then(res => {
          expect(res).toContainEqual(expected);
        });
      });

      it('should not return a list of OverhaulStandard', async () => {
        axiosStub.get.mockRejectedValue(error);

        return service
          .retrieve()
          .then()
          .catch(err => {
            expect(err).toMatchObject(error);
          });
      });

      it('should delete a OverhaulStandard', async () => {
        axiosStub.delete.mockResolvedValue({ ok: true });
        return service.delete(123).then(res => {
          expect(res.ok).toBeTruthy();
        });
      });

      it('should not delete a OverhaulStandard', async () => {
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
