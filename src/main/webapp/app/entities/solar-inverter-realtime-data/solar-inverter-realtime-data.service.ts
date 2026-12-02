import axios from 'axios';

import { type ISolarInverterRealtimeData } from '@/shared/model/solar-inverter-realtime-data.model';
import buildPaginationQueryOpts from '@/shared/sort/sorts';

const baseApiUrl = 'api/solar-inverter-realtime-data';

export default class SolarInverterRealtimeDataService {
  find(id: number): Promise<ISolarInverterRealtimeData> {
    return new Promise<ISolarInverterRealtimeData>((resolve, reject) => {
      axios
        .get(`${baseApiUrl}/${id}`)
        .then(res => {
          resolve(res.data);
        })
        .catch(err => {
          reject(err);
        });
    });
  }

  retrieve(paginationQuery?: any): Promise<any> {
    return new Promise<any>((resolve, reject) => {
      axios
        .get(`${baseApiUrl}?${buildPaginationQueryOpts(paginationQuery)}`)
        .then(res => {
          resolve(res);
        })
        .catch(err => {
          reject(err);
        });
    });
  }

  delete(id: number): Promise<any> {
    return new Promise<any>((resolve, reject) => {
      axios
        .delete(`${baseApiUrl}/${id}`)
        .then(res => {
          resolve(res);
        })
        .catch(err => {
          reject(err);
        });
    });
  }

  create(entity: ISolarInverterRealtimeData): Promise<ISolarInverterRealtimeData> {
    return new Promise<ISolarInverterRealtimeData>((resolve, reject) => {
      axios
        .post(baseApiUrl, entity)
        .then(res => {
          resolve(res.data);
        })
        .catch(err => {
          reject(err);
        });
    });
  }

  update(entity: ISolarInverterRealtimeData): Promise<ISolarInverterRealtimeData> {
    return new Promise<ISolarInverterRealtimeData>((resolve, reject) => {
      axios
        .put(`${baseApiUrl}/${entity.id}`, entity)
        .then(res => {
          resolve(res.data);
        })
        .catch(err => {
          reject(err);
        });
    });
  }

  partialUpdate(entity: ISolarInverterRealtimeData): Promise<ISolarInverterRealtimeData> {
    return new Promise<ISolarInverterRealtimeData>((resolve, reject) => {
      axios
        .patch(`${baseApiUrl}/${entity.id}`, entity)
        .then(res => {
          resolve(res.data);
        })
        .catch(err => {
          reject(err);
        });
    });
  }
}
