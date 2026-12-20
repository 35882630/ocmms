import { beforeEach, describe, expect, it, vi } from 'vitest';

import axios from 'axios';
import dayjs from 'dayjs';

import { DATE_TIME_FORMAT } from '@/shared/composables/date-format';
import { RfidTag } from '@/shared/model/rfid-tag.model';

import RfidTagService from './rfid-tag.service';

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
  describe('RfidTag Service', () => {
    let service: RfidTagService;
    let elemDefault;
    let currentDate: Date;

    beforeEach(() => {
      service = new RfidTagService();
      currentDate = new Date();
      elemDefault = new RfidTag(
        123,
        'AAAAAAA',
        'AAAAAAA',
        'UHF',
        'MATERIAL',
        'AAAAAAA',
        'AAAAAAA',
        'ACTIVE',
        'UNKNOWN',
        currentDate,
        currentDate,
        0,
        'INVENTORY',
        'AAAAAAA',
        currentDate,
        'AAAAAAA',
        currentDate,
      );
    });

    describe('Service methods', () => {
      it('should find an element', async () => {
        const returnedFromService = {
          registeredAt: dayjs(currentDate).format(DATE_TIME_FORMAT),
          lastSeenAt: dayjs(currentDate).format(DATE_TIME_FORMAT),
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

      it('should create a RfidTag', async () => {
        const returnedFromService = {
          id: 123,
          registeredAt: dayjs(currentDate).format(DATE_TIME_FORMAT),
          lastSeenAt: dayjs(currentDate).format(DATE_TIME_FORMAT),
          createdDate: dayjs(currentDate).format(DATE_TIME_FORMAT),
          lastModifiedDate: dayjs(currentDate).format(DATE_TIME_FORMAT),
          ...elemDefault,
        };
        const expected = {
          registeredAt: currentDate,
          lastSeenAt: currentDate,
          createdDate: currentDate,
          lastModifiedDate: currentDate,
          ...returnedFromService,
        };

        axiosStub.post.mockResolvedValue({ data: returnedFromService });
        return service.create({}).then(res => {
          expect(res).toMatchObject(expected);
        });
      });

      it('should not create a RfidTag', async () => {
        axiosStub.post.mockRejectedValue(error);

        return service
          .create({})
          .then()
          .catch(err => {
            expect(err).toMatchObject(error);
          });
      });

      it('should update a RfidTag', async () => {
        const returnedFromService = {
          tagUid: 'BBBBBB',
          tid: 'BBBBBB',
          tagType: 'BBBBBB',
          goodsType: 'BBBBBB',
          goodsCode: 'BBBBBB',
          goodsName: 'BBBBBB',
          tagStatus: 'BBBBBB',
          trackingStatus: 'BBBBBB',
          registeredAt: dayjs(currentDate).format(DATE_TIME_FORMAT),
          lastSeenAt: dayjs(currentDate).format(DATE_TIME_FORMAT),
          lastSignalStrength: 1,
          lastEventType: 'BBBBBB',
          createdBy: 'BBBBBB',
          createdDate: dayjs(currentDate).format(DATE_TIME_FORMAT),
          lastModifiedBy: 'BBBBBB',
          lastModifiedDate: dayjs(currentDate).format(DATE_TIME_FORMAT),
          ...elemDefault,
        };

        const expected = {
          registeredAt: currentDate,
          lastSeenAt: currentDate,
          createdDate: currentDate,
          lastModifiedDate: currentDate,
          ...returnedFromService,
        };
        axiosStub.put.mockResolvedValue({ data: returnedFromService });

        return service.update(expected).then(res => {
          expect(res).toMatchObject(expected);
        });
      });

      it('should not update a RfidTag', async () => {
        axiosStub.put.mockRejectedValue(error);

        return service
          .update({})
          .then()
          .catch(err => {
            expect(err).toMatchObject(error);
          });
      });

      it('should partial update a RfidTag', async () => {
        const patchObject = {
          tagUid: 'BBBBBB',
          tid: 'BBBBBB',
          goodsCode: 'BBBBBB',
          goodsName: 'BBBBBB',
          tagStatus: 'BBBBBB',
          trackingStatus: 'BBBBBB',
          registeredAt: dayjs(currentDate).format(DATE_TIME_FORMAT),
          createdDate: dayjs(currentDate).format(DATE_TIME_FORMAT),
          lastModifiedBy: 'BBBBBB',
          ...new RfidTag(),
        };
        const returnedFromService = Object.assign(patchObject, elemDefault);

        const expected = {
          registeredAt: currentDate,
          lastSeenAt: currentDate,
          createdDate: currentDate,
          lastModifiedDate: currentDate,
          ...returnedFromService,
        };
        axiosStub.patch.mockResolvedValue({ data: returnedFromService });

        return service.partialUpdate(patchObject).then(res => {
          expect(res).toMatchObject(expected);
        });
      });

      it('should not partial update a RfidTag', async () => {
        axiosStub.patch.mockRejectedValue(error);

        return service
          .partialUpdate({})
          .then()
          .catch(err => {
            expect(err).toMatchObject(error);
          });
      });

      it('should return a list of RfidTag', async () => {
        const returnedFromService = {
          tagUid: 'BBBBBB',
          tid: 'BBBBBB',
          tagType: 'BBBBBB',
          goodsType: 'BBBBBB',
          goodsCode: 'BBBBBB',
          goodsName: 'BBBBBB',
          tagStatus: 'BBBBBB',
          trackingStatus: 'BBBBBB',
          registeredAt: dayjs(currentDate).format(DATE_TIME_FORMAT),
          lastSeenAt: dayjs(currentDate).format(DATE_TIME_FORMAT),
          lastSignalStrength: 1,
          lastEventType: 'BBBBBB',
          createdBy: 'BBBBBB',
          createdDate: dayjs(currentDate).format(DATE_TIME_FORMAT),
          lastModifiedBy: 'BBBBBB',
          lastModifiedDate: dayjs(currentDate).format(DATE_TIME_FORMAT),
          ...elemDefault,
        };
        const expected = {
          registeredAt: currentDate,
          lastSeenAt: currentDate,
          createdDate: currentDate,
          lastModifiedDate: currentDate,
          ...returnedFromService,
        };
        axiosStub.get.mockResolvedValue([returnedFromService]);
        return service.retrieve({ sort: {}, page: 0, size: 10 }).then(res => {
          expect(res).toContainEqual(expected);
        });
      });

      it('should not return a list of RfidTag', async () => {
        axiosStub.get.mockRejectedValue(error);

        return service
          .retrieve()
          .then()
          .catch(err => {
            expect(err).toMatchObject(error);
          });
      });

      it('should delete a RfidTag', async () => {
        axiosStub.delete.mockResolvedValue({ ok: true });
        return service.delete(123).then(res => {
          expect(res.ok).toBeTruthy();
        });
      });

      it('should not delete a RfidTag', async () => {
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
