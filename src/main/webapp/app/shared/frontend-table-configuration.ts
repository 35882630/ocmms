import axios from 'axios';

export interface FrontendTableColumn {
  id: number;
  entityRoute: string;
  tableName: string;
  fieldName: string;
  displayField: string;
  sortField: string;
  labelKey: string;
  canSort: boolean;
  sortable: boolean;
  defaultVisible: boolean;
  width: number;
  displayOrder: number;
}

export async function getFrontendTableColumns(route: string): Promise<FrontendTableColumn[]> {
  const response = await axios.get<FrontendTableColumn[]>('api/frontend-table-columns', { params: { route } });
  if (!response) throw new Error('Unable to load table configuration');
  return response.data;
}
