import { beforeEach, describe, expect, it, vi } from 'vitest';

import axios from 'axios';
import dayjs from 'dayjs';

import { DATE_FORMAT, DATE_TIME_FORMAT } from '@/shared/composables/date-format';
import { Equipment } from '@/shared/model/equipment.model';

import EquipmentService from './equipment.service';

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
  describe('Equipment Service', () => {
    let service: EquipmentService;
    let elemDefault;
    let currentDate: Date;

    beforeEach(() => {
      service = new EquipmentService();
      currentDate = new Date();
      elemDefault = new Equipment(
        123,
        'AAAAAAA',
        'AAAAAAA',
        'AAAAAAA',
        'AAAAAAA',
        'AAAAAAA',
        currentDate,
        'AAAAAAA',
        'AAAAAAA',
        currentDate,
        false,
        false,
        currentDate,
        currentDate,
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
          manufactureDate: dayjs(currentDate).format(DATE_FORMAT),
          onServiceDate: dayjs(currentDate).format(DATE_FORMAT),
          warrantyStartDate: dayjs(currentDate).format(DATE_FORMAT),
          warrantyEndDate: dayjs(currentDate).format(DATE_FORMAT),
          disposedDate: dayjs(currentDate).format(DATE_FORMAT),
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

      it('should create a Equipment', async () => {
        const returnedFromService = {
          id: 123,
          manufactureDate: dayjs(currentDate).format(DATE_FORMAT),
          onServiceDate: dayjs(currentDate).format(DATE_FORMAT),
          warrantyStartDate: dayjs(currentDate).format(DATE_FORMAT),
          warrantyEndDate: dayjs(currentDate).format(DATE_FORMAT),
          disposedDate: dayjs(currentDate).format(DATE_FORMAT),
          createdDate: dayjs(currentDate).format(DATE_TIME_FORMAT),
          lastModifiedDate: dayjs(currentDate).format(DATE_TIME_FORMAT),
          ...elemDefault,
        };
        const expected = {
          manufactureDate: currentDate,
          onServiceDate: currentDate,
          warrantyStartDate: currentDate,
          warrantyEndDate: currentDate,
          disposedDate: currentDate,
          createdDate: currentDate,
          lastModifiedDate: currentDate,
          ...returnedFromService,
        };

        axiosStub.post.mockResolvedValue({ data: returnedFromService });
        return service.create({}).then(res => {
          expect(res).toMatchObject(expected);
        });
      });

      it('should not create a Equipment', async () => {
        axiosStub.post.mockRejectedValue(error);

        return service
          .create({})
          .then()
          .catch(err => {
            expect(err).toMatchObject(error);
          });
      });

      it('should update a Equipment', async () => {
        const returnedFromService = {
          tag: 'BBBBBB',
          description: 'BBBBBB',
          modelNumber: 'BBBBBB',
          serialNumber: 'BBBBBB',
          memo: 'BBBBBB',
          manufactureDate: dayjs(currentDate).format(DATE_FORMAT),
          dimension: 'BBBBBB',
          grossWeight: 'BBBBBB',
          onServiceDate: dayjs(currentDate).format(DATE_FORMAT),
          ehssCritical: true,
          regulatory: true,
          warrantyStartDate: dayjs(currentDate).format(DATE_FORMAT),
          warrantyEndDate: dayjs(currentDate).format(DATE_FORMAT),
          disposedDate: dayjs(currentDate).format(DATE_FORMAT),
          createdBy: 'BBBBBB',
          createdDate: dayjs(currentDate).format(DATE_TIME_FORMAT),
          lastModifiedBy: 'BBBBBB',
          lastModifiedDate: dayjs(currentDate).format(DATE_TIME_FORMAT),
          ...elemDefault,
        };

        const expected = {
          manufactureDate: currentDate,
          onServiceDate: currentDate,
          warrantyStartDate: currentDate,
          warrantyEndDate: currentDate,
          disposedDate: currentDate,
          createdDate: currentDate,
          lastModifiedDate: currentDate,
          ...returnedFromService,
        };
        axiosStub.put.mockResolvedValue({ data: returnedFromService });

        return service.update(expected).then(res => {
          expect(res).toMatchObject(expected);
        });
      });

      it('should not update a Equipment', async () => {
        axiosStub.put.mockRejectedValue(error);

        return service
          .update({})
          .then()
          .catch(err => {
            expect(err).toMatchObject(error);
          });
      });

      it('should partial update a Equipment', async () => {
        const patchObject = {
          description: 'BBBBBB',
          memo: 'BBBBBB',
          manufactureDate: dayjs(currentDate).format(DATE_FORMAT),
          onServiceDate: dayjs(currentDate).format(DATE_FORMAT),
          warrantyStartDate: dayjs(currentDate).format(DATE_FORMAT),
          warrantyEndDate: dayjs(currentDate).format(DATE_FORMAT),
          disposedDate: dayjs(currentDate).format(DATE_FORMAT),
          lastModifiedDate: dayjs(currentDate).format(DATE_TIME_FORMAT),
          ...new Equipment(),
        };
        const returnedFromService = Object.assign(patchObject, elemDefault);

        const expected = {
          manufactureDate: currentDate,
          onServiceDate: currentDate,
          warrantyStartDate: currentDate,
          warrantyEndDate: currentDate,
          disposedDate: currentDate,
          createdDate: currentDate,
          lastModifiedDate: currentDate,
          ...returnedFromService,
        };
        axiosStub.patch.mockResolvedValue({ data: returnedFromService });

        return service.partialUpdate(patchObject).then(res => {
          expect(res).toMatchObject(expected);
        });
      });

      it('should not partial update a Equipment', async () => {
        axiosStub.patch.mockRejectedValue(error);

        return service
          .partialUpdate({})
          .then()
          .catch(err => {
            expect(err).toMatchObject(error);
          });
      });

      it('should return a list of Equipment', async () => {
        const returnedFromService = {
          tag: 'BBBBBB',
          description: 'BBBBBB',
          modelNumber: 'BBBBBB',
          serialNumber: 'BBBBBB',
          memo: 'BBBBBB',
          manufactureDate: dayjs(currentDate).format(DATE_FORMAT),
          dimension: 'BBBBBB',
          grossWeight: 'BBBBBB',
          onServiceDate: dayjs(currentDate).format(DATE_FORMAT),
          ehssCritical: true,
          regulatory: true,
          warrantyStartDate: dayjs(currentDate).format(DATE_FORMAT),
          warrantyEndDate: dayjs(currentDate).format(DATE_FORMAT),
          disposedDate: dayjs(currentDate).format(DATE_FORMAT),
          createdBy: 'BBBBBB',
          createdDate: dayjs(currentDate).format(DATE_TIME_FORMAT),
          lastModifiedBy: 'BBBBBB',
          lastModifiedDate: dayjs(currentDate).format(DATE_TIME_FORMAT),
          ...elemDefault,
        };
        const expected = {
          manufactureDate: currentDate,
          onServiceDate: currentDate,
          warrantyStartDate: currentDate,
          warrantyEndDate: currentDate,
          disposedDate: currentDate,
          createdDate: currentDate,
          lastModifiedDate: currentDate,
          ...returnedFromService,
        };
        axiosStub.get.mockResolvedValue([returnedFromService]);
        return service.retrieve({ sort: {}, page: 0, size: 10 }).then(res => {
          expect(res).toContainEqual(expected);
        });
      });

      it('should not return a list of Equipment', async () => {
        axiosStub.get.mockRejectedValue(error);

        return service
          .retrieve()
          .then()
          .catch(err => {
            expect(err).toMatchObject(error);
          });
      });

      it('should delete a Equipment', async () => {
        axiosStub.delete.mockResolvedValue({ ok: true });
        return service.delete(123).then(res => {
          expect(res.ok).toBeTruthy();
        });
      });

      it('should not delete a Equipment', async () => {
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
