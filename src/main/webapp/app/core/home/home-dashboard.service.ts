import axios from 'axios';

export interface IHomeNotice {
  id: number;
  message: string | null;
  messageType: 'ALARM' | 'NOTICE';
  createdDate: Date | string | null;
}

export interface IHomeTask {
  id: number;
  taskNumber: string | null;
  description: string | null;
  plannedCompletionDate: Date | string | null;
  observationStatusCode: string | null;
}

export interface IHomeApproval {
  id: number;
  stepNumber: number;
  stage: string;
  assignedAt: Date | string;
  permitNumber: string;
  permitTitle: string | null;
}

export interface IHomeDashboard {
  notices: IHomeNotice[];
  tasks: IHomeTask[];
  approvals: IHomeApproval[];
}

export interface IHomeLotoTask {
  id: string;
  name: string;
  taskDefinitionKey: string;
  createTime: Date | string;
  labelId: number;
  labelTag: string | null;
  hazardousPointIds: number[];
}

export type LotoApprovalAction = 'APPROVE' | 'REJECT';

export interface ICompleteLotoTask {
  taskId: string;
  businessId: number;
  comment: string;
  approvalAction: LotoApprovalAction;
}

export default class HomeDashboardService {
  async getPublicNotices(): Promise<IHomeNotice[]> {
    const response = await axios.get<IHomeNotice[]>('api/dashboard/home-notices');
    return response.data;
  }

  async getDashboard(): Promise<IHomeDashboard> {
    const response = await axios.get<IHomeDashboard>('api/home-dashboard');
    return response.data;
  }

  async getLotoTasks(): Promise<IHomeLotoTask[]> {
    const response = await axios.get<IHomeLotoTask[]>('api/loto/dashboard-tasks');
    return response.data;
  }

  async completeLotoTask(task: ICompleteLotoTask): Promise<void> {
    await axios.post('api/loto/complete', task);
  }
}
