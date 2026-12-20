export interface IDoorAccessEvent {
  id?: number;
  eventId?: string | null;
  eventName?: string | null;
  eventTime?: Date | null;
  personId?: string | null;
  cardNo?: string | null;
  personName?: string | null;
  orgIndexCode?: string | null;
  orgName?: string | null;
  doorName?: string | null;
  doorIndexCode?: string | null;
  doorRegionIndexCode?: string | null;
  eventType?: string | null;
  readerDevIndexCode?: string | null;
  readerDevName?: string | null;
  devIndexCode?: string | null;
  jobNo?: string | null;
  alarm?: boolean | null;
  receiveTime?: Date | null;
  eventAlarm?: boolean | null;
  inAndOutType?: string | null;
  createdBy?: string | null;
  createdDate?: Date | null;
  lastModifiedBy?: string | null;
  lastModifiedDate?: Date | null;
}

export class DoorAccessEvent implements IDoorAccessEvent {
  constructor(
    public id?: number,
    public eventId?: string | null,
    public eventName?: string | null,
    public eventTime?: Date | null,
    public personId?: string | null,
    public cardNo?: string | null,
    public personName?: string | null,
    public orgIndexCode?: string | null,
    public orgName?: string | null,
    public doorName?: string | null,
    public doorIndexCode?: string | null,
    public doorRegionIndexCode?: string | null,
    public eventType?: string | null,
    public readerDevIndexCode?: string | null,
    public readerDevName?: string | null,
    public devIndexCode?: string | null,
    public jobNo?: string | null,
    public alarm?: boolean | null,
    public receiveTime?: Date | null,
    public eventAlarm?: boolean | null,
    public inAndOutType?: string | null,
    public createdBy?: string | null,
    public createdDate?: Date | null,
    public lastModifiedBy?: string | null,
    public lastModifiedDate?: Date | null,
  ) {
    this.alarm = this.alarm ?? false;
    this.eventAlarm = this.eventAlarm ?? false;
  }
}
