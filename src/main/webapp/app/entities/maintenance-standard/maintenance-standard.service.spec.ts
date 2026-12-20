import { beforeEach, describe, expect, it, vi } from 'vitest';

import axios from 'axios';
import dayjs from 'dayjs';

import { DATE_FORMAT, DATE_TIME_FORMAT } from '@/shared/composables/date-format';
import { MaintenanceStandard } from '@/shared/model/maintenance-standard.model';

import MaintenanceStandardService from './maintenance-standard.service';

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
  describe('MaintenanceStandard Service', () => {
    let service: MaintenanceStandardService;
    let elemDefault;
    let currentDate: Date;

    beforeEach(() => {
      service = new MaintenanceStandardService();
      currentDate = new Date();
      elemDefault = new MaintenanceStandard(
        123,
        'AAAAAAA',
        'AAAAAAA',
        0,
        'PREVENTIVE',
        'DRAFT',
        'AAAAAAA',
        0,
        'HOURS',
        'AAAAAAA',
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

      it('should create a MaintenanceStandard', async () => {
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

      it('should not create a MaintenanceStandard', async () => {
        axiosStub.post.mockRejectedValue(error);

        return service
          .create({})
          .then()
          .catch(err => {
            expect(err).toMatchObject(error);
          });
      });

      it('should update a MaintenanceStandard', async () => {
        const returnedFromService = {
          standardCode: 'BBBBBB',
          name: 'BBBBBB',
          version: 1,
          strategy: 'BBBBBB',
          status: 'BBBBBB',
          description: 'BBBBBB',
          intervalValue: 1,
          intervalUnit: 'BBBBBB',
          recommendedAction: 'BBBBBB',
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

      it('should not update a MaintenanceStandard', async () => {
        axiosStub.put.mockRejectedValue(error);

        return service
          .update({})
          .then()
          .catch(err => {
            expect(err).toMatchObject(error);
          });
      });

      it('should partial update a MaintenanceStandard', async () => {
        const patchObject = {
          name: 'BBBBBB',
          status: 'BBBBBB',
          intervalUnit: 'BBBBBB',
          recommendedAction: 'BBBBBB',
          validFrom: dayjs(currentDate).format(DATE_FORMAT),
          notes: 'BBBBBB',
          createdDate: dayjs(currentDate).format(DATE_TIME_FORMAT),
          lastModifiedDate: dayjs(currentDate).format(DATE_TIME_FORMAT),
          ...new MaintenanceStandard(),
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

      it('should not partial update a MaintenanceStandard', async () => {
        axiosStub.patch.mockRejectedValue(error);

        return service
          .partialUpdate({})
          .then()
          .catch(err => {
            expect(err).toMatchObject(error);
          });
      });

      it('should return a list of MaintenanceStandard', async () => {
        const returnedFromService = {
          standardCode: 'BBBBBB',
          name: 'BBBBBB',
          version: 1,
          strategy: 'BBBBBB',
          status: 'BBBBBB',
          description: 'BBBBBB',
          intervalValue: 1,
          intervalUnit: 'BBBBBB',
          recommendedAction: 'BBBBBB',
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

      it('should not return a list of MaintenanceStandard', async () => {
        axiosStub.get.mockRejectedValue(error);

        return service
          .retrieve()
          .then()
          .catch(err => {
            expect(err).toMatchObject(error);
          });
      });

      it('should delete a MaintenanceStandard', async () => {
        axiosStub.delete.mockResolvedValue({ ok: true });
        return service.delete(123).then(res => {
          expect(res.ok).toBeTruthy();
        });
      });

      it('should not delete a MaintenanceStandard', async () => {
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
