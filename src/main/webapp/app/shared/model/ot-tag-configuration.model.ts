import { type OtTagType } from '@/shared/model/enumerations/ot-tag-type.model';
import { type IOtDataSource } from '@/shared/model/ot-data-source.model';

export interface IOtTagConfiguration {
  id?: number;
  tagName?: string | null;
  tagAddress?: string | null;
  tagType?: keyof typeof OtTagType | null;
  unit?: string | null;
  gain?: number | null;
  quantity?: number | null;
  valueRange?: string | null;
  description?: string | null;
  singleValue?: string | null;
  capacity?: string | null;
  dataType?: string | null;
  createdBy?: string | null;
  createdDate?: Date | null;
  lastModifiedBy?: string | null;
  lastModifiedDate?: Date | null;
  dataSource?: IOtDataSource | null;
}

export class OtTagConfiguration implements IOtTagConfiguration {
  constructor(
    public id?: number,
    public tagName?: string | null,
    public tagAddress?: string | null,
    public tagType?: keyof typeof OtTagType | null,
    public unit?: string | null,
    public gain?: number | null,
    public quantity?: number | null,
    public valueRange?: string | null,
    public description?: string | null,
    public singleValue?: string | null,
    public capacity?: string | null,
    public dataType?: string | null,
    public createdBy?: string | null,
    public createdDate?: Date | null,
    public lastModifiedBy?: string | null,
    public lastModifiedDate?: Date | null,
    public dataSource?: IOtDataSource | null,
  ) {}
}
