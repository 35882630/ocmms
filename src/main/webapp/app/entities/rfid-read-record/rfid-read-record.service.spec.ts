import { beforeEach, describe, expect, it, vi } from 'vitest';

import axios from 'axios';
import dayjs from 'dayjs';

import { DATE_TIME_FORMAT } from '@/shared/composables/date-format';
import { RfidReadRecord } from '@/shared/model/rfid-read-record.model';

import RfidReadRecordService from './rfid-read-record.service';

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
  describe('RfidReadRecord Service', () => {
    let service: RfidReadRecordService;
    let elemDefault;
    let currentDate: Date;

    beforeEach(() => {
      service = new RfidReadRecordService();
      currentDate = new Date();
      elemDefault = new RfidReadRecord(
        123,
        'AAAAAAA',
        'AAAAAAA',
        'INVENTORY',
        currentDate,
        currentDate,
        0,
        0,
        0,
        'AAAAAAA',
        'RECEIVED',
        'AAAAAAA',
        'UNKNOWN',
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
          readAt: dayjs(currentDate).format(DATE_TIME_FORMAT),
          receivedAt: dayjs(currentDate).format(DATE_TIME_FORMAT),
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

      it('should create a RfidReadRecord', async () => {
        const returnedFromService = {
          id: 123,
          readAt: dayjs(currentDate).format(DATE_TIME_FORMAT),
          receivedAt: dayjs(currentDate).format(DATE_TIME_FORMAT),
          createdDate: dayjs(currentDate).format(DATE_TIME_FORMAT),
          lastModifiedDate: dayjs(currentDate).format(DATE_TIME_FORMAT),
          ...elemDefault,
        };
        const expected = {
          readAt: currentDate,
          receivedAt: currentDate,
          createdDate: currentDate,
          lastModifiedDate: currentDate,
          ...returnedFromService,
        };

        axiosStub.post.mockResolvedValue({ data: returnedFromService });
        return service.create({}).then(res => {
          expect(res).toMatchObject(expected);
        });
      });

      it('should not create a RfidReadRecord', async () => {
        axiosStub.post.mockRejectedValue(error);

        return service
          .create({})
          .then()
          .catch(err => {
            expect(err).toMatchObject(error);
          });
      });

      it('should update a RfidReadRecord', async () => {
        const returnedFromService = {
          sourceEventId: 'BBBBBB',
          tagUid: 'BBBBBB',
          eventType: 'BBBBBB',
          readAt: dayjs(currentDate).format(DATE_TIME_FORMAT),
          receivedAt: dayjs(currentDate).format(DATE_TIME_FORMAT),
          antennaNumber: 1,
          signalStrength: 1,
          frequencyMhz: 1,
          rawPayload: 'BBBBBB',
          processingStatus: 'BBBBBB',
          processingMessage: 'BBBBBB',
          trackingStatusSnapshot: 'BBBBBB',
          locationNameAtRead: 'BBBBBB',
          createdBy: 'BBBBBB',
          createdDate: dayjs(currentDate).format(DATE_TIME_FORMAT),
          lastModifiedBy: 'BBBBBB',
          lastModifiedDate: dayjs(currentDate).format(DATE_TIME_FORMAT),
          ...elemDefault,
        };

        const expected = {
          readAt: currentDate,
          receivedAt: currentDate,
          createdDate: currentDate,
          lastModifiedDate: currentDate,
          ...returnedFromService,
        };
        axiosStub.put.mockResolvedValue({ data: returnedFromService });

        return service.update(expected).then(res => {
          expect(res).toMatchObject(expected);
        });
      });

      it('should not update a RfidReadRecord', async () => {
        axiosStub.put.mockRejectedValue(error);

        return service
          .update({})
          .then()
          .catch(err => {
            expect(err).toMatchObject(error);
          });
      });

      it('should partial update a RfidReadRecord', async () => {
        const patchObject = {
          tagUid: 'BBBBBB',
          eventType: 'BBBBBB',
          signalStrength: 1,
          trackingStatusSnapshot: 'BBBBBB',
          locationNameAtRead: 'BBBBBB',
          createdDate: dayjs(currentDate).format(DATE_TIME_FORMAT),
          lastModifiedDate: dayjs(currentDate).format(DATE_TIME_FORMAT),
          ...new RfidReadRecord(),
        };
        const returnedFromService = Object.assign(patchObject, elemDefault);

        const expected = {
          readAt: currentDate,
          receivedAt: currentDate,
          createdDate: currentDate,
          lastModifiedDate: currentDate,
          ...returnedFromService,
        };
        axiosStub.patch.mockResolvedValue({ data: returnedFromService });

        return service.partialUpdate(patchObject).then(res => {
          expect(res).toMatchObject(expected);
        });
      });

      it('should not partial update a RfidReadRecord', async () => {
        axiosStub.patch.mockRejectedValue(error);

        return service
          .partialUpdate({})
          .then()
          .catch(err => {
            expect(err).toMatchObject(error);
          });
      });

      it('should return a list of RfidReadRecord', async () => {
        const returnedFromService = {
          sourceEventId: 'BBBBBB',
          tagUid: 'BBBBBB',
          eventType: 'BBBBBB',
          readAt: dayjs(currentDate).format(DATE_TIME_FORMAT),
          receivedAt: dayjs(currentDate).format(DATE_TIME_FORMAT),
          antennaNumber: 1,
          signalStrength: 1,
          frequencyMhz: 1,
          rawPayload: 'BBBBBB',
          processingStatus: 'BBBBBB',
          processingMessage: 'BBBBBB',
          trackingStatusSnapshot: 'BBBBBB',
          locationNameAtRead: 'BBBBBB',
          createdBy: 'BBBBBB',
          createdDate: dayjs(currentDate).format(DATE_TIME_FORMAT),
          lastModifiedBy: 'BBBBBB',
          lastModifiedDate: dayjs(currentDate).format(DATE_TIME_FORMAT),
          ...elemDefault,
        };
        const expected = {
          readAt: currentDate,
          receivedAt: currentDate,
          createdDate: currentDate,
          lastModifiedDate: currentDate,
          ...returnedFromService,
        };
        axiosStub.get.mockResolvedValue([returnedFromService]);
        return service.retrieve({ sort: {}, page: 0, size: 10 }).then(res => {
          expect(res).toContainEqual(expected);
        });
      });

      it('should not return a list of RfidReadRecord', async () => {
        axiosStub.get.mockRejectedValue(error);

        return service
          .retrieve()
          .then()
          .catch(err => {
            expect(err).toMatchObject(error);
          });
      });

      it('should delete a RfidReadRecord', async () => {
        axiosStub.delete.mockResolvedValue({ ok: true });
        return service.delete(123).then(res => {
          expect(res.ok).toBeTruthy();
        });
      });

      it('should not delete a RfidReadRecord', async () => {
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
