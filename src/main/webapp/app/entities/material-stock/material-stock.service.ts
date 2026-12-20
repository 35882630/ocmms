import axios from 'axios';

import {
  type IMaterialStockBalance,
  type IMaterialStockDocument,
  type IMaterialStockDocumentRequest,
  type IMaterialStockLocation,
  type IMaterialStockLocationRequest,
} from '@/shared/model/material-stock.model';

const baseApiUrl = 'api/material-stock';

export default class MaterialStockService {
  async retrieveLocations(): Promise<IMaterialStockLocation[]> {
    const response = await axios.get<IMaterialStockLocation[]>(`${baseApiUrl}/locations`);
    return response.data;
  }

  async createLocation(location: IMaterialStockLocationRequest): Promise<IMaterialStockLocation> {
    const response = await axios.post<IMaterialStockLocation>(`${baseApiUrl}/locations`, location);
    return response.data;
  }

  async updateLocation(id: number, location: IMaterialStockLocationRequest): Promise<IMaterialStockLocation> {
    const response = await axios.put<IMaterialStockLocation>(`${baseApiUrl}/locations/${id}`, location);
    return response.data;
  }

  async deleteLocation(id: number): Promise<void> {
    await axios.delete(`${baseApiUrl}/locations/${id}`);
  }

  async retrieveBalances(): Promise<IMaterialStockBalance[]> {
    const response = await axios.get<IMaterialStockBalance[]>(`${baseApiUrl}/balances`);
    return response.data;
  }

  async retrieveDocuments(): Promise<IMaterialStockDocument[]> {
    const response = await axios.get<IMaterialStockDocument[]>(`${baseApiUrl}/documents`);
    return response.data;
  }

  async createDocument(document: IMaterialStockDocumentRequest): Promise<IMaterialStockDocument> {
    const response = await axios.post<IMaterialStockDocument>(`${baseApiUrl}/documents`, document);
    return response.data;
  }

  async updateDocument(id: number, document: IMaterialStockDocumentRequest): Promise<IMaterialStockDocument> {
    const response = await axios.put<IMaterialStockDocument>(`${baseApiUrl}/documents/${id}`, document);
    return response.data;
  }

  async deleteDocument(id: number): Promise<void> {
    await axios.delete(`${baseApiUrl}/documents/${id}`);
  }

  async postDocument(id: number): Promise<IMaterialStockDocument> {
    const response = await axios.post<IMaterialStockDocument>(`${baseApiUrl}/documents/${id}/post`);
    return response.data;
  }

  async reverseDocument(id: number): Promise<IMaterialStockDocument> {
    const response = await axios.post<IMaterialStockDocument>(`${baseApiUrl}/documents/${id}/reverse`);
    return response.data;
  }

  async reconcileMaterial(id: number, quantity: string): Promise<void> {
    await axios.post(`${baseApiUrl}/reconcile/materials/${id}`, { quantity });
  }

  async reconcileProcurement(id: number, quantity: string): Promise<void> {
    await axios.post(`${baseApiUrl}/reconcile/procurements/${id}`, { quantity });
  }
}
