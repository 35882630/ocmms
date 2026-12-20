import { type RiskLevel } from '@/shared/model/enumerations/risk-level.model';
import { type RiskLikelihood } from '@/shared/model/enumerations/risk-likelihood.model';
import { type RiskSeverity } from '@/shared/model/enumerations/risk-severity.model';
import { type IOrganizationMember } from '@/shared/model/organization-member.model';
import { type IWorkPermit } from '@/shared/model/work-permit.model';

export interface IWorkPermitRiskAnalysis {
  id?: number;
  riskNumber?: number;
  hazard?: string;
  potentialConsequence?: string;
  likelihood?: keyof typeof RiskLikelihood;
  severity?: keyof typeof RiskSeverity;
  initialRiskLevel?: keyof typeof RiskLevel;
  controlMeasures?: string;
  residualRiskLevel?: keyof typeof RiskLevel;
  responsiblePerson?: string | null;
  controlVerified?: boolean;
  reviewedAt?: Date | null;
  createdBy?: string | null;
  createdDate?: Date | null;
  lastModifiedBy?: string | null;
  lastModifiedDate?: Date | null;
  workPermit?: IWorkPermit;
  assessedBy?: IOrganizationMember | null;
}

export class WorkPermitRiskAnalysis implements IWorkPermitRiskAnalysis {
  constructor(
    public id?: number,
    public riskNumber?: number,
    public hazard?: string,
    public potentialConsequence?: string,
    public likelihood?: keyof typeof RiskLikelihood,
    public severity?: keyof typeof RiskSeverity,
    public initialRiskLevel?: keyof typeof RiskLevel,
    public controlMeasures?: string,
    public residualRiskLevel?: keyof typeof RiskLevel,
    public responsiblePerson?: string | null,
    public controlVerified?: boolean,
    public reviewedAt?: Date | null,
    public createdBy?: string | null,
    public createdDate?: Date | null,
    public lastModifiedBy?: string | null,
    public lastModifiedDate?: Date | null,
    public workPermit?: IWorkPermit,
    public assessedBy?: IOrganizationMember | null,
  ) {
    this.controlVerified = this.controlVerified ?? false;
  }
}
