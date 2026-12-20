import { beforeEach, describe, expect, it, vi } from 'vitest';

import axios from 'axios';
import dayjs from 'dayjs';

import { DATE_TIME_FORMAT } from '@/shared/composables/date-format';
import { EquipmentMaintenancePlan } from '@/shared/model/equipment-maintenance-plan.model';

import EquipmentMaintenancePlanService from './equipment-maintenance-plan.service';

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
  describe('EquipmentMaintenancePlan Service', () => {
    let service: EquipmentMaintenancePlanService;
    let elemDefault;
    let currentDate: Date;

    beforeEach(() => {
      service = new EquipmentMaintenancePlanService();
      currentDate = new Date();
      elemDefault = new EquipmentMaintenancePlan(
        123,
        'AAAAAAA',
        'AAAAAAA',
        'INSPECTION',
        'DRAFT',
        'SCHEDULED',
        'LOW',
        currentDate,
        currentDate,
        currentDate,
        'AAAAAAA',
        0,
        0,
        0,
        'HOURS',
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
          plannedStart: dayjs(currentDate).format(DATE_TIME_FORMAT),
          plannedFinish: dayjs(currentDate).format(DATE_TIME_FORMAT),
          triggeredAt: dayjs(currentDate).format(DATE_TIME_FORMAT),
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

      it('should create a EquipmentMaintenancePlan', async () => {
        const returnedFromService = {
          id: 123,
          plannedStart: dayjs(currentDate).format(DATE_TIME_FORMAT),
          plannedFinish: dayjs(currentDate).format(DATE_TIME_FORMAT),
          triggeredAt: dayjs(currentDate).format(DATE_TIME_FORMAT),
          createdDate: dayjs(currentDate).format(DATE_TIME_FORMAT),
          lastModifiedDate: dayjs(currentDate).format(DATE_TIME_FORMAT),
          ...elemDefault,
        };
        const expected = {
          plannedStart: currentDate,
          plannedFinish: currentDate,
          triggeredAt: currentDate,
          createdDate: currentDate,
          lastModifiedDate: currentDate,
          ...returnedFromService,
        };

        axiosStub.post.mockResolvedValue({ data: returnedFromService });
        return service.create({}).then(res => {
          expect(res).toMatchObject(expected);
        });
      });

      it('should not create a EquipmentMaintenancePlan', async () => {
        axiosStub.post.mockRejectedValue(error);

        return service
          .create({})
          .then()
          .catch(err => {
            expect(err).toMatchObject(error);
          });
      });

      it('should update a EquipmentMaintenancePlan', async () => {
        const returnedFromService = {
          planCode: 'BBBBBB',
          title: 'BBBBBB',
          planType: 'BBBBBB',
          status: 'BBBBBB',
          triggerSource: 'BBBBBB',
          priority: 'BBBBBB',
          plannedStart: dayjs(currentDate).format(DATE_TIME_FORMAT),
          plannedFinish: dayjs(currentDate).format(DATE_TIME_FORMAT),
          triggeredAt: dayjs(currentDate).format(DATE_TIME_FORMAT),
          triggerDescription: 'BBBBBB',
          triggerValue: 1,
          estimatedDurationHours: 1,
          recurrenceValue: 1,
          recurrenceUnit: 'BBBBBB',
          memo: 'BBBBBB',
          createdBy: 'BBBBBB',
          createdDate: dayjs(currentDate).format(DATE_TIME_FORMAT),
          lastModifiedBy: 'BBBBBB',
          lastModifiedDate: dayjs(currentDate).format(DATE_TIME_FORMAT),
          ...elemDefault,
        };

        const expected = {
          plannedStart: currentDate,
          plannedFinish: currentDate,
          triggeredAt: currentDate,
          createdDate: currentDate,
          lastModifiedDate: currentDate,
          ...returnedFromService,
        };
        axiosStub.put.mockResolvedValue({ data: returnedFromService });

        return service.update(expected).then(res => {
          expect(res).toMatchObject(expected);
        });
      });

      it('should not update a EquipmentMaintenancePlan', async () => {
        axiosStub.put.mockRejectedValue(error);

        return service
          .update({})
          .then()
          .catch(err => {
            expect(err).toMatchObject(error);
          });
      });

      it('should partial update a EquipmentMaintenancePlan', async () => {
        const patchObject = {
          planCode: 'BBBBBB',
          title: 'BBBBBB',
          planType: 'BBBBBB',
          plannedFinish: dayjs(currentDate).format(DATE_TIME_FORMAT),
          triggeredAt: dayjs(currentDate).format(DATE_TIME_FORMAT),
          createdBy: 'BBBBBB',
          createdDate: dayjs(currentDate).format(DATE_TIME_FORMAT),
          ...new EquipmentMaintenancePlan(),
        };
        const returnedFromService = Object.assign(patchObject, elemDefault);

        const expected = {
          plannedStart: currentDate,
          plannedFinish: currentDate,
          triggeredAt: currentDate,
          createdDate: currentDate,
          lastModifiedDate: currentDate,
          ...returnedFromService,
        };
        axiosStub.patch.mockResolvedValue({ data: returnedFromService });

        return service.partialUpdate(patchObject).then(res => {
          expect(res).toMatchObject(expected);
        });
      });

      it('should not partial update a EquipmentMaintenancePlan', async () => {
        axiosStub.patch.mockRejectedValue(error);

        return service
          .partialUpdate({})
          .then()
          .catch(err => {
            expect(err).toMatchObject(error);
          });
      });

      it('should return a list of EquipmentMaintenancePlan', async () => {
        const returnedFromService = {
          planCode: 'BBBBBB',
          title: 'BBBBBB',
          planType: 'BBBBBB',
          status: 'BBBBBB',
          triggerSource: 'BBBBBB',
          priority: 'BBBBBB',
          plannedStart: dayjs(currentDate).format(DATE_TIME_FORMAT),
          plannedFinish: dayjs(currentDate).format(DATE_TIME_FORMAT),
          triggeredAt: dayjs(currentDate).format(DATE_TIME_FORMAT),
          triggerDescription: 'BBBBBB',
          triggerValue: 1,
          estimatedDurationHours: 1,
          recurrenceValue: 1,
          recurrenceUnit: 'BBBBBB',
          memo: 'BBBBBB',
          createdBy: 'BBBBBB',
          createdDate: dayjs(currentDate).format(DATE_TIME_FORMAT),
          lastModifiedBy: 'BBBBBB',
          lastModifiedDate: dayjs(currentDate).format(DATE_TIME_FORMAT),
          ...elemDefault,
        };
        const expected = {
          plannedStart: currentDate,
          plannedFinish: currentDate,
          triggeredAt: currentDate,
          createdDate: currentDate,
          lastModifiedDate: currentDate,
          ...returnedFromService,
        };
        axiosStub.get.mockResolvedValue([returnedFromService]);
        return service.retrieve().then(res => {
          expect(res).toContainEqual(expected);
        });
      });

      it('should not return a list of EquipmentMaintenancePlan', async () => {
        axiosStub.get.mockRejectedValue(error);

        return service
          .retrieve()
          .then()
          .catch(err => {
            expect(err).toMatchObject(error);
          });
      });

      it('should delete a EquipmentMaintenancePlan', async () => {
        axiosStub.delete.mockResolvedValue({ ok: true });
        return service.delete(123).then(res => {
          expect(res.ok).toBeTruthy();
        });
      });

      it('should not delete a EquipmentMaintenancePlan', async () => {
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
