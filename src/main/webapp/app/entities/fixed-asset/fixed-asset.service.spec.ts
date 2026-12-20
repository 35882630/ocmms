import { beforeEach, describe, expect, it, vi } from 'vitest';

import axios from 'axios';
import dayjs from 'dayjs';

import { DATE_FORMAT, DATE_TIME_FORMAT } from '@/shared/composables/date-format';
import { FixedAsset } from '@/shared/model/fixed-asset.model';

import FixedAssetService from './fixed-asset.service';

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
  describe('FixedAsset Service', () => {
    let service: FixedAssetService;
    let elemDefault;
    let currentDate: Date;

    beforeEach(() => {
      service = new FixedAssetService();
      currentDate = new Date();
      elemDefault = new FixedAsset(
        123,
        'AAAAAAA',
        'AAAAAAA',
        'AAAAAAA',
        currentDate,
        currentDate,
        0,
        0,
        'AAAAAAA',
        'AAAAAAA',
        'AAAAAAA',
        'AAAAAAA',
        'AAAAAAA',
        'AAAAAAA',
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
          acquiredDate: dayjs(currentDate).format(DATE_FORMAT),
          capitalizedDate: dayjs(currentDate).format(DATE_FORMAT),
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

      it('should create a FixedAsset', async () => {
        const returnedFromService = {
          id: 123,
          acquiredDate: dayjs(currentDate).format(DATE_FORMAT),
          capitalizedDate: dayjs(currentDate).format(DATE_FORMAT),
          disposedDate: dayjs(currentDate).format(DATE_FORMAT),
          createdDate: dayjs(currentDate).format(DATE_TIME_FORMAT),
          lastModifiedDate: dayjs(currentDate).format(DATE_TIME_FORMAT),
          ...elemDefault,
        };
        const expected = {
          acquiredDate: currentDate,
          capitalizedDate: currentDate,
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

      it('should not create a FixedAsset', async () => {
        axiosStub.post.mockRejectedValue(error);

        return service
          .create({})
          .then()
          .catch(err => {
            expect(err).toMatchObject(error);
          });
      });

      it('should update a FixedAsset', async () => {
        const returnedFromService = {
          assetCode: 'BBBBBB',
          description: 'BBBBBB',
          localDescription: 'BBBBBB',
          acquiredDate: dayjs(currentDate).format(DATE_FORMAT),
          capitalizedDate: dayjs(currentDate).format(DATE_FORMAT),
          capitalizedValue: 1,
          depreciationYear: 1,
          projectNumber: 'BBBBBB',
          contract: 'BBBBBB',
          department: 'BBBBBB',
          location: 'BBBBBB',
          room: 'BBBBBB',
          memo: 'BBBBBB',
          disposedDate: dayjs(currentDate).format(DATE_FORMAT),
          createdBy: 'BBBBBB',
          createdDate: dayjs(currentDate).format(DATE_TIME_FORMAT),
          lastModifiedBy: 'BBBBBB',
          lastModifiedDate: dayjs(currentDate).format(DATE_TIME_FORMAT),
          ...elemDefault,
        };

        const expected = {
          acquiredDate: currentDate,
          capitalizedDate: currentDate,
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

      it('should not update a FixedAsset', async () => {
        axiosStub.put.mockRejectedValue(error);

        return service
          .update({})
          .then()
          .catch(err => {
            expect(err).toMatchObject(error);
          });
      });

      it('should partial update a FixedAsset', async () => {
        const patchObject = {
          description: 'BBBBBB',
          localDescription: 'BBBBBB',
          acquiredDate: dayjs(currentDate).format(DATE_FORMAT),
          capitalizedValue: 1,
          depreciationYear: 1,
          contract: 'BBBBBB',
          department: 'BBBBBB',
          room: 'BBBBBB',
          memo: 'BBBBBB',
          createdBy: 'BBBBBB',
          lastModifiedDate: dayjs(currentDate).format(DATE_TIME_FORMAT),
          ...new FixedAsset(),
        };
        const returnedFromService = Object.assign(patchObject, elemDefault);

        const expected = {
          acquiredDate: currentDate,
          capitalizedDate: currentDate,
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

      it('should not partial update a FixedAsset', async () => {
        axiosStub.patch.mockRejectedValue(error);

        return service
          .partialUpdate({})
          .then()
          .catch(err => {
            expect(err).toMatchObject(error);
          });
      });

      it('should return a list of FixedAsset', async () => {
        const returnedFromService = {
          assetCode: 'BBBBBB',
          description: 'BBBBBB',
          localDescription: 'BBBBBB',
          acquiredDate: dayjs(currentDate).format(DATE_FORMAT),
          capitalizedDate: dayjs(currentDate).format(DATE_FORMAT),
          capitalizedValue: 1,
          depreciationYear: 1,
          projectNumber: 'BBBBBB',
          contract: 'BBBBBB',
          department: 'BBBBBB',
          location: 'BBBBBB',
          room: 'BBBBBB',
          memo: 'BBBBBB',
          disposedDate: dayjs(currentDate).format(DATE_FORMAT),
          createdBy: 'BBBBBB',
          createdDate: dayjs(currentDate).format(DATE_TIME_FORMAT),
          lastModifiedBy: 'BBBBBB',
          lastModifiedDate: dayjs(currentDate).format(DATE_TIME_FORMAT),
          ...elemDefault,
        };
        const expected = {
          acquiredDate: currentDate,
          capitalizedDate: currentDate,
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

      it('should not return a list of FixedAsset', async () => {
        axiosStub.get.mockRejectedValue(error);

        return service
          .retrieve()
          .then()
          .catch(err => {
            expect(err).toMatchObject(error);
          });
      });

      it('should delete a FixedAsset', async () => {
        axiosStub.delete.mockResolvedValue({ ok: true });
        return service.delete(123).then(res => {
          expect(res.ok).toBeTruthy();
        });
      });

      it('should not delete a FixedAsset', async () => {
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
