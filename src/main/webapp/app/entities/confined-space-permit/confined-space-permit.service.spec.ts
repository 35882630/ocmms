import { beforeEach, describe, expect, it, vi } from 'vitest';

import axios from 'axios';

import { ConfinedSpacePermit } from '@/shared/model/confined-space-permit.model';

import ConfinedSpacePermitService from './confined-space-permit.service';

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
  describe('ConfinedSpacePermit Service', () => {
    let service: ConfinedSpacePermitService;
    let elemDefault;

    beforeEach(() => {
      service = new ConfinedSpacePermitService();
      elemDefault = new ConfinedSpacePermit(123, 'AAAAAAA', 0, 0, 0, false, 'AAAAAAA', 'AAAAAAA', false);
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

      it('should create a ConfinedSpacePermit', async () => {
        const returnedFromService = { id: 123, ...elemDefault };
        const expected = { ...returnedFromService };

        axiosStub.post.mockResolvedValue({ data: returnedFromService });
        return service.create({}).then(res => {
          expect(res).toMatchObject(expected);
        });
      });

      it('should not create a ConfinedSpacePermit', async () => {
        axiosStub.post.mockRejectedValue(error);

        return service
          .create({})
          .then()
          .catch(err => {
            expect(err).toMatchObject(error);
          });
      });

      it('should update a ConfinedSpacePermit', async () => {
        const returnedFromService = {
          spaceDescription: 'BBBBBB',
          oxygenPercent: 1,
          combustibleGasPercentLEL: 1,
          toxicGasPpm: 1,
          ventilationProvided: true,
          attendantName: 'BBBBBB',
          rescuePlan: 'BBBBBB',
          isolationVerified: true,
          ...elemDefault,
        };

        const expected = { ...returnedFromService };
        axiosStub.put.mockResolvedValue({ data: returnedFromService });

        return service.update(expected).then(res => {
          expect(res).toMatchObject(expected);
        });
      });

      it('should not update a ConfinedSpacePermit', async () => {
        axiosStub.put.mockRejectedValue(error);

        return service
          .update({})
          .then()
          .catch(err => {
            expect(err).toMatchObject(error);
          });
      });

      it('should partial update a ConfinedSpacePermit', async () => {
        const patchObject = {
          oxygenPercent: 1,
          toxicGasPpm: 1,
          ventilationProvided: true,
          rescuePlan: 'BBBBBB',
          ...new ConfinedSpacePermit(),
        };
        const returnedFromService = Object.assign(patchObject, elemDefault);

        const expected = { ...returnedFromService };
        axiosStub.patch.mockResolvedValue({ data: returnedFromService });

        return service.partialUpdate(patchObject).then(res => {
          expect(res).toMatchObject(expected);
        });
      });

      it('should not partial update a ConfinedSpacePermit', async () => {
        axiosStub.patch.mockRejectedValue(error);

        return service
          .partialUpdate({})
          .then()
          .catch(err => {
            expect(err).toMatchObject(error);
          });
      });

      it('should return a list of ConfinedSpacePermit', async () => {
        const returnedFromService = {
          spaceDescription: 'BBBBBB',
          oxygenPercent: 1,
          combustibleGasPercentLEL: 1,
          toxicGasPpm: 1,
          ventilationProvided: true,
          attendantName: 'BBBBBB',
          rescuePlan: 'BBBBBB',
          isolationVerified: true,
          ...elemDefault,
        };
        const expected = { ...returnedFromService };
        axiosStub.get.mockResolvedValue([returnedFromService]);
        return service.retrieve({ sort: {}, page: 0, size: 10 }).then(res => {
          expect(res).toContainEqual(expected);
        });
      });

      it('should not return a list of ConfinedSpacePermit', async () => {
        axiosStub.get.mockRejectedValue(error);

        return service
          .retrieve()
          .then()
          .catch(err => {
            expect(err).toMatchObject(error);
          });
      });

      it('should delete a ConfinedSpacePermit', async () => {
        axiosStub.delete.mockResolvedValue({ ok: true });
        return service.delete(123).then(res => {
          expect(res.ok).toBeTruthy();
        });
      });

      it('should not delete a ConfinedSpacePermit', async () => {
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
