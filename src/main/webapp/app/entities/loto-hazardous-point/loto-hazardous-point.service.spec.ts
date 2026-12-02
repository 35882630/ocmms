import { beforeEach, describe, expect, it, vi } from 'vitest';

import axios from 'axios';

import { LotoHazardousPoint } from '@/shared/model/loto-hazardous-point.model';

import LotoHazardousPointService from './loto-hazardous-point.service';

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
  describe('LotoHazardousPoint Service', () => {
    let service: LotoHazardousPointService;
    let elemDefault;

    beforeEach(() => {
      service = new LotoHazardousPointService();
      elemDefault = new LotoHazardousPoint(123, 'AAAAAAA', 'AAAAAAA', 'AAAAAAA', 'AAAAAAA', 'AAAAAAA', 'AAAAAAA', 'AAAAAAA', 'DRAFT', 0);
    });

    describe('Service methods', () => {
      it('should find an element', async () => {
        const returnedFromService = { ...elemDefault };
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

      it('should create a LotoHazardousPoint', async () => {
        const returnedFromService = { id: 123, ...elemDefault };
        const expected = { ...returnedFromService };

        axiosStub.post.mockResolvedValue({ data: returnedFromService });
        return service.create({}).then(res => {
          expect(res).toMatchObject(expected);
        });
      });

      it('should not create a LotoHazardousPoint', async () => {
        axiosStub.post.mockRejectedValue(error);

        return service
          .create({})
          .then()
          .catch(err => {
            expect(err).toMatchObject(error);
          });
      });

      it('should update a LotoHazardousPoint', async () => {
        const returnedFromService = {
          location: 'BBBBBB',
          method: 'BBBBBB',
          note: 'BBBBBB',
          pointTag: 'BBBBBB',
          verification: 'BBBBBB',
          energyDimension: 'BBBBBB',
          energyRelease: 'BBBBBB',
          status: 'BBBBBB',
          version: 1,
          ...elemDefault,
        };

        const expected = { ...returnedFromService };
        axiosStub.put.mockResolvedValue({ data: returnedFromService });

        return service.update(expected).then(res => {
          expect(res).toMatchObject(expected);
        });
      });

      it('should not update a LotoHazardousPoint', async () => {
        axiosStub.put.mockRejectedValue(error);

        return service
          .update({})
          .then()
          .catch(err => {
            expect(err).toMatchObject(error);
          });
      });

      it('should partial update a LotoHazardousPoint', async () => {
        const patchObject = {
          method: 'BBBBBB',
          note: 'BBBBBB',
          pointTag: 'BBBBBB',
          verification: 'BBBBBB',
          energyRelease: 'BBBBBB',
          status: 'BBBBBB',
          version: 1,
          ...new LotoHazardousPoint(),
        };
        const returnedFromService = Object.assign(patchObject, elemDefault);

        const expected = { ...returnedFromService };
        axiosStub.patch.mockResolvedValue({ data: returnedFromService });

        return service.partialUpdate(patchObject).then(res => {
          expect(res).toMatchObject(expected);
        });
      });

      it('should not partial update a LotoHazardousPoint', async () => {
        axiosStub.patch.mockRejectedValue(error);

        return service
          .partialUpdate({})
          .then()
          .catch(err => {
            expect(err).toMatchObject(error);
          });
      });

      it('should return a list of LotoHazardousPoint', async () => {
        const returnedFromService = {
          location: 'BBBBBB',
          method: 'BBBBBB',
          note: 'BBBBBB',
          pointTag: 'BBBBBB',
          verification: 'BBBBBB',
          energyDimension: 'BBBBBB',
          energyRelease: 'BBBBBB',
          status: 'BBBBBB',
          version: 1,
          ...elemDefault,
        };
        const expected = { ...returnedFromService };
        axiosStub.get.mockResolvedValue([returnedFromService]);
        return service.retrieve({ sort: {}, page: 0, size: 10 }).then(res => {
          expect(res).toContainEqual(expected);
        });
      });

      it('should not return a list of LotoHazardousPoint', async () => {
        axiosStub.get.mockRejectedValue(error);

        return service
          .retrieve()
          .then()
          .catch(err => {
            expect(err).toMatchObject(error);
          });
      });

      it('should delete a LotoHazardousPoint', async () => {
        axiosStub.delete.mockResolvedValue({ ok: true });
        return service.delete(123).then(res => {
          expect(res.ok).toBeTruthy();
        });
      });

      it('should not delete a LotoHazardousPoint', async () => {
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
