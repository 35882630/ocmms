export interface ITableColumn {
  id?: number;
  entityRoute?: string | null;
  tableName?: string | null;
  fieldName?: string | null;
  displayField?: string | null;
  sortField?: string | null;
  labelKey?: string | null;
  sortable?: boolean | null;
  defaultVisible?: boolean | null;
  width?: number | null;
  displayOrder?: number | null;
  createdBy?: string;
  createdDate?: Date;
  lastModifiedBy?: string;
  lastModifiedDate?: Date;
}

export class TableColumn implements ITableColumn {
  constructor(
    public id?: number,
    public entityRoute?: string | null,
    public tableName?: string | null,
    public fieldName?: string | null,
    public displayField?: string | null,
    public sortField?: string | null,
    public labelKey?: string | null,
    public sortable?: boolean | null,
    public defaultVisible?: boolean | null,
    public width?: number | null,
    public displayOrder?: number | null,
    public createdBy?: string,
    public createdDate?: Date,
    public lastModifiedBy?: string,
    public lastModifiedDate?: Date,
  ) {
    this.sortable = this.sortable ?? false;
    this.defaultVisible = this.defaultVisible ?? false;
  }
}
