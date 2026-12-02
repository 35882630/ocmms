import { beforeEach, describe, expect, it, vi } from 'vitest';

import axios from 'axios';

import { MaterialInventory } from '@/shared/model/material-inventory.model';

import MaterialInventoryService from './material-inventory.service';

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
  describe('MaterialInventory Service', () => {
    let service: MaterialInventoryService;
    let elemDefault;

    beforeEach(() => {
      service = new MaterialInventoryService();
      elemDefault = new MaterialInventory(
        123,
        0,
        0,
        0,
        0,
        0,
        0,
        0,
        false,
        'AAAAAAA',
        'AAAAAAA',
        false,
        'AAAAAAA',
        'AAAAAAA',
        false,
        'AAAAAAA',
        0,
        0,
        0,
        0,
        0,
      );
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

      it('should create a MaterialInventory', async () => {
        const returnedFromService = { id: 123, ...elemDefault };
        const expected = { ...returnedFromService };

        axiosStub.post.mockResolvedValue({ data: returnedFromService });
        return service.create({}).then(res => {
          expect(res).toMatchObject(expected);
        });
      });

      it('should not create a MaterialInventory', async () => {
        axiosStub.post.mockRejectedValue(error);

        return service
          .create({})
          .then()
          .catch(err => {
            expect(err).toMatchObject(error);
          });
      });

      it('should update a MaterialInventory', async () => {
        const returnedFromService = {
          totalInstocked: 1,
          currentStock: 1,
          availableStock: 1,
          minStock: 1,
          maxStock: 1,
          reorderStock: 1,
          shelfLifeDay: 1,
          useLife: true,
          code: 'BBBBBB',
          name: 'BBBBBB',
          criticalPart: true,
          shortDescription: 'BBBBBB',
          longDescription: 'BBBBBB',
          hazardousMaterial: true,
          instockRequirement: 'BBBBBB',
          totalOutstocked: 1,
          avgUnitPrice: 1,
          safetyStock: 1,
          onOrderQuantity: 1,
          toOrderQuantity: 1,
          ...elemDefault,
        };

        const expected = { ...returnedFromService };
        axiosStub.put.mockResolvedValue({ data: returnedFromService });

        return service.update(expected).then(res => {
          expect(res).toMatchObject(expected);
        });
      });

      it('should not update a MaterialInventory', async () => {
        axiosStub.put.mockRejectedValue(error);

        return service
          .update({})
          .then()
          .catch(err => {
            expect(err).toMatchObject(error);
          });
      });

      it('should partial update a MaterialInventory', async () => {
        const patchObject = {
          totalInstocked: 1,
          currentStock: 1,
          availableStock: 1,
          maxStock: 1,
          reorderStock: 1,
          shelfLifeDay: 1,
          useLife: true,
          code: 'BBBBBB',
          totalOutstocked: 1,
          onOrderQuantity: 1,
          toOrderQuantity: 1,
          ...new MaterialInventory(),
        };
        const returnedFromService = Object.assign(patchObject, elemDefault);

        const expected = { ...returnedFromService };
        axiosStub.patch.mockResolvedValue({ data: returnedFromService });

        return service.partialUpdate(patchObject).then(res => {
          expect(res).toMatchObject(expected);
        });
      });

      it('should not partial update a MaterialInventory', async () => {
        axiosStub.patch.mockRejectedValue(error);

        return service
          .partialUpdate({})
          .then()
          .catch(err => {
            expect(err).toMatchObject(error);
          });
      });

      it('should return a list of MaterialInventory', async () => {
        const returnedFromService = {
          totalInstocked: 1,
          currentStock: 1,
          availableStock: 1,
          minStock: 1,
          maxStock: 1,
          reorderStock: 1,
          shelfLifeDay: 1,
          useLife: true,
          code: 'BBBBBB',
          name: 'BBBBBB',
          criticalPart: true,
          shortDescription: 'BBBBBB',
          longDescription: 'BBBBBB',
          hazardousMaterial: true,
          instockRequirement: 'BBBBBB',
          totalOutstocked: 1,
          avgUnitPrice: 1,
          safetyStock: 1,
          onOrderQuantity: 1,
          toOrderQuantity: 1,
          ...elemDefault,
        };
        const expected = { ...returnedFromService };
        axiosStub.get.mockResolvedValue([returnedFromService]);
        return service.retrieve({ sort: {}, page: 0, size: 10 }).then(res => {
          expect(res).toContainEqual(expected);
        });
      });

      it('should not return a list of MaterialInventory', async () => {
        axiosStub.get.mockRejectedValue(error);

        return service
          .retrieve()
          .then()
          .catch(err => {
            expect(err).toMatchObject(error);
          });
      });

      it('should delete a MaterialInventory', async () => {
        axiosStub.delete.mockResolvedValue({ ok: true });
        return service.delete(123).then(res => {
          expect(res.ok).toBeTruthy();
        });
      });

      it('should not delete a MaterialInventory', async () => {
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
