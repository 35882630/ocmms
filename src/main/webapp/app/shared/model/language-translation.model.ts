export interface ILanguageTranslation {
  id?: number;
  ket?: string | null;
  key?: string | null;
  zh?: string | null;
  en?: string | null;
  createdBy?: string;
  createdDate?: Date;
  lastModifiedBy?: string;
  lastModifiedDate?: Date;
}

export class LanguageTranslation implements ILanguageTranslation {
  constructor(
    public id?: number,
    public ket?: string | null,
    public key?: string | null,
    public zh?: string | null,
    public en?: string | null,
    public createdBy?: string,
    public createdDate?: Date,
    public lastModifiedBy?: string,
    public lastModifiedDate?: Date,
  ) {}
}
