import { beforeEach, describe, expect, it, vi } from 'vitest';

import axios from 'axios';
import dayjs from 'dayjs';

import { DATE_TIME_FORMAT } from '@/shared/composables/date-format';
import { DoorAccessEvent } from '@/shared/model/door-access-event.model';

import DoorAccessEventService from './door-access-event.service';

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
  describe('DoorAccessEvent Service', () => {
    let service: DoorAccessEventService;
    let elemDefault;
    let currentDate: Date;

    beforeEach(() => {
      service = new DoorAccessEventService();
      currentDate = new Date();
      elemDefault = new DoorAccessEvent(
        123,
        'AAAAAAA',
        'AAAAAAA',
        currentDate,
        'AAAAAAA',
        'AAAAAAA',
        'AAAAAAA',
        'AAAAAAA',
        'AAAAAAA',
        'AAAAAAA',
        'AAAAAAA',
        'AAAAAAA',
        'AAAAAAA',
        'AAAAAAA',
        'AAAAAAA',
        'AAAAAAA',
        'AAAAAAA',
        false,
        currentDate,
        false,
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
          eventTime: dayjs(currentDate).format(DATE_TIME_FORMAT),
          receiveTime: dayjs(currentDate).format(DATE_TIME_FORMAT),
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

      it('should create a DoorAccessEvent', async () => {
        const returnedFromService = {
          id: 123,
          eventTime: dayjs(currentDate).format(DATE_TIME_FORMAT),
          receiveTime: dayjs(currentDate).format(DATE_TIME_FORMAT),
          createdDate: dayjs(currentDate).format(DATE_TIME_FORMAT),
          lastModifiedDate: dayjs(currentDate).format(DATE_TIME_FORMAT),
          ...elemDefault,
        };
        const expected = {
          eventTime: currentDate,
          receiveTime: currentDate,
          createdDate: currentDate,
          lastModifiedDate: currentDate,
          ...returnedFromService,
        };

        axiosStub.post.mockResolvedValue({ data: returnedFromService });
        return service.create({}).then(res => {
          expect(res).toMatchObject(expected);
        });
      });

      it('should not create a DoorAccessEvent', async () => {
        axiosStub.post.mockRejectedValue(error);

        return service
          .create({})
          .then()
          .catch(err => {
            expect(err).toMatchObject(error);
          });
      });

      it('should update a DoorAccessEvent', async () => {
        const returnedFromService = {
          eventId: 'BBBBBB',
          eventName: 'BBBBBB',
          eventTime: dayjs(currentDate).format(DATE_TIME_FORMAT),
          personId: 'BBBBBB',
          cardNo: 'BBBBBB',
          personName: 'BBBBBB',
          orgIndexCode: 'BBBBBB',
          orgName: 'BBBBBB',
          doorName: 'BBBBBB',
          doorIndexCode: 'BBBBBB',
          doorRegionIndexCode: 'BBBBBB',
          eventType: 'BBBBBB',
          readerDevIndexCode: 'BBBBBB',
          readerDevName: 'BBBBBB',
          devIndexCode: 'BBBBBB',
          jobNo: 'BBBBBB',
          alarm: true,
          receiveTime: dayjs(currentDate).format(DATE_TIME_FORMAT),
          eventAlarm: true,
          inAndOutType: 'BBBBBB',
          createdBy: 'BBBBBB',
          createdDate: dayjs(currentDate).format(DATE_TIME_FORMAT),
          lastModifiedBy: 'BBBBBB',
          lastModifiedDate: dayjs(currentDate).format(DATE_TIME_FORMAT),
          ...elemDefault,
        };

        const expected = {
          eventTime: currentDate,
          receiveTime: currentDate,
          createdDate: currentDate,
          lastModifiedDate: currentDate,
          ...returnedFromService,
        };
        axiosStub.put.mockResolvedValue({ data: returnedFromService });

        return service.update(expected).then(res => {
          expect(res).toMatchObject(expected);
        });
      });

      it('should not update a DoorAccessEvent', async () => {
        axiosStub.put.mockRejectedValue(error);

        return service
          .update({})
          .then()
          .catch(err => {
            expect(err).toMatchObject(error);
          });
      });

      it('should partial update a DoorAccessEvent', async () => {
        const patchObject = {
          eventId: 'BBBBBB',
          eventName: 'BBBBBB',
          eventTime: dayjs(currentDate).format(DATE_TIME_FORMAT),
          cardNo: 'BBBBBB',
          orgName: 'BBBBBB',
          doorName: 'BBBBBB',
          doorIndexCode: 'BBBBBB',
          readerDevIndexCode: 'BBBBBB',
          devIndexCode: 'BBBBBB',
          alarm: true,
          inAndOutType: 'BBBBBB',
          createdBy: 'BBBBBB',
          ...new DoorAccessEvent(),
        };
        const returnedFromService = Object.assign(patchObject, elemDefault);

        const expected = {
          eventTime: currentDate,
          receiveTime: currentDate,
          createdDate: currentDate,
          lastModifiedDate: currentDate,
          ...returnedFromService,
        };
        axiosStub.patch.mockResolvedValue({ data: returnedFromService });

        return service.partialUpdate(patchObject).then(res => {
          expect(res).toMatchObject(expected);
        });
      });

      it('should not partial update a DoorAccessEvent', async () => {
        axiosStub.patch.mockRejectedValue(error);

        return service
          .partialUpdate({})
          .then()
          .catch(err => {
            expect(err).toMatchObject(error);
          });
      });

      it('should return a list of DoorAccessEvent', async () => {
        const returnedFromService = {
          eventId: 'BBBBBB',
          eventName: 'BBBBBB',
          eventTime: dayjs(currentDate).format(DATE_TIME_FORMAT),
          personId: 'BBBBBB',
          cardNo: 'BBBBBB',
          personName: 'BBBBBB',
          orgIndexCode: 'BBBBBB',
          orgName: 'BBBBBB',
          doorName: 'BBBBBB',
          doorIndexCode: 'BBBBBB',
          doorRegionIndexCode: 'BBBBBB',
          eventType: 'BBBBBB',
          readerDevIndexCode: 'BBBBBB',
          readerDevName: 'BBBBBB',
          devIndexCode: 'BBBBBB',
          jobNo: 'BBBBBB',
          alarm: true,
          receiveTime: dayjs(currentDate).format(DATE_TIME_FORMAT),
          eventAlarm: true,
          inAndOutType: 'BBBBBB',
          createdBy: 'BBBBBB',
          createdDate: dayjs(currentDate).format(DATE_TIME_FORMAT),
          lastModifiedBy: 'BBBBBB',
          lastModifiedDate: dayjs(currentDate).format(DATE_TIME_FORMAT),
          ...elemDefault,
        };
        const expected = {
          eventTime: currentDate,
          receiveTime: currentDate,
          createdDate: currentDate,
          lastModifiedDate: currentDate,
          ...returnedFromService,
        };
        axiosStub.get.mockResolvedValue([returnedFromService]);
        return service.retrieve({ sort: {}, page: 0, size: 10 }).then(res => {
          expect(res).toContainEqual(expected);
        });
      });

      it('should not return a list of DoorAccessEvent', async () => {
        axiosStub.get.mockRejectedValue(error);

        return service
          .retrieve()
          .then()
          .catch(err => {
            expect(err).toMatchObject(error);
          });
      });

      it('should delete a DoorAccessEvent', async () => {
        axiosStub.delete.mockResolvedValue({ ok: true });
        return service.delete(123).then(res => {
          expect(res.ok).toBeTruthy();
        });
      });

      it('should not delete a DoorAccessEvent', async () => {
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
