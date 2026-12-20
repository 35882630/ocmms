import axios from 'axios';
import type { ComputedRef, InjectionKey } from 'vue';

export type ReportFileFormat = 'PDF' | 'XLS' | 'HTML' | 'CSV';

export interface ReportExportContext {
  canExport: ComputedRef<boolean>;
  exportItemReport: (id: number | undefined) => Promise<void> | void;
}

export const reportExportContextKey: InjectionKey<ReportExportContext> = Symbol('reportExportContext');

export const requestAllReportExport = (reportId: number, format: ReportFileFormat): Promise<Blob> =>
  axios.post<Blob>(`api/report/${reportId}/${format}`, null, { responseType: 'blob' }).then(response => response.data);

export const requestItemReportExport = (reportId: number, format: ReportFileFormat, id: number): Promise<Blob> =>
  axios.post<Blob>(`api/report/${reportId}/${format}/${id}`, null, { responseType: 'blob' }).then(response => response.data);

export const downloadReportBlob = (blob: Blob, reportName: string | null | undefined, format: ReportFileFormat): void => {
  const safeName = (reportName ?? '')
    .replace(/[<>:"/\\|?*]/g, '_')
    .replace(/[. ]+$/g, '')
    .trim();
  const fileName = `${safeName || 'entity-report'}.${format.toLowerCase()}`;
  const objectUrl = window.URL.createObjectURL(blob);
  const link = document.createElement('a');
  link.href = objectUrl;
  link.download = fileName;
  link.style.display = 'none';
  document.body.append(link);
  link.click();
  link.remove();
  window.setTimeout(() => window.URL.revokeObjectURL(objectUrl), 0);
};
