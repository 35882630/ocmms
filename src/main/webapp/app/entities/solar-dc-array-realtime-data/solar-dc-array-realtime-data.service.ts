import axios from 'axios';

import { type ISolarDcArrayRealtimeData } from '@/shared/model/solar-dc-array-realtime-data.model';
import buildPaginationQueryOpts from '@/shared/sort/sorts';

const baseApiUrl = 'api/solar-dc-array-realtime-data';

export default class SolarDcArrayRealtimeDataService {
  find(id: number): Promise<ISolarDcArrayRealtimeData> {
    return new Promise<ISolarDcArrayRealtimeData>((resolve, reject) => {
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

  create(entity: ISolarDcArrayRealtimeData): Promise<ISolarDcArrayRealtimeData> {
    return new Promise<ISolarDcArrayRealtimeData>((resolve, reject) => {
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

  update(entity: ISolarDcArrayRealtimeData): Promise<ISolarDcArrayRealtimeData> {
    return new Promise<ISolarDcArrayRealtimeData>((resolve, reject) => {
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

  partialUpdate(entity: ISolarDcArrayRealtimeData): Promise<ISolarDcArrayRealtimeData> {
    return new Promise<ISolarDcArrayRealtimeData>((resolve, reject) => {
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
