import { Authority } from '@/shared/jhipster/constants';
const Entities = () => import('@/entities/entities.vue');

const AssetStatus = () => import('@/entities/asset-status/asset-status.vue');
const AssetStatusUpdate = () => import('@/entities/asset-status/asset-status-update.vue');
const AssetStatusDetails = () => import('@/entities/asset-status/asset-status-details.vue');

const AssetType = () => import('@/entities/asset-type/asset-type.vue');
const AssetTypeUpdate = () => import('@/entities/asset-type/asset-type-update.vue');
const AssetTypeDetails = () => import('@/entities/asset-type/asset-type-details.vue');

const Organization = () => import('@/entities/organization/organization.vue');
const OrganizationUpdate = () => import('@/entities/organization/organization-update.vue');
const OrganizationDetails = () => import('@/entities/organization/organization-details.vue');

const OrganizationMember = () => import('@/entities/organization-member/organization-member.vue');
const OrganizationMemberUpdate = () => import('@/entities/organization-member/organization-member-update.vue');
const OrganizationMemberDetails = () => import('@/entities/organization-member/organization-member-details.vue');

const Currency = () => import('@/entities/currency/currency.vue');
const CurrencyUpdate = () => import('@/entities/currency/currency-update.vue');
const CurrencyDetails = () => import('@/entities/currency/currency-details.vue');

const CostCenter = () => import('@/entities/cost-center/cost-center.vue');
const CostCenterUpdate = () => import('@/entities/cost-center/cost-center-update.vue');
const CostCenterDetails = () => import('@/entities/cost-center/cost-center-details.vue');

const FixedAsset = () => import('@/entities/fixed-asset/fixed-asset.vue');
const FixedAssetUpdate = () => import('@/entities/fixed-asset/fixed-asset-update.vue');
const FixedAssetDetails = () => import('@/entities/fixed-asset/fixed-asset-details.vue');

const AccessControlDoor = () => import('@/entities/access-control-door/access-control-door.vue');
const AccessControlDoorUpdate = () => import('@/entities/access-control-door/access-control-door-update.vue');
const AccessControlDoorDetails = () => import('@/entities/access-control-door/access-control-door-details.vue');

const AccessMember = () => import('@/entities/access-member/access-member.vue');
const AccessMemberUpdate = () => import('@/entities/access-member/access-member-update.vue');
const AccessMemberDetails = () => import('@/entities/access-member/access-member-details.vue');

const ArtemisConfiguration = () => import('@/entities/artemis-configuration/artemis-configuration.vue');
const ArtemisConfigurationUpdate = () => import('@/entities/artemis-configuration/artemis-configuration-update.vue');
const ArtemisConfigurationDetails = () => import('@/entities/artemis-configuration/artemis-configuration-details.vue');

const DoorAccessEvent = () => import('@/entities/door-access-event/door-access-event.vue');
const DoorAccessEventUpdate = () => import('@/entities/door-access-event/door-access-event-update.vue');
const DoorAccessEventDetails = () => import('@/entities/door-access-event/door-access-event-details.vue');

const OnSiteHeadCount = () => import('@/entities/on-site-head-count/on-site-head-count.vue');
const OnSiteHeadCountUpdate = () => import('@/entities/on-site-head-count/on-site-head-count-update.vue');
const OnSiteHeadCountDetails = () => import('@/entities/on-site-head-count/on-site-head-count-details.vue');

const AbcIndicator = () => import('@/entities/abc-indicator/abc-indicator.vue');
const AbcIndicatorUpdate = () => import('@/entities/abc-indicator/abc-indicator-update.vue');
const AbcIndicatorDetails = () => import('@/entities/abc-indicator/abc-indicator-details.vue');

const PlantSection = () => import('@/entities/plant-section/plant-section.vue');
const PlantSectionUpdate = () => import('@/entities/plant-section/plant-section-update.vue');
const PlantSectionDetails = () => import('@/entities/plant-section/plant-section-details.vue');

const PlantLocation = () => import('@/entities/plant-location/plant-location.vue');
const PlantLocationUpdate = () => import('@/entities/plant-location/plant-location-update.vue');
const PlantLocationDetails = () => import('@/entities/plant-location/plant-location-details.vue');

const FunctionalLocation = () => import('@/entities/functional-location/functional-location.vue');
const FunctionalLocationUpdate = () => import('@/entities/functional-location/functional-location-update.vue');
const FunctionalLocationDetails = () => import('@/entities/functional-location/functional-location-details.vue');

const EquipmentCategory = () => import('@/entities/equipment-category/equipment-category.vue');
const EquipmentCategoryUpdate = () => import('@/entities/equipment-category/equipment-category-update.vue');
const EquipmentCategoryDetails = () => import('@/entities/equipment-category/equipment-category-details.vue');

const EquipmentType = () => import('@/entities/equipment-type/equipment-type.vue');
const EquipmentTypeUpdate = () => import('@/entities/equipment-type/equipment-type-update.vue');
const EquipmentTypeDetails = () => import('@/entities/equipment-type/equipment-type-details.vue');

const UnitOfMeasure = () => import('@/entities/unit-of-measure/unit-of-measure.vue');
const UnitOfMeasureUpdate = () => import('@/entities/unit-of-measure/unit-of-measure-update.vue');
const UnitOfMeasureDetails = () => import('@/entities/unit-of-measure/unit-of-measure-details.vue');

const MaterialType = () => import('@/entities/material-type/material-type.vue');
const MaterialTypeUpdate = () => import('@/entities/material-type/material-type-update.vue');
const MaterialTypeDetails = () => import('@/entities/material-type/material-type-details.vue');

const MaterialDiscipline = () => import('@/entities/material-discipline/material-discipline.vue');
const MaterialDisciplineUpdate = () => import('@/entities/material-discipline/material-discipline-update.vue');
const MaterialDisciplineDetails = () => import('@/entities/material-discipline/material-discipline-details.vue');

const MaterialCategory = () => import('@/entities/material-category/material-category.vue');
const MaterialCategoryUpdate = () => import('@/entities/material-category/material-category-update.vue');
const MaterialCategoryDetails = () => import('@/entities/material-category/material-category-details.vue');

const InstockType = () => import('@/entities/instock-type/instock-type.vue');
const InstockTypeUpdate = () => import('@/entities/instock-type/instock-type-update.vue');
const InstockTypeDetails = () => import('@/entities/instock-type/instock-type-details.vue');

const UnspscCode = () => import('@/entities/unspsc-code/unspsc-code.vue');
const UnspscCodeUpdate = () => import('@/entities/unspsc-code/unspsc-code-update.vue');
const UnspscCodeDetails = () => import('@/entities/unspsc-code/unspsc-code-details.vue');

const MaterialInventory = () => import('@/entities/material-inventory/material-inventory.vue');
const MaterialInventoryUpdate = () => import('@/entities/material-inventory/material-inventory-update.vue');
const MaterialInventoryDetails = () => import('@/entities/material-inventory/material-inventory-details.vue');

const PurchaseRequestPriority = () => import('@/entities/purchase-request-priority/purchase-request-priority.vue');
const PurchaseRequestPriorityUpdate = () => import('@/entities/purchase-request-priority/purchase-request-priority-update.vue');
const PurchaseRequestPriorityDetails = () => import('@/entities/purchase-request-priority/purchase-request-priority-details.vue');

const PurchaseRequestCategory = () => import('@/entities/purchase-request-category/purchase-request-category.vue');
const PurchaseRequestCategoryUpdate = () => import('@/entities/purchase-request-category/purchase-request-category-update.vue');
const PurchaseRequestCategoryDetails = () => import('@/entities/purchase-request-category/purchase-request-category-details.vue');

const ProcurementInformation = () => import('@/entities/procurement-information/procurement-information.vue');
const ProcurementInformationUpdate = () => import('@/entities/procurement-information/procurement-information-update.vue');
const ProcurementInformationDetails = () => import('@/entities/procurement-information/procurement-information-details.vue');

const EhssCriticalType = () => import('@/entities/ehss-critical-type/ehss-critical-type.vue');
const EhssCriticalTypeUpdate = () => import('@/entities/ehss-critical-type/ehss-critical-type-update.vue');
const EhssCriticalTypeDetails = () => import('@/entities/ehss-critical-type/ehss-critical-type-details.vue');

const RegulatoryType = () => import('@/entities/regulatory-type/regulatory-type.vue');
const RegulatoryTypeUpdate = () => import('@/entities/regulatory-type/regulatory-type-update.vue');
const RegulatoryTypeDetails = () => import('@/entities/regulatory-type/regulatory-type-details.vue');

const EquipmentStatus = () => import('@/entities/equipment-status/equipment-status.vue');
const EquipmentStatusUpdate = () => import('@/entities/equipment-status/equipment-status-update.vue');
const EquipmentStatusDetails = () => import('@/entities/equipment-status/equipment-status-details.vue');

const Equipment = () => import('@/entities/equipment/equipment.vue');
const EquipmentUpdate = () => import('@/entities/equipment/equipment-update.vue');
const EquipmentDetails = () => import('@/entities/equipment/equipment-details.vue');

const ObservationHazardous = () => import('@/entities/observation-hazardous/observation-hazardous.vue');
const ObservationHazardousUpdate = () => import('@/entities/observation-hazardous/observation-hazardous-update.vue');
const ObservationHazardousDetails = () => import('@/entities/observation-hazardous/observation-hazardous-details.vue');

const IncidentCategory = () => import('@/entities/incident-category/incident-category.vue');
const IncidentCategoryUpdate = () => import('@/entities/incident-category/incident-category-update.vue');
const IncidentCategoryDetails = () => import('@/entities/incident-category/incident-category-details.vue');

const IncidentSeverity = () => import('@/entities/incident-severity/incident-severity.vue');
const IncidentSeverityUpdate = () => import('@/entities/incident-severity/incident-severity-update.vue');
const IncidentSeverityDetails = () => import('@/entities/incident-severity/incident-severity-details.vue');

const IncidentType = () => import('@/entities/incident-type/incident-type.vue');
const IncidentTypeUpdate = () => import('@/entities/incident-type/incident-type-update.vue');
const IncidentTypeDetails = () => import('@/entities/incident-type/incident-type-details.vue');

const ObservationStatus = () => import('@/entities/observation-status/observation-status.vue');
const ObservationStatusUpdate = () => import('@/entities/observation-status/observation-status-update.vue');
const ObservationStatusDetails = () => import('@/entities/observation-status/observation-status-details.vue');

const WorkTaskCategory = () => import('@/entities/work-task-category/work-task-category.vue');
const WorkTaskCategoryUpdate = () => import('@/entities/work-task-category/work-task-category-update.vue');
const WorkTaskCategoryDetails = () => import('@/entities/work-task-category/work-task-category-details.vue');

const WorkTaskPriority = () => import('@/entities/work-task-priority/work-task-priority.vue');
const WorkTaskPriorityUpdate = () => import('@/entities/work-task-priority/work-task-priority-update.vue');
const WorkTaskPriorityDetails = () => import('@/entities/work-task-priority/work-task-priority-details.vue');

const WorkTask = () => import('@/entities/work-task/work-task.vue');
const WorkTaskUpdate = () => import('@/entities/work-task/work-task-update.vue');
const WorkTaskDetails = () => import('@/entities/work-task/work-task-details.vue');

const DashboardTopic = () => import('@/entities/dashboard-topic/dashboard-topic.vue');
const DashboardTopicUpdate = () => import('@/entities/dashboard-topic/dashboard-topic-update.vue');
const DashboardTopicDetails = () => import('@/entities/dashboard-topic/dashboard-topic-details.vue');

const DashboardSubTopic = () => import('@/entities/dashboard-sub-topic/dashboard-sub-topic.vue');
const DashboardSubTopicUpdate = () => import('@/entities/dashboard-sub-topic/dashboard-sub-topic-update.vue');
const DashboardSubTopicDetails = () => import('@/entities/dashboard-sub-topic/dashboard-sub-topic-details.vue');

const DashboardChartType = () => import('@/entities/dashboard-chart-type/dashboard-chart-type.vue');
const DashboardChartTypeUpdate = () => import('@/entities/dashboard-chart-type/dashboard-chart-type-update.vue');
const DashboardChartTypeDetails = () => import('@/entities/dashboard-chart-type/dashboard-chart-type-details.vue');

const DashboardPeriodType = () => import('@/entities/dashboard-period-type/dashboard-period-type.vue');
const DashboardPeriodTypeUpdate = () => import('@/entities/dashboard-period-type/dashboard-period-type-update.vue');
const DashboardPeriodTypeDetails = () => import('@/entities/dashboard-period-type/dashboard-period-type-details.vue');

const OtDevice = () => import('@/entities/ot-device/ot-device.vue');
const OtDeviceUpdate = () => import('@/entities/ot-device/ot-device-update.vue');
const OtDeviceDetails = () => import('@/entities/ot-device/ot-device-details.vue');

const OtDataSource = () => import('@/entities/ot-data-source/ot-data-source.vue');
const OtDataSourceUpdate = () => import('@/entities/ot-data-source/ot-data-source-update.vue');
const OtDataSourceDetails = () => import('@/entities/ot-data-source/ot-data-source-details.vue');

const OtTagConfiguration = () => import('@/entities/ot-tag-configuration/ot-tag-configuration.vue');
const OtTagConfigurationUpdate = () => import('@/entities/ot-tag-configuration/ot-tag-configuration-update.vue');
const OtTagConfigurationDetails = () => import('@/entities/ot-tag-configuration/ot-tag-configuration-details.vue');

const RewardRecognition = () => import('@/entities/reward-recognition/reward-recognition.vue');
const RewardRecognitionUpdate = () => import('@/entities/reward-recognition/reward-recognition-update.vue');
const RewardRecognitionDetails = () => import('@/entities/reward-recognition/reward-recognition-details.vue');

const SafetyOperationDay = () => import('@/entities/safety-operation-day/safety-operation-day.vue');
const SafetyOperationDayUpdate = () => import('@/entities/safety-operation-day/safety-operation-day-update.vue');
const SafetyOperationDayDetails = () => import('@/entities/safety-operation-day/safety-operation-day-details.vue');

const ShortMessage = () => import('@/entities/short-message/short-message.vue');
const ShortMessageUpdate = () => import('@/entities/short-message/short-message-update.vue');
const ShortMessageDetails = () => import('@/entities/short-message/short-message-details.vue');

const AlarmPriority = () => import('@/entities/alarm-priority/alarm-priority.vue');
const AlarmPriorityUpdate = () => import('@/entities/alarm-priority/alarm-priority-update.vue');
const AlarmPriorityDetails = () => import('@/entities/alarm-priority/alarm-priority-details.vue');

const ProcessAlarmDefinition = () => import('@/entities/process-alarm-definition/process-alarm-definition.vue');
const ProcessAlarmDefinitionUpdate = () => import('@/entities/process-alarm-definition/process-alarm-definition-update.vue');
const ProcessAlarmDefinitionDetails = () => import('@/entities/process-alarm-definition/process-alarm-definition-details.vue');

const ProcessAlarmChangeLog = () => import('@/entities/process-alarm-change-log/process-alarm-change-log.vue');
const ProcessAlarmChangeLogUpdate = () => import('@/entities/process-alarm-change-log/process-alarm-change-log-update.vue');
const ProcessAlarmChangeLogDetails = () => import('@/entities/process-alarm-change-log/process-alarm-change-log-details.vue');

const ProductLabelTemplate = () => import('@/entities/product-label-template/product-label-template.vue');
const ProductLabelTemplateUpdate = () => import('@/entities/product-label-template/product-label-template-update.vue');
const ProductLabelTemplateDetails = () => import('@/entities/product-label-template/product-label-template-details.vue');

const ProcessOrder = () => import('@/entities/process-order/process-order.vue');
const ProcessOrderUpdate = () => import('@/entities/process-order/process-order-update.vue');
const ProcessOrderDetails = () => import('@/entities/process-order/process-order-details.vue');

const SpecialEquipment = () => import('@/entities/special-equipment/special-equipment.vue');
const SpecialEquipmentUpdate = () => import('@/entities/special-equipment/special-equipment-update.vue');
const SpecialEquipmentDetails = () => import('@/entities/special-equipment/special-equipment-details.vue');

const Warehouse = () => import('@/entities/warehouse/warehouse.vue');
const WarehouseUpdate = () => import('@/entities/warehouse/warehouse-update.vue');
const WarehouseDetails = () => import('@/entities/warehouse/warehouse-details.vue');

const EhssRate = () => import('@/entities/ehss-rate/ehss-rate.vue');
const EhssRateUpdate = () => import('@/entities/ehss-rate/ehss-rate-update.vue');
const EhssRateDetails = () => import('@/entities/ehss-rate/ehss-rate-details.vue');

const CustomerVoice = () => import('@/entities/customer-voice/customer-voice.vue');
const CustomerVoiceUpdate = () => import('@/entities/customer-voice/customer-voice-update.vue');
const CustomerVoiceDetails = () => import('@/entities/customer-voice/customer-voice-details.vue');

const QualityIssue = () => import('@/entities/quality-issue/quality-issue.vue');
const QualityIssueUpdate = () => import('@/entities/quality-issue/quality-issue-update.vue');
const QualityIssueDetails = () => import('@/entities/quality-issue/quality-issue-details.vue');

const ProductGrade = () => import('@/entities/product-grade/product-grade.vue');
const ProductGradeUpdate = () => import('@/entities/product-grade/product-grade-update.vue');
const ProductGradeDetails = () => import('@/entities/product-grade/product-grade-details.vue');

const ProductItem = () => import('@/entities/product-item/product-item.vue');
const ProductItemUpdate = () => import('@/entities/product-item/product-item-update.vue');
const ProductItemDetails = () => import('@/entities/product-item/product-item-details.vue');

const OnStreamFactor = () => import('@/entities/on-stream-factor/on-stream-factor.vue');
const OnStreamFactorUpdate = () => import('@/entities/on-stream-factor/on-stream-factor-update.vue');
const OnStreamFactorDetails = () => import('@/entities/on-stream-factor/on-stream-factor-details.vue');

const QualityRate = () => import('@/entities/quality-rate/quality-rate.vue');
const QualityRateUpdate = () => import('@/entities/quality-rate/quality-rate-update.vue');
const QualityRateDetails = () => import('@/entities/quality-rate/quality-rate-details.vue');

const EffectiveCapability = () => import('@/entities/effective-capability/effective-capability.vue');
const EffectiveCapabilityUpdate = () => import('@/entities/effective-capability/effective-capability-update.vue');
const EffectiveCapabilityDetails = () => import('@/entities/effective-capability/effective-capability-details.vue');

const TotalFinishedGoods = () => import('@/entities/total-finished-goods/total-finished-goods.vue');
const TotalFinishedGoodsUpdate = () => import('@/entities/total-finished-goods/total-finished-goods-update.vue');
const TotalFinishedGoodsDetails = () => import('@/entities/total-finished-goods/total-finished-goods-details.vue');

const OutputPerManHour = () => import('@/entities/output-per-man-hour/output-per-man-hour.vue');
const OutputPerManHourUpdate = () => import('@/entities/output-per-man-hour/output-per-man-hour-update.vue');
const OutputPerManHourDetails = () => import('@/entities/output-per-man-hour/output-per-man-hour-details.vue');

const MailTemplate = () => import('@/entities/mail-template/mail-template.vue');
const MailTemplateUpdate = () => import('@/entities/mail-template/mail-template-update.vue');
const MailTemplateDetails = () => import('@/entities/mail-template/mail-template-details.vue');

const ReportDefine = () => import('@/entities/report-define/report-define.vue');
const ReportDefineUpdate = () => import('@/entities/report-define/report-define-update.vue');
const ReportDefineDetails = () => import('@/entities/report-define/report-define-details.vue');

const ReportTemplate = () => import('@/entities/report-template/report-template.vue');
const ReportTemplateUpdate = () => import('@/entities/report-template/report-template-update.vue');
const ReportTemplateDetails = () => import('@/entities/report-template/report-template-details.vue');

const LotoGeneralInformation = () => import('@/entities/loto-general-information/loto-general-information.vue');
const LotoGeneralInformationUpdate = () => import('@/entities/loto-general-information/loto-general-information-update.vue');
const LotoGeneralInformationDetails = () => import('@/entities/loto-general-information/loto-general-information-details.vue');

const LotoLabelInformation = () => import('@/entities/loto-label-information/loto-label-information.vue');
const LotoLabelInformationUpdate = () => import('@/entities/loto-label-information/loto-label-information-update.vue');
const LotoLabelInformationDetails = () => import('@/entities/loto-label-information/loto-label-information-details.vue');

const LotoPotentialHazardous = () => import('@/entities/loto-potential-hazardous/loto-potential-hazardous.vue');
const LotoPotentialHazardousUpdate = () => import('@/entities/loto-potential-hazardous/loto-potential-hazardous-update.vue');
const LotoPotentialHazardousDetails = () => import('@/entities/loto-potential-hazardous/loto-potential-hazardous-details.vue');

const LotoHazardousPoint = () => import('@/entities/loto-hazardous-point/loto-hazardous-point.vue');
const LotoHazardousPointUpdate = () => import('@/entities/loto-hazardous-point/loto-hazardous-point-update.vue');
const LotoHazardousPointDetails = () => import('@/entities/loto-hazardous-point/loto-hazardous-point-details.vue');

const DocumentAccess = () => import('@/entities/document-access/document-access.vue');
const DocumentAccessUpdate = () => import('@/entities/document-access/document-access-update.vue');
const DocumentAccessDetails = () => import('@/entities/document-access/document-access-details.vue');

const WorkPermit = () => import('@/entities/work-permit/work-permit.vue');
const WorkPermitUpdate = () => import('@/entities/work-permit/work-permit-update.vue');
const WorkPermitDetails = () => import('@/entities/work-permit/work-permit-details.vue');

const WorkPermitApproval = () => import('@/entities/work-permit-approval/work-permit-approval.vue');
const WorkPermitApprovalUpdate = () => import('@/entities/work-permit-approval/work-permit-approval-update.vue');
const WorkPermitApprovalDetails = () => import('@/entities/work-permit-approval/work-permit-approval-details.vue');

const HotWorkPermit = () => import('@/entities/hot-work-permit/hot-work-permit.vue');
const HotWorkPermitUpdate = () => import('@/entities/hot-work-permit/hot-work-permit-update.vue');
const HotWorkPermitDetails = () => import('@/entities/hot-work-permit/hot-work-permit-details.vue');

const ConfinedSpacePermit = () => import('@/entities/confined-space-permit/confined-space-permit.vue');
const ConfinedSpacePermitUpdate = () => import('@/entities/confined-space-permit/confined-space-permit-update.vue');
const ConfinedSpacePermitDetails = () => import('@/entities/confined-space-permit/confined-space-permit-details.vue');

const WorkAtHeightPermit = () => import('@/entities/work-at-height-permit/work-at-height-permit.vue');
const WorkAtHeightPermitUpdate = () => import('@/entities/work-at-height-permit/work-at-height-permit-update.vue');
const WorkAtHeightPermitDetails = () => import('@/entities/work-at-height-permit/work-at-height-permit-details.vue');

const ElectricalWorkPermit = () => import('@/entities/electrical-work-permit/electrical-work-permit.vue');
const ElectricalWorkPermitUpdate = () => import('@/entities/electrical-work-permit/electrical-work-permit-update.vue');
const ElectricalWorkPermitDetails = () => import('@/entities/electrical-work-permit/electrical-work-permit-details.vue');

const ExcavationPermit = () => import('@/entities/excavation-permit/excavation-permit.vue');
const ExcavationPermitUpdate = () => import('@/entities/excavation-permit/excavation-permit-update.vue');
const ExcavationPermitDetails = () => import('@/entities/excavation-permit/excavation-permit-details.vue');

const RfidReaderTerminal = () => import('@/entities/rfid-reader-terminal/rfid-reader-terminal.vue');
const RfidReaderTerminalUpdate = () => import('@/entities/rfid-reader-terminal/rfid-reader-terminal-update.vue');
const RfidReaderTerminalDetails = () => import('@/entities/rfid-reader-terminal/rfid-reader-terminal-details.vue');

const PpeType = () => import('@/entities/ppe-type/ppe-type.vue');
const PpeTypeUpdate = () => import('@/entities/ppe-type/ppe-type-update.vue');
const PpeTypeDetails = () => import('@/entities/ppe-type/ppe-type-details.vue');

const WorkPermitPpe = () => import('@/entities/work-permit-ppe/work-permit-ppe.vue');
const WorkPermitPpeUpdate = () => import('@/entities/work-permit-ppe/work-permit-ppe-update.vue');
const WorkPermitPpeDetails = () => import('@/entities/work-permit-ppe/work-permit-ppe-details.vue');

const WorkPermitRiskAnalysis = () => import('@/entities/work-permit-risk-analysis/work-permit-risk-analysis.vue');
const WorkPermitRiskAnalysisUpdate = () => import('@/entities/work-permit-risk-analysis/work-permit-risk-analysis-update.vue');
const WorkPermitRiskAnalysisDetails = () => import('@/entities/work-permit-risk-analysis/work-permit-risk-analysis-details.vue');

const LowTemperatureWorkPermit = () => import('@/entities/low-temperature-work-permit/low-temperature-work-permit.vue');
const LowTemperatureWorkPermitUpdate = () => import('@/entities/low-temperature-work-permit/low-temperature-work-permit-update.vue');
const LowTemperatureWorkPermitDetails = () => import('@/entities/low-temperature-work-permit/low-temperature-work-permit-details.vue');

const RadiationWorkPermit = () => import('@/entities/radiation-work-permit/radiation-work-permit.vue');
const RadiationWorkPermitUpdate = () => import('@/entities/radiation-work-permit/radiation-work-permit-update.vue');
const RadiationWorkPermitDetails = () => import('@/entities/radiation-work-permit/radiation-work-permit-details.vue');

const LiftingWorkPermit = () => import('@/entities/lifting-work-permit/lifting-work-permit.vue');
const LiftingWorkPermitUpdate = () => import('@/entities/lifting-work-permit/lifting-work-permit-update.vue');
const LiftingWorkPermitDetails = () => import('@/entities/lifting-work-permit/lifting-work-permit-details.vue');

const Document = () => import('@/entities/document/document.vue');
const DocumentUpdate = () => import('@/entities/document/document-update.vue');
const DocumentDetails = () => import('@/entities/document/document-details.vue');

const DocumentVersion = () => import('@/entities/document-version/document-version.vue');
const DocumentVersionUpdate = () => import('@/entities/document-version/document-version-update.vue');
const DocumentVersionDetails = () => import('@/entities/document-version/document-version-details.vue');

const DocumentChange = () => import('@/entities/document-change/document-change.vue');
const DocumentChangeUpdate = () => import('@/entities/document-change/document-change-update.vue');
const DocumentChangeDetails = () => import('@/entities/document-change/document-change-details.vue');

const RfidTag = () => import('@/entities/rfid-tag/rfid-tag.vue');
const RfidTagUpdate = () => import('@/entities/rfid-tag/rfid-tag-update.vue');
const RfidTagDetails = () => import('@/entities/rfid-tag/rfid-tag-details.vue');

const RfidReadRecord = () => import('@/entities/rfid-read-record/rfid-read-record.vue');
const RfidReadRecordUpdate = () => import('@/entities/rfid-read-record/rfid-read-record-update.vue');
const RfidReadRecordDetails = () => import('@/entities/rfid-read-record/rfid-read-record-details.vue');

const SolarPowerStation = () => import('@/entities/solar-power-station/solar-power-station.vue');
const SolarPowerStationUpdate = () => import('@/entities/solar-power-station/solar-power-station-update.vue');
const SolarPowerStationDetails = () => import('@/entities/solar-power-station/solar-power-station-details.vue');

const SolarInverter = () => import('@/entities/solar-inverter/solar-inverter.vue');
const SolarInverterUpdate = () => import('@/entities/solar-inverter/solar-inverter-update.vue');
const SolarInverterDetails = () => import('@/entities/solar-inverter/solar-inverter-details.vue');

const SolarPanelModel = () => import('@/entities/solar-panel-model/solar-panel-model.vue');
const SolarPanelModelUpdate = () => import('@/entities/solar-panel-model/solar-panel-model-update.vue');
const SolarPanelModelDetails = () => import('@/entities/solar-panel-model/solar-panel-model-details.vue');

const SolarDcArray = () => import('@/entities/solar-dc-array/solar-dc-array.vue');
const SolarDcArrayUpdate = () => import('@/entities/solar-dc-array/solar-dc-array-update.vue');
const SolarDcArrayDetails = () => import('@/entities/solar-dc-array/solar-dc-array-details.vue');

const SolarInverterRealtimeData = () => import('@/entities/solar-inverter-realtime-data/solar-inverter-realtime-data.vue');
const SolarInverterRealtimeDataUpdate = () => import('@/entities/solar-inverter-realtime-data/solar-inverter-realtime-data-update.vue');
const SolarInverterRealtimeDataDetails = () => import('@/entities/solar-inverter-realtime-data/solar-inverter-realtime-data-details.vue');

const SolarGenerationHistory = () => import('@/entities/solar-generation-history/solar-generation-history.vue');
const SolarGenerationHistoryUpdate = () => import('@/entities/solar-generation-history/solar-generation-history-update.vue');
const SolarGenerationHistoryDetails = () => import('@/entities/solar-generation-history/solar-generation-history-details.vue');

const SolarDcArrayRealtimeData = () => import('@/entities/solar-dc-array-realtime-data/solar-dc-array-realtime-data.vue');
const SolarDcArrayRealtimeDataUpdate = () => import('@/entities/solar-dc-array-realtime-data/solar-dc-array-realtime-data-update.vue');
const SolarDcArrayRealtimeDataDetails = () => import('@/entities/solar-dc-array-realtime-data/solar-dc-array-realtime-data-details.vue');

const SolarFaultDiagnosis = () => import('@/entities/solar-fault-diagnosis/solar-fault-diagnosis.vue');
const SolarFaultDiagnosisUpdate = () => import('@/entities/solar-fault-diagnosis/solar-fault-diagnosis-update.vue');
const SolarFaultDiagnosisDetails = () => import('@/entities/solar-fault-diagnosis/solar-fault-diagnosis-details.vue');

const ElectricityConsumption = () => import('@/entities/electricity-consumption/electricity-consumption.vue');
const ElectricityConsumptionUpdate = () => import('@/entities/electricity-consumption/electricity-consumption-update.vue');
const ElectricityConsumptionDetails = () => import('@/entities/electricity-consumption/electricity-consumption-details.vue');

const ElectricityIntensity = () => import('@/entities/electricity-intensity/electricity-intensity.vue');
const ElectricityIntensityUpdate = () => import('@/entities/electricity-intensity/electricity-intensity-update.vue');
const ElectricityIntensityDetails = () => import('@/entities/electricity-intensity/electricity-intensity-details.vue');

const WaterIntensity = () => import('@/entities/water-intensity/water-intensity.vue');
const WaterIntensityUpdate = () => import('@/entities/water-intensity/water-intensity-update.vue');
const WaterIntensityDetails = () => import('@/entities/water-intensity/water-intensity-details.vue');

const UtilityMeter = () => import('@/entities/utility-meter/utility-meter.vue');
const UtilityMeterUpdate = () => import('@/entities/utility-meter/utility-meter-update.vue');
const UtilityMeterDetails = () => import('@/entities/utility-meter/utility-meter-details.vue');

const WaterConsumption = () => import('@/entities/water-consumption/water-consumption.vue');
const WaterConsumptionUpdate = () => import('@/entities/water-consumption/water-consumption-update.vue');
const WaterConsumptionDetails = () => import('@/entities/water-consumption/water-consumption-details.vue');

const UtilityCostRecord = () => import('@/entities/utility-cost-record/utility-cost-record.vue');
const UtilityCostRecordUpdate = () => import('@/entities/utility-cost-record/utility-cost-record-update.vue');
const UtilityCostRecordDetails = () => import('@/entities/utility-cost-record/utility-cost-record-details.vue');

const LeaveRequest = () => import('@/entities/leave-request/leave-request.vue');
const LeaveRequestUpdate = () => import('@/entities/leave-request/leave-request-update.vue');
const LeaveRequestDetails = () => import('@/entities/leave-request/leave-request-details.vue');

const WorkShift = () => import('@/entities/work-shift/work-shift.vue');
const WorkShiftUpdate = () => import('@/entities/work-shift/work-shift-update.vue');
const WorkShiftDetails = () => import('@/entities/work-shift/work-shift-details.vue');

const ProductionShiftSchedule = () => import('@/entities/production-shift-schedule/production-shift-schedule.vue');
const ProductionShiftScheduleUpdate = () => import('@/entities/production-shift-schedule/production-shift-schedule-update.vue');
const ProductionShiftScheduleDetails = () => import('@/entities/production-shift-schedule/production-shift-schedule-details.vue');

const ShiftAssignment = () => import('@/entities/shift-assignment/shift-assignment.vue');
const ShiftAssignmentUpdate = () => import('@/entities/shift-assignment/shift-assignment-update.vue');
const ShiftAssignmentDetails = () => import('@/entities/shift-assignment/shift-assignment-details.vue');

const AttendanceRecord = () => import('@/entities/attendance-record/attendance-record.vue');
const AttendanceRecordUpdate = () => import('@/entities/attendance-record/attendance-record-update.vue');
const AttendanceRecordDetails = () => import('@/entities/attendance-record/attendance-record-details.vue');

const WorkHourSummary = () => import('@/entities/work-hour-summary/work-hour-summary.vue');
const WorkHourSummaryUpdate = () => import('@/entities/work-hour-summary/work-hour-summary-update.vue');
const WorkHourSummaryDetails = () => import('@/entities/work-hour-summary/work-hour-summary-details.vue');

const OvertimeRegister = () => import('@/entities/overtime-register/overtime-register.vue');
const OvertimeRegisterUpdate = () => import('@/entities/overtime-register/overtime-register-update.vue');
const OvertimeRegisterDetails = () => import('@/entities/overtime-register/overtime-register-details.vue');

const ProductionRecord = () => import('@/entities/production-record/production-record.vue');
const ProductionRecordUpdate = () => import('@/entities/production-record/production-record-update.vue');
const ProductionRecordDetails = () => import('@/entities/production-record/production-record-details.vue');

const Project = () => import('@/entities/project/project.vue');
const ProjectUpdate = () => import('@/entities/project/project-update.vue');
const ProjectDetails = () => import('@/entities/project/project-details.vue');

const ProjectPlan = () => import('@/entities/project-plan/project-plan.vue');
const ProjectPlanUpdate = () => import('@/entities/project-plan/project-plan-update.vue');
const ProjectPlanDetails = () => import('@/entities/project-plan/project-plan-details.vue');

const ProjectTask = () => import('@/entities/project-task/project-task.vue');
const ProjectTaskUpdate = () => import('@/entities/project-task/project-task-update.vue');
const ProjectTaskDetails = () => import('@/entities/project-task/project-task-details.vue');

const ProjectResourceAllocation = () => import('@/entities/project-resource-allocation/project-resource-allocation.vue');
const ProjectResourceAllocationUpdate = () => import('@/entities/project-resource-allocation/project-resource-allocation-update.vue');
const ProjectResourceAllocationDetails = () => import('@/entities/project-resource-allocation/project-resource-allocation-details.vue');

const ProjectExecutionRecord = () => import('@/entities/project-execution-record/project-execution-record.vue');
const ProjectExecutionRecordUpdate = () => import('@/entities/project-execution-record/project-execution-record-update.vue');
const ProjectExecutionRecordDetails = () => import('@/entities/project-execution-record/project-execution-record-details.vue');

const ProjectCostRecord = () => import('@/entities/project-cost-record/project-cost-record.vue');
const ProjectCostRecordUpdate = () => import('@/entities/project-cost-record/project-cost-record-update.vue');
const ProjectCostRecordDetails = () => import('@/entities/project-cost-record/project-cost-record-details.vue');

const ProjectSummary = () => import('@/entities/project-summary/project-summary.vue');
const ProjectSummaryUpdate = () => import('@/entities/project-summary/project-summary-update.vue');
const ProjectSummaryDetails = () => import('@/entities/project-summary/project-summary-details.vue');

const InspectionStandard = () => import('@/entities/inspection-standard/inspection-standard.vue');
const InspectionStandardUpdate = () => import('@/entities/inspection-standard/inspection-standard-update.vue');
const InspectionStandardDetails = () => import('@/entities/inspection-standard/inspection-standard-details.vue');

const InspectionStandardItem = () => import('@/entities/inspection-standard-item/inspection-standard-item.vue');
const InspectionStandardItemUpdate = () => import('@/entities/inspection-standard-item/inspection-standard-item-update.vue');
const InspectionStandardItemDetails = () => import('@/entities/inspection-standard-item/inspection-standard-item-details.vue');

const MaintenanceStandard = () => import('@/entities/maintenance-standard/maintenance-standard.vue');
const MaintenanceStandardUpdate = () => import('@/entities/maintenance-standard/maintenance-standard-update.vue');
const MaintenanceStandardDetails = () => import('@/entities/maintenance-standard/maintenance-standard-details.vue');

const MaintenanceStandardItem = () => import('@/entities/maintenance-standard-item/maintenance-standard-item.vue');
const MaintenanceStandardItemUpdate = () => import('@/entities/maintenance-standard-item/maintenance-standard-item-update.vue');
const MaintenanceStandardItemDetails = () => import('@/entities/maintenance-standard-item/maintenance-standard-item-details.vue');

const MaintenanceConditionRule = () => import('@/entities/maintenance-condition-rule/maintenance-condition-rule.vue');
const MaintenanceConditionRuleUpdate = () => import('@/entities/maintenance-condition-rule/maintenance-condition-rule-update.vue');
const MaintenanceConditionRuleDetails = () => import('@/entities/maintenance-condition-rule/maintenance-condition-rule-details.vue');

const OverhaulStandard = () => import('@/entities/overhaul-standard/overhaul-standard.vue');
const OverhaulStandardUpdate = () => import('@/entities/overhaul-standard/overhaul-standard-update.vue');
const OverhaulStandardDetails = () => import('@/entities/overhaul-standard/overhaul-standard-details.vue');

const OverhaulStandardStep = () => import('@/entities/overhaul-standard-step/overhaul-standard-step.vue');
const OverhaulStandardStepUpdate = () => import('@/entities/overhaul-standard-step/overhaul-standard-step-update.vue');
const OverhaulStandardStepDetails = () => import('@/entities/overhaul-standard-step/overhaul-standard-step-details.vue');

const EquipmentMaintenancePlan = () => import('@/entities/equipment-maintenance-plan/equipment-maintenance-plan.vue');
const EquipmentMaintenancePlanUpdate = () => import('@/entities/equipment-maintenance-plan/equipment-maintenance-plan-update.vue');
const EquipmentMaintenancePlanDetails = () => import('@/entities/equipment-maintenance-plan/equipment-maintenance-plan-details.vue');

const MaintenanceExecution = () => import('@/entities/maintenance-execution/maintenance-execution.vue');
const MaintenanceExecutionUpdate = () => import('@/entities/maintenance-execution/maintenance-execution-update.vue');
const MaintenanceExecutionDetails = () => import('@/entities/maintenance-execution/maintenance-execution-details.vue');

const MaintenanceExecutionItem = () => import('@/entities/maintenance-execution-item/maintenance-execution-item.vue');
const MaintenanceExecutionItemUpdate = () => import('@/entities/maintenance-execution-item/maintenance-execution-item-update.vue');
const MaintenanceExecutionItemDetails = () => import('@/entities/maintenance-execution-item/maintenance-execution-item-details.vue');

const FixedAssetInventory = () => import('@/entities/fixed-asset-inventory/fixed-asset-inventory.vue');
const FixedAssetInventoryUpdate = () => import('@/entities/fixed-asset-inventory/fixed-asset-inventory-update.vue');
const FixedAssetInventoryDetails = () => import('@/entities/fixed-asset-inventory/fixed-asset-inventory-details.vue');

const FixedAssetInventoryItem = () => import('@/entities/fixed-asset-inventory-item/fixed-asset-inventory-item.vue');
const FixedAssetInventoryItemUpdate = () => import('@/entities/fixed-asset-inventory-item/fixed-asset-inventory-item-update.vue');
const FixedAssetInventoryItemDetails = () => import('@/entities/fixed-asset-inventory-item/fixed-asset-inventory-item-details.vue');

const MaterialStockBalance = () => import('@/entities/material-stock-balance/material-stock-balance.vue');
const MaterialStockBalanceUpdate = () => import('@/entities/material-stock-balance/material-stock-balance-update.vue');
const MaterialStockBalanceDetails = () => import('@/entities/material-stock-balance/material-stock-balance-details.vue');

const MaterialStockDocument = () => import('@/entities/material-stock-document/material-stock-document.vue');
const MaterialStockDocumentUpdate = () => import('@/entities/material-stock-document/material-stock-document-update.vue');
const MaterialStockDocumentDetails = () => import('@/entities/material-stock-document/material-stock-document-details.vue');

const MaterialStockLine = () => import('@/entities/material-stock-line/material-stock-line.vue');
const MaterialStockLineUpdate = () => import('@/entities/material-stock-line/material-stock-line-update.vue');
const MaterialStockLineDetails = () => import('@/entities/material-stock-line/material-stock-line-details.vue');

const MaterialStockReconciliation = () => import('@/entities/material-stock-reconciliation/material-stock-reconciliation.vue');
const MaterialStockReconciliationUpdate = () => import('@/entities/material-stock-reconciliation/material-stock-reconciliation-update.vue');
const MaterialStockReconciliationDetails = () =>
  import('@/entities/material-stock-reconciliation/material-stock-reconciliation-details.vue');

const StockLocation = () => import('@/entities/stock-location/stock-location.vue');
const StockLocationUpdate = () => import('@/entities/stock-location/stock-location-update.vue');
const StockLocationDetails = () => import('@/entities/stock-location/stock-location-details.vue');

const DashboardCarousel = () => import('@/entities/dashboard-carousel/dashboard-carousel.vue');
const DashboardCarouselUpdate = () => import('@/entities/dashboard-carousel/dashboard-carousel-update.vue');
const DashboardCarouselDetails = () => import('@/entities/dashboard-carousel/dashboard-carousel-details.vue');

const MenuItem = () => import('@/entities/menu-item/menu-item.vue');
const MenuItemUpdate = () => import('@/entities/menu-item/menu-item-update.vue');
const MenuItemDetails = () => import('@/entities/menu-item/menu-item-details.vue');

const TableColumn = () => import('@/entities/table-column/table-column.vue');
const TableColumnUpdate = () => import('@/entities/table-column/table-column-update.vue');
const TableColumnDetails = () => import('@/entities/table-column/table-column-details.vue');

const LanguageTranslation = () => import('@/entities/language-translation/language-translation.vue');
const LanguageTranslationUpdate = () => import('@/entities/language-translation/language-translation-update.vue');
const LanguageTranslationDetails = () => import('@/entities/language-translation/language-translation-details.vue');

const MaterialInstock = () => import('@/entities/material-instock/material-instock.vue');
const MaterialInstockUpdate = () => import('@/entities/material-instock/material-instock-update.vue');
const MaterialInstockDetails = () => import('@/entities/material-instock/material-instock-details.vue');

const MaterialOutstock = () => import('@/entities/material-outstock/material-outstock.vue');
const MaterialOutstockUpdate = () => import('@/entities/material-outstock/material-outstock-update.vue');
const MaterialOutstockDetails = () => import('@/entities/material-outstock/material-outstock-details.vue');

const MaterialInventoryCount = () => import('@/entities/material-inventory-count/material-inventory-count.vue');
const MaterialInventoryCountUpdate = () => import('@/entities/material-inventory-count/material-inventory-count-update.vue');
const MaterialInventoryCountDetails = () => import('@/entities/material-inventory-count/material-inventory-count-details.vue');

const MaterialInventoryCountItem = () => import('@/entities/material-inventory-count-item/material-inventory-count-item.vue');
const MaterialInventoryCountItemUpdate = () => import('@/entities/material-inventory-count-item/material-inventory-count-item-update.vue');
const MaterialInventoryCountItemDetails = () =>
  import('@/entities/material-inventory-count-item/material-inventory-count-item-details.vue');

const VisitorRegistration = () => import('@/entities/visitor-registration/visitor-registration.vue');
const VisitorRegistrationUpdate = () => import('@/entities/visitor-registration/visitor-registration-update.vue');
const VisitorRegistrationDetails = () => import('@/entities/visitor-registration/visitor-registration-details.vue');

// jhipster-needle-add-entity-to-router-import - JHipster will import entities to the router here

export default {
  path: '/',
  component: Entities,
  children: [
    {
      path: 'asset-status',
      name: 'AssetStatus',
      component: AssetStatus,
      meta: { authorities: [Authority.USER] },
    },
    {
      path: 'asset-status/new',
      name: 'AssetStatusCreate',
      component: AssetStatusUpdate,
      meta: { authorities: [Authority.USER] },
    },
    {
      path: 'asset-status/:assetStatusId/edit',
      name: 'AssetStatusEdit',
      component: AssetStatusUpdate,
      meta: { authorities: [Authority.USER] },
    },
    {
      path: 'asset-status/:assetStatusId/view',
      name: 'AssetStatusView',
      component: AssetStatusDetails,
      meta: { authorities: [Authority.USER] },
    },
    {
      path: 'asset-type',
      name: 'AssetType',
      component: AssetType,
      meta: { authorities: [Authority.USER] },
    },
    {
      path: 'asset-type/new',
      name: 'AssetTypeCreate',
      component: AssetTypeUpdate,
      meta: { authorities: [Authority.USER] },
    },
    {
      path: 'asset-type/:assetTypeId/edit',
      name: 'AssetTypeEdit',
      component: AssetTypeUpdate,
      meta: { authorities: [Authority.USER] },
    },
    {
      path: 'asset-type/:assetTypeId/view',
      name: 'AssetTypeView',
      component: AssetTypeDetails,
      meta: { authorities: [Authority.USER] },
    },
    {
      path: 'organization',
      name: 'Organization',
      component: Organization,
      meta: { authorities: [Authority.USER] },
    },
    {
      path: 'organization/new',
      name: 'OrganizationCreate',
      component: OrganizationUpdate,
      meta: { authorities: [Authority.USER] },
    },
    {
      path: 'organization/:organizationId/edit',
      name: 'OrganizationEdit',
      component: OrganizationUpdate,
      meta: { authorities: [Authority.USER] },
    },
    {
      path: 'organization/:organizationId/view',
      name: 'OrganizationView',
      component: OrganizationDetails,
      meta: { authorities: [Authority.USER] },
    },
    {
      path: 'organization-member',
      name: 'OrganizationMember',
      component: OrganizationMember,
      meta: { authorities: [Authority.USER] },
    },
    {
      path: 'organization-member/new',
      name: 'OrganizationMemberCreate',
      component: OrganizationMemberUpdate,
      meta: { authorities: [Authority.USER] },
    },
    {
      path: 'organization-member/:organizationMemberId/edit',
      name: 'OrganizationMemberEdit',
      component: OrganizationMemberUpdate,
      meta: { authorities: [Authority.USER] },
    },
    {
      path: 'organization-member/:organizationMemberId/view',
      name: 'OrganizationMemberView',
      component: OrganizationMemberDetails,
      meta: { authorities: [Authority.USER] },
    },
    {
      path: 'currency',
      name: 'Currency',
      component: Currency,
      meta: { authorities: [Authority.USER] },
    },
    {
      path: 'currency/new',
      name: 'CurrencyCreate',
      component: CurrencyUpdate,
      meta: { authorities: [Authority.USER] },
    },
    {
      path: 'currency/:currencyId/edit',
      name: 'CurrencyEdit',
      component: CurrencyUpdate,
      meta: { authorities: [Authority.USER] },
    },
    {
      path: 'currency/:currencyId/view',
      name: 'CurrencyView',
      component: CurrencyDetails,
      meta: { authorities: [Authority.USER] },
    },
    {
      path: 'cost-center',
      name: 'CostCenter',
      component: CostCenter,
      meta: { authorities: [Authority.USER] },
    },
    {
      path: 'cost-center/new',
      name: 'CostCenterCreate',
      component: CostCenterUpdate,
      meta: { authorities: [Authority.USER] },
    },
    {
      path: 'cost-center/:costCenterId/edit',
      name: 'CostCenterEdit',
      component: CostCenterUpdate,
      meta: { authorities: [Authority.USER] },
    },
    {
      path: 'cost-center/:costCenterId/view',
      name: 'CostCenterView',
      component: CostCenterDetails,
      meta: { authorities: [Authority.USER] },
    },
    {
      path: 'fixed-asset',
      name: 'FixedAsset',
      component: FixedAsset,
      meta: { authorities: [Authority.USER] },
    },
    {
      path: 'fixed-asset/new',
      name: 'FixedAssetCreate',
      component: FixedAssetUpdate,
      meta: { authorities: [Authority.USER] },
    },
    {
      path: 'fixed-asset/:fixedAssetId/edit',
      name: 'FixedAssetEdit',
      component: FixedAssetUpdate,
      meta: { authorities: [Authority.USER] },
    },
    {
      path: 'fixed-asset/:fixedAssetId/view',
      name: 'FixedAssetView',
      component: FixedAssetDetails,
      meta: { authorities: [Authority.USER] },
    },
    {
      path: 'access-control-door',
      name: 'AccessControlDoor',
      component: AccessControlDoor,
      meta: { authorities: [Authority.USER] },
    },
    {
      path: 'access-control-door/new',
      name: 'AccessControlDoorCreate',
      component: AccessControlDoorUpdate,
      meta: { authorities: [Authority.USER] },
    },
    {
      path: 'access-control-door/:accessControlDoorId/edit',
      name: 'AccessControlDoorEdit',
      component: AccessControlDoorUpdate,
      meta: { authorities: [Authority.USER] },
    },
    {
      path: 'access-control-door/:accessControlDoorId/view',
      name: 'AccessControlDoorView',
      component: AccessControlDoorDetails,
      meta: { authorities: [Authority.USER] },
    },
    {
      path: 'access-member',
      name: 'AccessMember',
      component: AccessMember,
      meta: { authorities: [Authority.USER] },
    },
    {
      path: 'access-member/new',
      name: 'AccessMemberCreate',
      component: AccessMemberUpdate,
      meta: { authorities: [Authority.USER] },
    },
    {
      path: 'access-member/:accessMemberId/edit',
      name: 'AccessMemberEdit',
      component: AccessMemberUpdate,
      meta: { authorities: [Authority.USER] },
    },
    {
      path: 'access-member/:accessMemberId/view',
      name: 'AccessMemberView',
      component: AccessMemberDetails,
      meta: { authorities: [Authority.USER] },
    },
    {
      path: 'artemis-configuration',
      name: 'ArtemisConfiguration',
      component: ArtemisConfiguration,
      meta: { authorities: [Authority.USER] },
    },
    {
      path: 'artemis-configuration/new',
      name: 'ArtemisConfigurationCreate',
      component: ArtemisConfigurationUpdate,
      meta: { authorities: [Authority.USER] },
    },
    {
      path: 'artemis-configuration/:artemisConfigurationId/edit',
      name: 'ArtemisConfigurationEdit',
      component: ArtemisConfigurationUpdate,
      meta: { authorities: [Authority.USER] },
    },
    {
      path: 'artemis-configuration/:artemisConfigurationId/view',
      name: 'ArtemisConfigurationView',
      component: ArtemisConfigurationDetails,
      meta: { authorities: [Authority.USER] },
    },
    {
      path: 'door-access-event',
      name: 'DoorAccessEvent',
      component: DoorAccessEvent,
      meta: { authorities: [Authority.USER] },
    },
    {
      path: 'door-access-event/new',
      name: 'DoorAccessEventCreate',
      component: DoorAccessEventUpdate,
      meta: { authorities: [Authority.USER] },
    },
    {
      path: 'door-access-event/:doorAccessEventId/edit',
      name: 'DoorAccessEventEdit',
      component: DoorAccessEventUpdate,
      meta: { authorities: [Authority.USER] },
    },
    {
      path: 'door-access-event/:doorAccessEventId/view',
      name: 'DoorAccessEventView',
      component: DoorAccessEventDetails,
      meta: { authorities: [Authority.USER] },
    },
    {
      path: 'on-site-head-count',
      name: 'OnSiteHeadCount',
      component: OnSiteHeadCount,
      meta: { authorities: [Authority.USER] },
    },
    {
      path: 'on-site-head-count/new',
      name: 'OnSiteHeadCountCreate',
      component: OnSiteHeadCountUpdate,
      meta: { authorities: [Authority.USER] },
    },
    {
      path: 'on-site-head-count/:onSiteHeadCountId/edit',
      name: 'OnSiteHeadCountEdit',
      component: OnSiteHeadCountUpdate,
      meta: { authorities: [Authority.USER] },
    },
    {
      path: 'on-site-head-count/:onSiteHeadCountId/view',
      name: 'OnSiteHeadCountView',
      component: OnSiteHeadCountDetails,
      meta: { authorities: [Authority.USER] },
    },
    {
      path: 'abc-indicator',
      name: 'AbcIndicator',
      component: AbcIndicator,
      meta: { authorities: [Authority.USER] },
    },
    {
      path: 'abc-indicator/new',
      name: 'AbcIndicatorCreate',
      component: AbcIndicatorUpdate,
      meta: { authorities: [Authority.USER] },
    },
    {
      path: 'abc-indicator/:abcIndicatorId/edit',
      name: 'AbcIndicatorEdit',
      component: AbcIndicatorUpdate,
      meta: { authorities: [Authority.USER] },
    },
    {
      path: 'abc-indicator/:abcIndicatorId/view',
      name: 'AbcIndicatorView',
      component: AbcIndicatorDetails,
      meta: { authorities: [Authority.USER] },
    },
    {
      path: 'plant-section',
      name: 'PlantSection',
      component: PlantSection,
      meta: { authorities: [Authority.USER] },
    },
    {
      path: 'plant-section/new',
      name: 'PlantSectionCreate',
      component: PlantSectionUpdate,
      meta: { authorities: [Authority.USER] },
    },
    {
      path: 'plant-section/:plantSectionId/edit',
      name: 'PlantSectionEdit',
      component: PlantSectionUpdate,
      meta: { authorities: [Authority.USER] },
    },
    {
      path: 'plant-section/:plantSectionId/view',
      name: 'PlantSectionView',
      component: PlantSectionDetails,
      meta: { authorities: [Authority.USER] },
    },
    {
      path: 'plant-location',
      name: 'PlantLocation',
      component: PlantLocation,
      meta: { authorities: [Authority.USER] },
    },
    {
      path: 'plant-location/new',
      name: 'PlantLocationCreate',
      component: PlantLocationUpdate,
      meta: { authorities: [Authority.USER] },
    },
    {
      path: 'plant-location/:plantLocationId/edit',
      name: 'PlantLocationEdit',
      component: PlantLocationUpdate,
      meta: { authorities: [Authority.USER] },
    },
    {
      path: 'plant-location/:plantLocationId/view',
      name: 'PlantLocationView',
      component: PlantLocationDetails,
      meta: { authorities: [Authority.USER] },
    },
    {
      path: 'functional-location',
      name: 'FunctionalLocation',
      component: FunctionalLocation,
      meta: { authorities: [Authority.USER] },
    },
    {
      path: 'functional-location/new',
      name: 'FunctionalLocationCreate',
      component: FunctionalLocationUpdate,
      meta: { authorities: [Authority.USER] },
    },
    {
      path: 'functional-location/:functionalLocationId/edit',
      name: 'FunctionalLocationEdit',
      component: FunctionalLocationUpdate,
      meta: { authorities: [Authority.USER] },
    },
    {
      path: 'functional-location/:functionalLocationId/view',
      name: 'FunctionalLocationView',
      component: FunctionalLocationDetails,
      meta: { authorities: [Authority.USER] },
    },
    {
      path: 'equipment-category',
      name: 'EquipmentCategory',
      component: EquipmentCategory,
      meta: { authorities: [Authority.USER] },
    },
    {
      path: 'equipment-category/new',
      name: 'EquipmentCategoryCreate',
      component: EquipmentCategoryUpdate,
      meta: { authorities: [Authority.USER] },
    },
    {
      path: 'equipment-category/:equipmentCategoryId/edit',
      name: 'EquipmentCategoryEdit',
      component: EquipmentCategoryUpdate,
      meta: { authorities: [Authority.USER] },
    },
    {
      path: 'equipment-category/:equipmentCategoryId/view',
      name: 'EquipmentCategoryView',
      component: EquipmentCategoryDetails,
      meta: { authorities: [Authority.USER] },
    },
    {
      path: 'equipment-type',
      name: 'EquipmentType',
      component: EquipmentType,
      meta: { authorities: [Authority.USER] },
    },
    {
      path: 'equipment-type/new',
      name: 'EquipmentTypeCreate',
      component: EquipmentTypeUpdate,
      meta: { authorities: [Authority.USER] },
    },
    {
      path: 'equipment-type/:equipmentTypeId/edit',
      name: 'EquipmentTypeEdit',
      component: EquipmentTypeUpdate,
      meta: { authorities: [Authority.USER] },
    },
    {
      path: 'equipment-type/:equipmentTypeId/view',
      name: 'EquipmentTypeView',
      component: EquipmentTypeDetails,
      meta: { authorities: [Authority.USER] },
    },
    {
      path: 'unit-of-measure',
      name: 'UnitOfMeasure',
      component: UnitOfMeasure,
      meta: { authorities: [Authority.USER] },
    },
    {
      path: 'unit-of-measure/new',
      name: 'UnitOfMeasureCreate',
      component: UnitOfMeasureUpdate,
      meta: { authorities: [Authority.USER] },
    },
    {
      path: 'unit-of-measure/:unitOfMeasureId/edit',
      name: 'UnitOfMeasureEdit',
      component: UnitOfMeasureUpdate,
      meta: { authorities: [Authority.USER] },
    },
    {
      path: 'unit-of-measure/:unitOfMeasureId/view',
      name: 'UnitOfMeasureView',
      component: UnitOfMeasureDetails,
      meta: { authorities: [Authority.USER] },
    },
    {
      path: 'material-type',
      name: 'MaterialType',
      component: MaterialType,
      meta: { authorities: [Authority.USER] },
    },
    {
      path: 'material-type/new',
      name: 'MaterialTypeCreate',
      component: MaterialTypeUpdate,
      meta: { authorities: [Authority.USER] },
    },
    {
      path: 'material-type/:materialTypeId/edit',
      name: 'MaterialTypeEdit',
      component: MaterialTypeUpdate,
      meta: { authorities: [Authority.USER] },
    },
    {
      path: 'material-type/:materialTypeId/view',
      name: 'MaterialTypeView',
      component: MaterialTypeDetails,
      meta: { authorities: [Authority.USER] },
    },
    {
      path: 'material-discipline',
      name: 'MaterialDiscipline',
      component: MaterialDiscipline,
      meta: { authorities: [Authority.USER] },
    },
    {
      path: 'material-discipline/new',
      name: 'MaterialDisciplineCreate',
      component: MaterialDisciplineUpdate,
      meta: { authorities: [Authority.USER] },
    },
    {
      path: 'material-discipline/:materialDisciplineId/edit',
      name: 'MaterialDisciplineEdit',
      component: MaterialDisciplineUpdate,
      meta: { authorities: [Authority.USER] },
    },
    {
      path: 'material-discipline/:materialDisciplineId/view',
      name: 'MaterialDisciplineView',
      component: MaterialDisciplineDetails,
      meta: { authorities: [Authority.USER] },
    },
    {
      path: 'material-category',
      name: 'MaterialCategory',
      component: MaterialCategory,
      meta: { authorities: [Authority.USER] },
    },
    {
      path: 'material-category/new',
      name: 'MaterialCategoryCreate',
      component: MaterialCategoryUpdate,
      meta: { authorities: [Authority.USER] },
    },
    {
      path: 'material-category/:materialCategoryId/edit',
      name: 'MaterialCategoryEdit',
      component: MaterialCategoryUpdate,
      meta: { authorities: [Authority.USER] },
    },
    {
      path: 'material-category/:materialCategoryId/view',
      name: 'MaterialCategoryView',
      component: MaterialCategoryDetails,
      meta: { authorities: [Authority.USER] },
    },
    {
      path: 'instock-type',
      name: 'InstockType',
      component: InstockType,
      meta: { authorities: [Authority.USER] },
    },
    {
      path: 'instock-type/new',
      name: 'InstockTypeCreate',
      component: InstockTypeUpdate,
      meta: { authorities: [Authority.USER] },
    },
    {
      path: 'instock-type/:instockTypeId/edit',
      name: 'InstockTypeEdit',
      component: InstockTypeUpdate,
      meta: { authorities: [Authority.USER] },
    },
    {
      path: 'instock-type/:instockTypeId/view',
      name: 'InstockTypeView',
      component: InstockTypeDetails,
      meta: { authorities: [Authority.USER] },
    },
    {
      path: 'unspsc-code',
      name: 'UnspscCode',
      component: UnspscCode,
      meta: { authorities: [Authority.USER] },
    },
    {
      path: 'unspsc-code/new',
      name: 'UnspscCodeCreate',
      component: UnspscCodeUpdate,
      meta: { authorities: [Authority.USER] },
    },
    {
      path: 'unspsc-code/:unspscCodeId/edit',
      name: 'UnspscCodeEdit',
      component: UnspscCodeUpdate,
      meta: { authorities: [Authority.USER] },
    },
    {
      path: 'unspsc-code/:unspscCodeId/view',
      name: 'UnspscCodeView',
      component: UnspscCodeDetails,
      meta: { authorities: [Authority.USER] },
    },
    {
      path: 'material-inventory',
      name: 'MaterialInventory',
      component: MaterialInventory,
      meta: { authorities: [Authority.USER] },
    },
    {
      path: 'material-inventory/new',
      name: 'MaterialInventoryCreate',
      component: MaterialInventoryUpdate,
      meta: { authorities: [Authority.USER] },
    },
    {
      path: 'material-inventory/:materialInventoryId/edit',
      name: 'MaterialInventoryEdit',
      component: MaterialInventoryUpdate,
      meta: { authorities: [Authority.USER] },
    },
    {
      path: 'material-inventory/:materialInventoryId/view',
      name: 'MaterialInventoryView',
      component: MaterialInventoryDetails,
      meta: { authorities: [Authority.USER] },
    },
    {
      path: 'purchase-request-priority',
      name: 'PurchaseRequestPriority',
      component: PurchaseRequestPriority,
      meta: { authorities: [Authority.USER] },
    },
    {
      path: 'purchase-request-priority/new',
      name: 'PurchaseRequestPriorityCreate',
      component: PurchaseRequestPriorityUpdate,
      meta: { authorities: [Authority.USER] },
    },
    {
      path: 'purchase-request-priority/:purchaseRequestPriorityId/edit',
      name: 'PurchaseRequestPriorityEdit',
      component: PurchaseRequestPriorityUpdate,
      meta: { authorities: [Authority.USER] },
    },
    {
      path: 'purchase-request-priority/:purchaseRequestPriorityId/view',
      name: 'PurchaseRequestPriorityView',
      component: PurchaseRequestPriorityDetails,
      meta: { authorities: [Authority.USER] },
    },
    {
      path: 'purchase-request-category',
      name: 'PurchaseRequestCategory',
      component: PurchaseRequestCategory,
      meta: { authorities: [Authority.USER] },
    },
    {
      path: 'purchase-request-category/new',
      name: 'PurchaseRequestCategoryCreate',
      component: PurchaseRequestCategoryUpdate,
      meta: { authorities: [Authority.USER] },
    },
    {
      path: 'purchase-request-category/:purchaseRequestCategoryId/edit',
      name: 'PurchaseRequestCategoryEdit',
      component: PurchaseRequestCategoryUpdate,
      meta: { authorities: [Authority.USER] },
    },
    {
      path: 'purchase-request-category/:purchaseRequestCategoryId/view',
      name: 'PurchaseRequestCategoryView',
      component: PurchaseRequestCategoryDetails,
      meta: { authorities: [Authority.USER] },
    },
    {
      path: 'procurement-information',
      name: 'ProcurementInformation',
      component: ProcurementInformation,
      meta: { authorities: [Authority.USER] },
    },
    {
      path: 'procurement-information/new',
      name: 'ProcurementInformationCreate',
      component: ProcurementInformationUpdate,
      meta: { authorities: [Authority.USER] },
    },
    {
      path: 'procurement-information/:procurementInformationId/edit',
      name: 'ProcurementInformationEdit',
      component: ProcurementInformationUpdate,
      meta: { authorities: [Authority.USER] },
    },
    {
      path: 'procurement-information/:procurementInformationId/view',
      name: 'ProcurementInformationView',
      component: ProcurementInformationDetails,
      meta: { authorities: [Authority.USER] },
    },
    {
      path: 'ehss-critical-type',
      name: 'EhssCriticalType',
      component: EhssCriticalType,
      meta: { authorities: [Authority.USER] },
    },
    {
      path: 'ehss-critical-type/new',
      name: 'EhssCriticalTypeCreate',
      component: EhssCriticalTypeUpdate,
      meta: { authorities: [Authority.USER] },
    },
    {
      path: 'ehss-critical-type/:ehssCriticalTypeId/edit',
      name: 'EhssCriticalTypeEdit',
      component: EhssCriticalTypeUpdate,
      meta: { authorities: [Authority.USER] },
    },
    {
      path: 'ehss-critical-type/:ehssCriticalTypeId/view',
      name: 'EhssCriticalTypeView',
      component: EhssCriticalTypeDetails,
      meta: { authorities: [Authority.USER] },
    },
    {
      path: 'regulatory-type',
      name: 'RegulatoryType',
      component: RegulatoryType,
      meta: { authorities: [Authority.USER] },
    },
    {
      path: 'regulatory-type/new',
      name: 'RegulatoryTypeCreate',
      component: RegulatoryTypeUpdate,
      meta: { authorities: [Authority.USER] },
    },
    {
      path: 'regulatory-type/:regulatoryTypeId/edit',
      name: 'RegulatoryTypeEdit',
      component: RegulatoryTypeUpdate,
      meta: { authorities: [Authority.USER] },
    },
    {
      path: 'regulatory-type/:regulatoryTypeId/view',
      name: 'RegulatoryTypeView',
      component: RegulatoryTypeDetails,
      meta: { authorities: [Authority.USER] },
    },
    {
      path: 'equipment-status',
      name: 'EquipmentStatus',
      component: EquipmentStatus,
      meta: { authorities: [Authority.USER] },
    },
    {
      path: 'equipment-status/new',
      name: 'EquipmentStatusCreate',
      component: EquipmentStatusUpdate,
      meta: { authorities: [Authority.USER] },
    },
    {
      path: 'equipment-status/:equipmentStatusId/edit',
      name: 'EquipmentStatusEdit',
      component: EquipmentStatusUpdate,
      meta: { authorities: [Authority.USER] },
    },
    {
      path: 'equipment-status/:equipmentStatusId/view',
      name: 'EquipmentStatusView',
      component: EquipmentStatusDetails,
      meta: { authorities: [Authority.USER] },
    },
    {
      path: 'equipment',
      name: 'Equipment',
      component: Equipment,
      meta: { authorities: [Authority.USER] },
    },
    {
      path: 'equipment/new',
      name: 'EquipmentCreate',
      component: EquipmentUpdate,
      meta: { authorities: [Authority.USER] },
    },
    {
      path: 'equipment/:equipmentId/edit',
      name: 'EquipmentEdit',
      component: EquipmentUpdate,
      meta: { authorities: [Authority.USER] },
    },
    {
      path: 'equipment/:equipmentId/view',
      name: 'EquipmentView',
      component: EquipmentDetails,
      meta: { authorities: [Authority.USER] },
    },
    {
      path: 'observation-hazardous',
      name: 'ObservationHazardous',
      component: ObservationHazardous,
      meta: { authorities: [Authority.USER] },
    },
    {
      path: 'observation-hazardous/new',
      name: 'ObservationHazardousCreate',
      component: ObservationHazardousUpdate,
      meta: { authorities: [Authority.USER] },
    },
    {
      path: 'observation-hazardous/:observationHazardousId/edit',
      name: 'ObservationHazardousEdit',
      component: ObservationHazardousUpdate,
      meta: { authorities: [Authority.USER] },
    },
    {
      path: 'observation-hazardous/:observationHazardousId/view',
      name: 'ObservationHazardousView',
      component: ObservationHazardousDetails,
      meta: { authorities: [Authority.USER] },
    },
    {
      path: 'incident-category',
      name: 'IncidentCategory',
      component: IncidentCategory,
      meta: { authorities: [Authority.USER] },
    },
    {
      path: 'incident-category/new',
      name: 'IncidentCategoryCreate',
      component: IncidentCategoryUpdate,
      meta: { authorities: [Authority.USER] },
    },
    {
      path: 'incident-category/:incidentCategoryId/edit',
      name: 'IncidentCategoryEdit',
      component: IncidentCategoryUpdate,
      meta: { authorities: [Authority.USER] },
    },
    {
      path: 'incident-category/:incidentCategoryId/view',
      name: 'IncidentCategoryView',
      component: IncidentCategoryDetails,
      meta: { authorities: [Authority.USER] },
    },
    {
      path: 'incident-severity',
      name: 'IncidentSeverity',
      component: IncidentSeverity,
      meta: { authorities: [Authority.USER] },
    },
    {
      path: 'incident-severity/new',
      name: 'IncidentSeverityCreate',
      component: IncidentSeverityUpdate,
      meta: { authorities: [Authority.USER] },
    },
    {
      path: 'incident-severity/:incidentSeverityId/edit',
      name: 'IncidentSeverityEdit',
      component: IncidentSeverityUpdate,
      meta: { authorities: [Authority.USER] },
    },
    {
      path: 'incident-severity/:incidentSeverityId/view',
      name: 'IncidentSeverityView',
      component: IncidentSeverityDetails,
      meta: { authorities: [Authority.USER] },
    },
    {
      path: 'incident-type',
      name: 'IncidentType',
      component: IncidentType,
      meta: { authorities: [Authority.USER] },
    },
    {
      path: 'incident-type/new',
      name: 'IncidentTypeCreate',
      component: IncidentTypeUpdate,
      meta: { authorities: [Authority.USER] },
    },
    {
      path: 'incident-type/:incidentTypeId/edit',
      name: 'IncidentTypeEdit',
      component: IncidentTypeUpdate,
      meta: { authorities: [Authority.USER] },
    },
    {
      path: 'incident-type/:incidentTypeId/view',
      name: 'IncidentTypeView',
      component: IncidentTypeDetails,
      meta: { authorities: [Authority.USER] },
    },
    {
      path: 'observation-status',
      name: 'ObservationStatus',
      component: ObservationStatus,
      meta: { authorities: [Authority.USER] },
    },
    {
      path: 'observation-status/new',
      name: 'ObservationStatusCreate',
      component: ObservationStatusUpdate,
      meta: { authorities: [Authority.USER] },
    },
    {
      path: 'observation-status/:observationStatusId/edit',
      name: 'ObservationStatusEdit',
      component: ObservationStatusUpdate,
      meta: { authorities: [Authority.USER] },
    },
    {
      path: 'observation-status/:observationStatusId/view',
      name: 'ObservationStatusView',
      component: ObservationStatusDetails,
      meta: { authorities: [Authority.USER] },
    },
    {
      path: 'work-task-category',
      name: 'WorkTaskCategory',
      component: WorkTaskCategory,
      meta: { authorities: [Authority.USER] },
    },
    {
      path: 'work-task-category/new',
      name: 'WorkTaskCategoryCreate',
      component: WorkTaskCategoryUpdate,
      meta: { authorities: [Authority.USER] },
    },
    {
      path: 'work-task-category/:workTaskCategoryId/edit',
      name: 'WorkTaskCategoryEdit',
      component: WorkTaskCategoryUpdate,
      meta: { authorities: [Authority.USER] },
    },
    {
      path: 'work-task-category/:workTaskCategoryId/view',
      name: 'WorkTaskCategoryView',
      component: WorkTaskCategoryDetails,
      meta: { authorities: [Authority.USER] },
    },
    {
      path: 'work-task-priority',
      name: 'WorkTaskPriority',
      component: WorkTaskPriority,
      meta: { authorities: [Authority.USER] },
    },
    {
      path: 'work-task-priority/new',
      name: 'WorkTaskPriorityCreate',
      component: WorkTaskPriorityUpdate,
      meta: { authorities: [Authority.USER] },
    },
    {
      path: 'work-task-priority/:workTaskPriorityId/edit',
      name: 'WorkTaskPriorityEdit',
      component: WorkTaskPriorityUpdate,
      meta: { authorities: [Authority.USER] },
    },
    {
      path: 'work-task-priority/:workTaskPriorityId/view',
      name: 'WorkTaskPriorityView',
      component: WorkTaskPriorityDetails,
      meta: { authorities: [Authority.USER] },
    },
    {
      path: 'work-task',
      name: 'WorkTask',
      component: WorkTask,
      meta: { authorities: [Authority.USER] },
    },
    {
      path: 'work-task/new',
      name: 'WorkTaskCreate',
      component: WorkTaskUpdate,
      meta: { authorities: [Authority.USER] },
    },
    {
      path: 'work-task/:workTaskId/edit',
      name: 'WorkTaskEdit',
      component: WorkTaskUpdate,
      meta: { authorities: [Authority.USER] },
    },
    {
      path: 'work-task/:workTaskId/view',
      name: 'WorkTaskView',
      component: WorkTaskDetails,
      meta: { authorities: [Authority.USER] },
    },
    {
      path: 'dashboard-topic',
      name: 'DashboardTopic',
      component: DashboardTopic,
      meta: { authorities: [Authority.USER] },
    },
    {
      path: 'dashboard-topic/new',
      name: 'DashboardTopicCreate',
      component: DashboardTopicUpdate,
      meta: { authorities: [Authority.USER] },
    },
    {
      path: 'dashboard-topic/:dashboardTopicId/edit',
      name: 'DashboardTopicEdit',
      component: DashboardTopicUpdate,
      meta: { authorities: [Authority.USER] },
    },
    {
      path: 'dashboard-topic/:dashboardTopicId/view',
      name: 'DashboardTopicView',
      component: DashboardTopicDetails,
      meta: { authorities: [Authority.USER] },
    },
    {
      path: 'dashboard-sub-topic',
      name: 'DashboardSubTopic',
      component: DashboardSubTopic,
      meta: { authorities: [Authority.USER] },
    },
    {
      path: 'dashboard-sub-topic/new',
      name: 'DashboardSubTopicCreate',
      component: DashboardSubTopicUpdate,
      meta: { authorities: [Authority.USER] },
    },
    {
      path: 'dashboard-sub-topic/:dashboardSubTopicId/edit',
      name: 'DashboardSubTopicEdit',
      component: DashboardSubTopicUpdate,
      meta: { authorities: [Authority.USER] },
    },
    {
      path: 'dashboard-sub-topic/:dashboardSubTopicId/view',
      name: 'DashboardSubTopicView',
      component: DashboardSubTopicDetails,
      meta: { authorities: [Authority.USER] },
    },
    {
      path: 'dashboard-chart-type',
      name: 'DashboardChartType',
      component: DashboardChartType,
      meta: { authorities: [Authority.USER] },
    },
    {
      path: 'dashboard-chart-type/new',
      name: 'DashboardChartTypeCreate',
      component: DashboardChartTypeUpdate,
      meta: { authorities: [Authority.USER] },
    },
    {
      path: 'dashboard-chart-type/:dashboardChartTypeId/edit',
      name: 'DashboardChartTypeEdit',
      component: DashboardChartTypeUpdate,
      meta: { authorities: [Authority.USER] },
    },
    {
      path: 'dashboard-chart-type/:dashboardChartTypeId/view',
      name: 'DashboardChartTypeView',
      component: DashboardChartTypeDetails,
      meta: { authorities: [Authority.USER] },
    },
    {
      path: 'dashboard-period-type',
      name: 'DashboardPeriodType',
      component: DashboardPeriodType,
      meta: { authorities: [Authority.USER] },
    },
    {
      path: 'dashboard-period-type/new',
      name: 'DashboardPeriodTypeCreate',
      component: DashboardPeriodTypeUpdate,
      meta: { authorities: [Authority.USER] },
    },
    {
      path: 'dashboard-period-type/:dashboardPeriodTypeId/edit',
      name: 'DashboardPeriodTypeEdit',
      component: DashboardPeriodTypeUpdate,
      meta: { authorities: [Authority.USER] },
    },
    {
      path: 'dashboard-period-type/:dashboardPeriodTypeId/view',
      name: 'DashboardPeriodTypeView',
      component: DashboardPeriodTypeDetails,
      meta: { authorities: [Authority.USER] },
    },
    {
      path: 'ot-device',
      name: 'OtDevice',
      component: OtDevice,
      meta: { authorities: [Authority.USER] },
    },
    {
      path: 'ot-device/new',
      name: 'OtDeviceCreate',
      component: OtDeviceUpdate,
      meta: { authorities: [Authority.USER] },
    },
    {
      path: 'ot-device/:otDeviceId/edit',
      name: 'OtDeviceEdit',
      component: OtDeviceUpdate,
      meta: { authorities: [Authority.USER] },
    },
    {
      path: 'ot-device/:otDeviceId/view',
      name: 'OtDeviceView',
      component: OtDeviceDetails,
      meta: { authorities: [Authority.USER] },
    },
    {
      path: 'ot-data-source',
      name: 'OtDataSource',
      component: OtDataSource,
      meta: { authorities: [Authority.USER] },
    },
    {
      path: 'ot-data-source/new',
      name: 'OtDataSourceCreate',
      component: OtDataSourceUpdate,
      meta: { authorities: [Authority.USER] },
    },
    {
      path: 'ot-data-source/:otDataSourceId/edit',
      name: 'OtDataSourceEdit',
      component: OtDataSourceUpdate,
      meta: { authorities: [Authority.USER] },
    },
    {
      path: 'ot-data-source/:otDataSourceId/view',
      name: 'OtDataSourceView',
      component: OtDataSourceDetails,
      meta: { authorities: [Authority.USER] },
    },
    {
      path: 'ot-tag-configuration',
      name: 'OtTagConfiguration',
      component: OtTagConfiguration,
      meta: { authorities: [Authority.USER] },
    },
    {
      path: 'ot-tag-configuration/new',
      name: 'OtTagConfigurationCreate',
      component: OtTagConfigurationUpdate,
      meta: { authorities: [Authority.USER] },
    },
    {
      path: 'ot-tag-configuration/:otTagConfigurationId/edit',
      name: 'OtTagConfigurationEdit',
      component: OtTagConfigurationUpdate,
      meta: { authorities: [Authority.USER] },
    },
    {
      path: 'ot-tag-configuration/:otTagConfigurationId/view',
      name: 'OtTagConfigurationView',
      component: OtTagConfigurationDetails,
      meta: { authorities: [Authority.USER] },
    },
    {
      path: 'reward-recognition',
      name: 'RewardRecognition',
      component: RewardRecognition,
      meta: { authorities: [Authority.USER] },
    },
    {
      path: 'reward-recognition/new',
      name: 'RewardRecognitionCreate',
      component: RewardRecognitionUpdate,
      meta: { authorities: [Authority.USER] },
    },
    {
      path: 'reward-recognition/:rewardRecognitionId/edit',
      name: 'RewardRecognitionEdit',
      component: RewardRecognitionUpdate,
      meta: { authorities: [Authority.USER] },
    },
    {
      path: 'reward-recognition/:rewardRecognitionId/view',
      name: 'RewardRecognitionView',
      component: RewardRecognitionDetails,
      meta: { authorities: [Authority.USER] },
    },
    {
      path: 'safety-operation-day',
      name: 'SafetyOperationDay',
      component: SafetyOperationDay,
      meta: { authorities: [Authority.USER] },
    },
    {
      path: 'safety-operation-day/new',
      name: 'SafetyOperationDayCreate',
      component: SafetyOperationDayUpdate,
      meta: { authorities: [Authority.USER] },
    },
    {
      path: 'safety-operation-day/:safetyOperationDayId/edit',
      name: 'SafetyOperationDayEdit',
      component: SafetyOperationDayUpdate,
      meta: { authorities: [Authority.USER] },
    },
    {
      path: 'safety-operation-day/:safetyOperationDayId/view',
      name: 'SafetyOperationDayView',
      component: SafetyOperationDayDetails,
      meta: { authorities: [Authority.USER] },
    },
    {
      path: 'short-message',
      name: 'ShortMessage',
      component: ShortMessage,
      meta: { authorities: [Authority.USER] },
    },
    {
      path: 'short-message/new',
      name: 'ShortMessageCreate',
      component: ShortMessageUpdate,
      meta: { authorities: [Authority.USER] },
    },
    {
      path: 'short-message/:shortMessageId/edit',
      name: 'ShortMessageEdit',
      component: ShortMessageUpdate,
      meta: { authorities: [Authority.USER] },
    },
    {
      path: 'short-message/:shortMessageId/view',
      name: 'ShortMessageView',
      component: ShortMessageDetails,
      meta: { authorities: [Authority.USER] },
    },
    {
      path: 'alarm-priority',
      name: 'AlarmPriority',
      component: AlarmPriority,
      meta: { authorities: [Authority.USER] },
    },
    {
      path: 'alarm-priority/new',
      name: 'AlarmPriorityCreate',
      component: AlarmPriorityUpdate,
      meta: { authorities: [Authority.USER] },
    },
    {
      path: 'alarm-priority/:alarmPriorityId/edit',
      name: 'AlarmPriorityEdit',
      component: AlarmPriorityUpdate,
      meta: { authorities: [Authority.USER] },
    },
    {
      path: 'alarm-priority/:alarmPriorityId/view',
      name: 'AlarmPriorityView',
      component: AlarmPriorityDetails,
      meta: { authorities: [Authority.USER] },
    },
    {
      path: 'process-alarm-definition',
      name: 'ProcessAlarmDefinition',
      component: ProcessAlarmDefinition,
      meta: { authorities: [Authority.USER] },
    },
    {
      path: 'process-alarm-definition/new',
      name: 'ProcessAlarmDefinitionCreate',
      component: ProcessAlarmDefinitionUpdate,
      meta: { authorities: [Authority.USER] },
    },
    {
      path: 'process-alarm-definition/:processAlarmDefinitionId/edit',
      name: 'ProcessAlarmDefinitionEdit',
      component: ProcessAlarmDefinitionUpdate,
      meta: { authorities: [Authority.USER] },
    },
    {
      path: 'process-alarm-definition/:processAlarmDefinitionId/view',
      name: 'ProcessAlarmDefinitionView',
      component: ProcessAlarmDefinitionDetails,
      meta: { authorities: [Authority.USER] },
    },
    {
      path: 'process-alarm-change-log',
      name: 'ProcessAlarmChangeLog',
      component: ProcessAlarmChangeLog,
      meta: { authorities: [Authority.USER] },
    },
    {
      path: 'process-alarm-change-log/new',
      name: 'ProcessAlarmChangeLogCreate',
      component: ProcessAlarmChangeLogUpdate,
      meta: { authorities: [Authority.USER] },
    },
    {
      path: 'process-alarm-change-log/:processAlarmChangeLogId/edit',
      name: 'ProcessAlarmChangeLogEdit',
      component: ProcessAlarmChangeLogUpdate,
      meta: { authorities: [Authority.USER] },
    },
    {
      path: 'process-alarm-change-log/:processAlarmChangeLogId/view',
      name: 'ProcessAlarmChangeLogView',
      component: ProcessAlarmChangeLogDetails,
      meta: { authorities: [Authority.USER] },
    },
    {
      path: 'product-label-template',
      name: 'ProductLabelTemplate',
      component: ProductLabelTemplate,
      meta: { authorities: [Authority.USER] },
    },
    {
      path: 'product-label-template/new',
      name: 'ProductLabelTemplateCreate',
      component: ProductLabelTemplateUpdate,
      meta: { authorities: [Authority.USER] },
    },
    {
      path: 'product-label-template/:productLabelTemplateId/edit',
      name: 'ProductLabelTemplateEdit',
      component: ProductLabelTemplateUpdate,
      meta: { authorities: [Authority.USER] },
    },
    {
      path: 'product-label-template/:productLabelTemplateId/view',
      name: 'ProductLabelTemplateView',
      component: ProductLabelTemplateDetails,
      meta: { authorities: [Authority.USER] },
    },
    {
      path: 'process-order',
      name: 'ProcessOrder',
      component: ProcessOrder,
      meta: { authorities: [Authority.USER] },
    },
    {
      path: 'process-order/new',
      name: 'ProcessOrderCreate',
      component: ProcessOrderUpdate,
      meta: { authorities: [Authority.USER] },
    },
    {
      path: 'process-order/:processOrderId/edit',
      name: 'ProcessOrderEdit',
      component: ProcessOrderUpdate,
      meta: { authorities: [Authority.USER] },
    },
    {
      path: 'process-order/:processOrderId/view',
      name: 'ProcessOrderView',
      component: ProcessOrderDetails,
      meta: { authorities: [Authority.USER] },
    },
    {
      path: 'special-equipment',
      name: 'SpecialEquipment',
      component: SpecialEquipment,
      meta: { authorities: [Authority.USER] },
    },
    {
      path: 'special-equipment/new',
      name: 'SpecialEquipmentCreate',
      component: SpecialEquipmentUpdate,
      meta: { authorities: [Authority.USER] },
    },
    {
      path: 'special-equipment/:specialEquipmentId/edit',
      name: 'SpecialEquipmentEdit',
      component: SpecialEquipmentUpdate,
      meta: { authorities: [Authority.USER] },
    },
    {
      path: 'special-equipment/:specialEquipmentId/view',
      name: 'SpecialEquipmentView',
      component: SpecialEquipmentDetails,
      meta: { authorities: [Authority.USER] },
    },
    {
      path: 'warehouse',
      name: 'Warehouse',
      component: Warehouse,
      meta: { authorities: [Authority.USER] },
    },
    {
      path: 'warehouse/new',
      name: 'WarehouseCreate',
      component: WarehouseUpdate,
      meta: { authorities: [Authority.USER] },
    },
    {
      path: 'warehouse/:warehouseId/edit',
      name: 'WarehouseEdit',
      component: WarehouseUpdate,
      meta: { authorities: [Authority.USER] },
    },
    {
      path: 'warehouse/:warehouseId/view',
      name: 'WarehouseView',
      component: WarehouseDetails,
      meta: { authorities: [Authority.USER] },
    },
    {
      path: 'ehss-rate',
      name: 'EhssRate',
      component: EhssRate,
      meta: { authorities: [Authority.USER] },
    },
    {
      path: 'ehss-rate/new',
      name: 'EhssRateCreate',
      component: EhssRateUpdate,
      meta: { authorities: [Authority.USER] },
    },
    {
      path: 'ehss-rate/:ehssRateId/edit',
      name: 'EhssRateEdit',
      component: EhssRateUpdate,
      meta: { authorities: [Authority.USER] },
    },
    {
      path: 'ehss-rate/:ehssRateId/view',
      name: 'EhssRateView',
      component: EhssRateDetails,
      meta: { authorities: [Authority.USER] },
    },
    {
      path: 'customer-voice',
      name: 'CustomerVoice',
      component: CustomerVoice,
      meta: { authorities: [Authority.USER] },
    },
    {
      path: 'customer-voice/new',
      name: 'CustomerVoiceCreate',
      component: CustomerVoiceUpdate,
      meta: { authorities: [Authority.USER] },
    },
    {
      path: 'customer-voice/:customerVoiceId/edit',
      name: 'CustomerVoiceEdit',
      component: CustomerVoiceUpdate,
      meta: { authorities: [Authority.USER] },
    },
    {
      path: 'customer-voice/:customerVoiceId/view',
      name: 'CustomerVoiceView',
      component: CustomerVoiceDetails,
      meta: { authorities: [Authority.USER] },
    },
    {
      path: 'quality-issue',
      name: 'QualityIssue',
      component: QualityIssue,
      meta: { authorities: [Authority.USER] },
    },
    {
      path: 'quality-issue/new',
      name: 'QualityIssueCreate',
      component: QualityIssueUpdate,
      meta: { authorities: [Authority.USER] },
    },
    {
      path: 'quality-issue/:qualityIssueId/edit',
      name: 'QualityIssueEdit',
      component: QualityIssueUpdate,
      meta: { authorities: [Authority.USER] },
    },
    {
      path: 'quality-issue/:qualityIssueId/view',
      name: 'QualityIssueView',
      component: QualityIssueDetails,
      meta: { authorities: [Authority.USER] },
    },
    {
      path: 'product-grade',
      name: 'ProductGrade',
      component: ProductGrade,
      meta: { authorities: [Authority.USER] },
    },
    {
      path: 'product-grade/new',
      name: 'ProductGradeCreate',
      component: ProductGradeUpdate,
      meta: { authorities: [Authority.USER] },
    },
    {
      path: 'product-grade/:productGradeId/edit',
      name: 'ProductGradeEdit',
      component: ProductGradeUpdate,
      meta: { authorities: [Authority.USER] },
    },
    {
      path: 'product-grade/:productGradeId/view',
      name: 'ProductGradeView',
      component: ProductGradeDetails,
      meta: { authorities: [Authority.USER] },
    },
    {
      path: 'product-item',
      name: 'ProductItem',
      component: ProductItem,
      meta: { authorities: [Authority.USER] },
    },
    {
      path: 'product-item/new',
      name: 'ProductItemCreate',
      component: ProductItemUpdate,
      meta: { authorities: [Authority.USER] },
    },
    {
      path: 'product-item/:productItemId/edit',
      name: 'ProductItemEdit',
      component: ProductItemUpdate,
      meta: { authorities: [Authority.USER] },
    },
    {
      path: 'product-item/:productItemId/view',
      name: 'ProductItemView',
      component: ProductItemDetails,
      meta: { authorities: [Authority.USER] },
    },
    {
      path: 'on-stream-factor',
      name: 'OnStreamFactor',
      component: OnStreamFactor,
      meta: { authorities: [Authority.USER] },
    },
    {
      path: 'on-stream-factor/new',
      name: 'OnStreamFactorCreate',
      component: OnStreamFactorUpdate,
      meta: { authorities: [Authority.USER] },
    },
    {
      path: 'on-stream-factor/:onStreamFactorId/edit',
      name: 'OnStreamFactorEdit',
      component: OnStreamFactorUpdate,
      meta: { authorities: [Authority.USER] },
    },
    {
      path: 'on-stream-factor/:onStreamFactorId/view',
      name: 'OnStreamFactorView',
      component: OnStreamFactorDetails,
      meta: { authorities: [Authority.USER] },
    },
    {
      path: 'quality-rate',
      name: 'QualityRate',
      component: QualityRate,
      meta: { authorities: [Authority.USER] },
    },
    {
      path: 'quality-rate/new',
      name: 'QualityRateCreate',
      component: QualityRateUpdate,
      meta: { authorities: [Authority.USER] },
    },
    {
      path: 'quality-rate/:qualityRateId/edit',
      name: 'QualityRateEdit',
      component: QualityRateUpdate,
      meta: { authorities: [Authority.USER] },
    },
    {
      path: 'quality-rate/:qualityRateId/view',
      name: 'QualityRateView',
      component: QualityRateDetails,
      meta: { authorities: [Authority.USER] },
    },
    {
      path: 'effective-capability',
      name: 'EffectiveCapability',
      component: EffectiveCapability,
      meta: { authorities: [Authority.USER] },
    },
    {
      path: 'effective-capability/new',
      name: 'EffectiveCapabilityCreate',
      component: EffectiveCapabilityUpdate,
      meta: { authorities: [Authority.USER] },
    },
    {
      path: 'effective-capability/:effectiveCapabilityId/edit',
      name: 'EffectiveCapabilityEdit',
      component: EffectiveCapabilityUpdate,
      meta: { authorities: [Authority.USER] },
    },
    {
      path: 'effective-capability/:effectiveCapabilityId/view',
      name: 'EffectiveCapabilityView',
      component: EffectiveCapabilityDetails,
      meta: { authorities: [Authority.USER] },
    },
    {
      path: 'total-finished-goods',
      name: 'TotalFinishedGoods',
      component: TotalFinishedGoods,
      meta: { authorities: [Authority.USER] },
    },
    {
      path: 'total-finished-goods/new',
      name: 'TotalFinishedGoodsCreate',
      component: TotalFinishedGoodsUpdate,
      meta: { authorities: [Authority.USER] },
    },
    {
      path: 'total-finished-goods/:totalFinishedGoodsId/edit',
      name: 'TotalFinishedGoodsEdit',
      component: TotalFinishedGoodsUpdate,
      meta: { authorities: [Authority.USER] },
    },
    {
      path: 'total-finished-goods/:totalFinishedGoodsId/view',
      name: 'TotalFinishedGoodsView',
      component: TotalFinishedGoodsDetails,
      meta: { authorities: [Authority.USER] },
    },
    {
      path: 'output-per-man-hour',
      name: 'OutputPerManHour',
      component: OutputPerManHour,
      meta: { authorities: [Authority.USER] },
    },
    {
      path: 'output-per-man-hour/new',
      name: 'OutputPerManHourCreate',
      component: OutputPerManHourUpdate,
      meta: { authorities: [Authority.USER] },
    },
    {
      path: 'output-per-man-hour/:outputPerManHourId/edit',
      name: 'OutputPerManHourEdit',
      component: OutputPerManHourUpdate,
      meta: { authorities: [Authority.USER] },
    },
    {
      path: 'output-per-man-hour/:outputPerManHourId/view',
      name: 'OutputPerManHourView',
      component: OutputPerManHourDetails,
      meta: { authorities: [Authority.USER] },
    },
    {
      path: 'mail-template',
      name: 'MailTemplate',
      component: MailTemplate,
      meta: { authorities: [Authority.USER] },
    },
    {
      path: 'mail-template/new',
      name: 'MailTemplateCreate',
      component: MailTemplateUpdate,
      meta: { authorities: [Authority.USER] },
    },
    {
      path: 'mail-template/:mailTemplateId/edit',
      name: 'MailTemplateEdit',
      component: MailTemplateUpdate,
      meta: { authorities: [Authority.USER] },
    },
    {
      path: 'mail-template/:mailTemplateId/view',
      name: 'MailTemplateView',
      component: MailTemplateDetails,
      meta: { authorities: [Authority.USER] },
    },
    {
      path: 'report-define',
      name: 'ReportDefine',
      component: ReportDefine,
      meta: { authorities: [Authority.USER] },
    },
    {
      path: 'report-define/new',
      name: 'ReportDefineCreate',
      component: ReportDefineUpdate,
      meta: { authorities: [Authority.USER] },
    },
    {
      path: 'report-define/:reportDefineId/edit',
      name: 'ReportDefineEdit',
      component: ReportDefineUpdate,
      meta: { authorities: [Authority.USER] },
    },
    {
      path: 'report-define/:reportDefineId/view',
      name: 'ReportDefineView',
      component: ReportDefineDetails,
      meta: { authorities: [Authority.USER] },
    },
    {
      path: 'report-template',
      name: 'ReportTemplate',
      component: ReportTemplate,
      meta: { authorities: [Authority.USER] },
    },
    {
      path: 'report-template/new',
      name: 'ReportTemplateCreate',
      component: ReportTemplateUpdate,
      meta: { authorities: [Authority.USER] },
    },
    {
      path: 'report-template/:reportTemplateId/edit',
      name: 'ReportTemplateEdit',
      component: ReportTemplateUpdate,
      meta: { authorities: [Authority.USER] },
    },
    {
      path: 'report-template/:reportTemplateId/view',
      name: 'ReportTemplateView',
      component: ReportTemplateDetails,
      meta: { authorities: [Authority.USER] },
    },
    {
      path: 'loto-general-information',
      name: 'LotoGeneralInformation',
      component: LotoGeneralInformation,
      meta: { authorities: [Authority.USER] },
    },
    {
      path: 'loto-general-information/new',
      name: 'LotoGeneralInformationCreate',
      component: LotoGeneralInformationUpdate,
      meta: { authorities: [Authority.USER] },
    },
    {
      path: 'loto-general-information/:lotoGeneralInformationId/edit',
      name: 'LotoGeneralInformationEdit',
      component: LotoGeneralInformationUpdate,
      meta: { authorities: [Authority.USER] },
    },
    {
      path: 'loto-general-information/:lotoGeneralInformationId/view',
      name: 'LotoGeneralInformationView',
      component: LotoGeneralInformationDetails,
      meta: { authorities: [Authority.USER] },
    },
    {
      path: 'loto-label-information',
      name: 'LotoLabelInformation',
      component: LotoLabelInformation,
      meta: { authorities: [Authority.USER] },
    },
    {
      path: 'loto-label-information/new',
      name: 'LotoLabelInformationCreate',
      component: LotoLabelInformationUpdate,
      meta: { authorities: [Authority.USER] },
    },
    {
      path: 'loto-label-information/:lotoLabelInformationId/edit',
      name: 'LotoLabelInformationEdit',
      component: LotoLabelInformationUpdate,
      meta: { authorities: [Authority.USER] },
    },
    {
      path: 'loto-label-information/:lotoLabelInformationId/view',
      name: 'LotoLabelInformationView',
      component: LotoLabelInformationDetails,
      meta: { authorities: [Authority.USER] },
    },
    {
      path: 'loto-potential-hazardous',
      name: 'LotoPotentialHazardous',
      component: LotoPotentialHazardous,
      meta: { authorities: [Authority.USER] },
    },
    {
      path: 'loto-potential-hazardous/new',
      name: 'LotoPotentialHazardousCreate',
      component: LotoPotentialHazardousUpdate,
      meta: { authorities: [Authority.USER] },
    },
    {
      path: 'loto-potential-hazardous/:lotoPotentialHazardousId/edit',
      name: 'LotoPotentialHazardousEdit',
      component: LotoPotentialHazardousUpdate,
      meta: { authorities: [Authority.USER] },
    },
    {
      path: 'loto-potential-hazardous/:lotoPotentialHazardousId/view',
      name: 'LotoPotentialHazardousView',
      component: LotoPotentialHazardousDetails,
      meta: { authorities: [Authority.USER] },
    },
    {
      path: 'loto-hazardous-point',
      name: 'LotoHazardousPoint',
      component: LotoHazardousPoint,
      meta: { authorities: [Authority.USER] },
    },
    {
      path: 'loto-hazardous-point/new',
      name: 'LotoHazardousPointCreate',
      component: LotoHazardousPointUpdate,
      meta: { authorities: [Authority.USER] },
    },
    {
      path: 'loto-hazardous-point/:lotoHazardousPointId/edit',
      name: 'LotoHazardousPointEdit',
      component: LotoHazardousPointUpdate,
      meta: { authorities: [Authority.USER] },
    },
    {
      path: 'loto-hazardous-point/:lotoHazardousPointId/view',
      name: 'LotoHazardousPointView',
      component: LotoHazardousPointDetails,
      meta: { authorities: [Authority.USER] },
    },
    {
      path: 'document-access',
      name: 'DocumentAccess',
      component: DocumentAccess,
      meta: { authorities: [Authority.USER] },
    },
    {
      path: 'document-access/new',
      name: 'DocumentAccessCreate',
      component: DocumentAccessUpdate,
      meta: { authorities: [Authority.USER] },
    },
    {
      path: 'document-access/:documentAccessId/edit',
      name: 'DocumentAccessEdit',
      component: DocumentAccessUpdate,
      meta: { authorities: [Authority.USER] },
    },
    {
      path: 'document-access/:documentAccessId/view',
      name: 'DocumentAccessView',
      component: DocumentAccessDetails,
      meta: { authorities: [Authority.USER] },
    },
    {
      path: 'work-permit',
      name: 'WorkPermit',
      component: WorkPermit,
      meta: { authorities: [Authority.USER] },
    },
    {
      path: 'work-permit/new',
      name: 'WorkPermitCreate',
      component: WorkPermitUpdate,
      meta: { authorities: [Authority.USER] },
    },
    {
      path: 'work-permit/:workPermitId/edit',
      name: 'WorkPermitEdit',
      component: WorkPermitUpdate,
      meta: { authorities: [Authority.USER] },
    },
    {
      path: 'work-permit/:workPermitId/view',
      name: 'WorkPermitView',
      component: WorkPermitDetails,
      meta: { authorities: [Authority.USER] },
    },
    {
      path: 'work-permit-approval',
      name: 'WorkPermitApproval',
      component: WorkPermitApproval,
      meta: { authorities: [Authority.USER] },
    },
    {
      path: 'work-permit-approval/new',
      name: 'WorkPermitApprovalCreate',
      component: WorkPermitApprovalUpdate,
      meta: { authorities: [Authority.USER] },
    },
    {
      path: 'work-permit-approval/:workPermitApprovalId/edit',
      name: 'WorkPermitApprovalEdit',
      component: WorkPermitApprovalUpdate,
      meta: { authorities: [Authority.USER] },
    },
    {
      path: 'work-permit-approval/:workPermitApprovalId/view',
      name: 'WorkPermitApprovalView',
      component: WorkPermitApprovalDetails,
      meta: { authorities: [Authority.USER] },
    },
    {
      path: 'hot-work-permit',
      name: 'HotWorkPermit',
      component: HotWorkPermit,
      meta: { authorities: [Authority.USER] },
    },
    {
      path: 'hot-work-permit/new',
      name: 'HotWorkPermitCreate',
      component: HotWorkPermitUpdate,
      meta: { authorities: [Authority.USER] },
    },
    {
      path: 'hot-work-permit/:hotWorkPermitId/edit',
      name: 'HotWorkPermitEdit',
      component: HotWorkPermitUpdate,
      meta: { authorities: [Authority.USER] },
    },
    {
      path: 'hot-work-permit/:hotWorkPermitId/view',
      name: 'HotWorkPermitView',
      component: HotWorkPermitDetails,
      meta: { authorities: [Authority.USER] },
    },
    {
      path: 'confined-space-permit',
      name: 'ConfinedSpacePermit',
      component: ConfinedSpacePermit,
      meta: { authorities: [Authority.USER] },
    },
    {
      path: 'confined-space-permit/new',
      name: 'ConfinedSpacePermitCreate',
      component: ConfinedSpacePermitUpdate,
      meta: { authorities: [Authority.USER] },
    },
    {
      path: 'confined-space-permit/:confinedSpacePermitId/edit',
      name: 'ConfinedSpacePermitEdit',
      component: ConfinedSpacePermitUpdate,
      meta: { authorities: [Authority.USER] },
    },
    {
      path: 'confined-space-permit/:confinedSpacePermitId/view',
      name: 'ConfinedSpacePermitView',
      component: ConfinedSpacePermitDetails,
      meta: { authorities: [Authority.USER] },
    },
    {
      path: 'work-at-height-permit',
      name: 'WorkAtHeightPermit',
      component: WorkAtHeightPermit,
      meta: { authorities: [Authority.USER] },
    },
    {
      path: 'work-at-height-permit/new',
      name: 'WorkAtHeightPermitCreate',
      component: WorkAtHeightPermitUpdate,
      meta: { authorities: [Authority.USER] },
    },
    {
      path: 'work-at-height-permit/:workAtHeightPermitId/edit',
      name: 'WorkAtHeightPermitEdit',
      component: WorkAtHeightPermitUpdate,
      meta: { authorities: [Authority.USER] },
    },
    {
      path: 'work-at-height-permit/:workAtHeightPermitId/view',
      name: 'WorkAtHeightPermitView',
      component: WorkAtHeightPermitDetails,
      meta: { authorities: [Authority.USER] },
    },
    {
      path: 'electrical-work-permit',
      name: 'ElectricalWorkPermit',
      component: ElectricalWorkPermit,
      meta: { authorities: [Authority.USER] },
    },
    {
      path: 'electrical-work-permit/new',
      name: 'ElectricalWorkPermitCreate',
      component: ElectricalWorkPermitUpdate,
      meta: { authorities: [Authority.USER] },
    },
    {
      path: 'electrical-work-permit/:electricalWorkPermitId/edit',
      name: 'ElectricalWorkPermitEdit',
      component: ElectricalWorkPermitUpdate,
      meta: { authorities: [Authority.USER] },
    },
    {
      path: 'electrical-work-permit/:electricalWorkPermitId/view',
      name: 'ElectricalWorkPermitView',
      component: ElectricalWorkPermitDetails,
      meta: { authorities: [Authority.USER] },
    },
    {
      path: 'excavation-permit',
      name: 'ExcavationPermit',
      component: ExcavationPermit,
      meta: { authorities: [Authority.USER] },
    },
    {
      path: 'excavation-permit/new',
      name: 'ExcavationPermitCreate',
      component: ExcavationPermitUpdate,
      meta: { authorities: [Authority.USER] },
    },
    {
      path: 'excavation-permit/:excavationPermitId/edit',
      name: 'ExcavationPermitEdit',
      component: ExcavationPermitUpdate,
      meta: { authorities: [Authority.USER] },
    },
    {
      path: 'excavation-permit/:excavationPermitId/view',
      name: 'ExcavationPermitView',
      component: ExcavationPermitDetails,
      meta: { authorities: [Authority.USER] },
    },
    {
      path: 'rfid-reader-terminal',
      name: 'RfidReaderTerminal',
      component: RfidReaderTerminal,
      meta: { authorities: [Authority.USER] },
    },
    {
      path: 'rfid-reader-terminal/new',
      name: 'RfidReaderTerminalCreate',
      component: RfidReaderTerminalUpdate,
      meta: { authorities: [Authority.USER] },
    },
    {
      path: 'rfid-reader-terminal/:rfidReaderTerminalId/edit',
      name: 'RfidReaderTerminalEdit',
      component: RfidReaderTerminalUpdate,
      meta: { authorities: [Authority.USER] },
    },
    {
      path: 'rfid-reader-terminal/:rfidReaderTerminalId/view',
      name: 'RfidReaderTerminalView',
      component: RfidReaderTerminalDetails,
      meta: { authorities: [Authority.USER] },
    },
    {
      path: 'ppe-type',
      name: 'PpeType',
      component: PpeType,
      meta: { authorities: [Authority.USER] },
    },
    {
      path: 'ppe-type/new',
      name: 'PpeTypeCreate',
      component: PpeTypeUpdate,
      meta: { authorities: [Authority.USER] },
    },
    {
      path: 'ppe-type/:ppeTypeId/edit',
      name: 'PpeTypeEdit',
      component: PpeTypeUpdate,
      meta: { authorities: [Authority.USER] },
    },
    {
      path: 'ppe-type/:ppeTypeId/view',
      name: 'PpeTypeView',
      component: PpeTypeDetails,
      meta: { authorities: [Authority.USER] },
    },
    {
      path: 'work-permit-ppe',
      name: 'WorkPermitPpe',
      component: WorkPermitPpe,
      meta: { authorities: [Authority.USER] },
    },
    {
      path: 'work-permit-ppe/new',
      name: 'WorkPermitPpeCreate',
      component: WorkPermitPpeUpdate,
      meta: { authorities: [Authority.USER] },
    },
    {
      path: 'work-permit-ppe/:workPermitPpeId/edit',
      name: 'WorkPermitPpeEdit',
      component: WorkPermitPpeUpdate,
      meta: { authorities: [Authority.USER] },
    },
    {
      path: 'work-permit-ppe/:workPermitPpeId/view',
      name: 'WorkPermitPpeView',
      component: WorkPermitPpeDetails,
      meta: { authorities: [Authority.USER] },
    },
    {
      path: 'work-permit-risk-analysis',
      name: 'WorkPermitRiskAnalysis',
      component: WorkPermitRiskAnalysis,
      meta: { authorities: [Authority.USER] },
    },
    {
      path: 'work-permit-risk-analysis/new',
      name: 'WorkPermitRiskAnalysisCreate',
      component: WorkPermitRiskAnalysisUpdate,
      meta: { authorities: [Authority.USER] },
    },
    {
      path: 'work-permit-risk-analysis/:workPermitRiskAnalysisId/edit',
      name: 'WorkPermitRiskAnalysisEdit',
      component: WorkPermitRiskAnalysisUpdate,
      meta: { authorities: [Authority.USER] },
    },
    {
      path: 'work-permit-risk-analysis/:workPermitRiskAnalysisId/view',
      name: 'WorkPermitRiskAnalysisView',
      component: WorkPermitRiskAnalysisDetails,
      meta: { authorities: [Authority.USER] },
    },
    {
      path: 'low-temperature-work-permit',
      name: 'LowTemperatureWorkPermit',
      component: LowTemperatureWorkPermit,
      meta: { authorities: [Authority.USER] },
    },
    {
      path: 'low-temperature-work-permit/new',
      name: 'LowTemperatureWorkPermitCreate',
      component: LowTemperatureWorkPermitUpdate,
      meta: { authorities: [Authority.USER] },
    },
    {
      path: 'low-temperature-work-permit/:lowTemperatureWorkPermitId/edit',
      name: 'LowTemperatureWorkPermitEdit',
      component: LowTemperatureWorkPermitUpdate,
      meta: { authorities: [Authority.USER] },
    },
    {
      path: 'low-temperature-work-permit/:lowTemperatureWorkPermitId/view',
      name: 'LowTemperatureWorkPermitView',
      component: LowTemperatureWorkPermitDetails,
      meta: { authorities: [Authority.USER] },
    },
    {
      path: 'radiation-work-permit',
      name: 'RadiationWorkPermit',
      component: RadiationWorkPermit,
      meta: { authorities: [Authority.USER] },
    },
    {
      path: 'radiation-work-permit/new',
      name: 'RadiationWorkPermitCreate',
      component: RadiationWorkPermitUpdate,
      meta: { authorities: [Authority.USER] },
    },
    {
      path: 'radiation-work-permit/:radiationWorkPermitId/edit',
      name: 'RadiationWorkPermitEdit',
      component: RadiationWorkPermitUpdate,
      meta: { authorities: [Authority.USER] },
    },
    {
      path: 'radiation-work-permit/:radiationWorkPermitId/view',
      name: 'RadiationWorkPermitView',
      component: RadiationWorkPermitDetails,
      meta: { authorities: [Authority.USER] },
    },
    {
      path: 'lifting-work-permit',
      name: 'LiftingWorkPermit',
      component: LiftingWorkPermit,
      meta: { authorities: [Authority.USER] },
    },
    {
      path: 'lifting-work-permit/new',
      name: 'LiftingWorkPermitCreate',
      component: LiftingWorkPermitUpdate,
      meta: { authorities: [Authority.USER] },
    },
    {
      path: 'lifting-work-permit/:liftingWorkPermitId/edit',
      name: 'LiftingWorkPermitEdit',
      component: LiftingWorkPermitUpdate,
      meta: { authorities: [Authority.USER] },
    },
    {
      path: 'lifting-work-permit/:liftingWorkPermitId/view',
      name: 'LiftingWorkPermitView',
      component: LiftingWorkPermitDetails,
      meta: { authorities: [Authority.USER] },
    },
    {
      path: 'document',
      name: 'Document',
      component: Document,
      meta: { authorities: [Authority.USER] },
    },
    {
      path: 'document/new',
      name: 'DocumentCreate',
      component: DocumentUpdate,
      meta: { authorities: [Authority.USER] },
    },
    {
      path: 'document/:documentId/edit',
      name: 'DocumentEdit',
      component: DocumentUpdate,
      meta: { authorities: [Authority.USER] },
    },
    {
      path: 'document/:documentId/view',
      name: 'DocumentView',
      component: DocumentDetails,
      meta: { authorities: [Authority.USER] },
    },
    {
      path: 'document-version',
      name: 'DocumentVersion',
      component: DocumentVersion,
      meta: { authorities: [Authority.USER] },
    },
    {
      path: 'document-version/new',
      name: 'DocumentVersionCreate',
      component: DocumentVersionUpdate,
      meta: { authorities: [Authority.USER] },
    },
    {
      path: 'document-version/:documentVersionId/edit',
      name: 'DocumentVersionEdit',
      component: DocumentVersionUpdate,
      meta: { authorities: [Authority.USER] },
    },
    {
      path: 'document-version/:documentVersionId/view',
      name: 'DocumentVersionView',
      component: DocumentVersionDetails,
      meta: { authorities: [Authority.USER] },
    },
    {
      path: 'document-change',
      name: 'DocumentChange',
      component: DocumentChange,
      meta: { authorities: [Authority.USER] },
    },
    {
      path: 'document-change/new',
      name: 'DocumentChangeCreate',
      component: DocumentChangeUpdate,
      meta: { authorities: [Authority.USER] },
    },
    {
      path: 'document-change/:documentChangeId/edit',
      name: 'DocumentChangeEdit',
      component: DocumentChangeUpdate,
      meta: { authorities: [Authority.USER] },
    },
    {
      path: 'document-change/:documentChangeId/view',
      name: 'DocumentChangeView',
      component: DocumentChangeDetails,
      meta: { authorities: [Authority.USER] },
    },
    {
      path: 'rfid-tag',
      name: 'RfidTag',
      component: RfidTag,
      meta: { authorities: [Authority.USER] },
    },
    {
      path: 'rfid-tag/new',
      name: 'RfidTagCreate',
      component: RfidTagUpdate,
      meta: { authorities: [Authority.USER] },
    },
    {
      path: 'rfid-tag/:rfidTagId/edit',
      name: 'RfidTagEdit',
      component: RfidTagUpdate,
      meta: { authorities: [Authority.USER] },
    },
    {
      path: 'rfid-tag/:rfidTagId/view',
      name: 'RfidTagView',
      component: RfidTagDetails,
      meta: { authorities: [Authority.USER] },
    },
    {
      path: 'rfid-read-record',
      name: 'RfidReadRecord',
      component: RfidReadRecord,
      meta: { authorities: [Authority.USER] },
    },
    {
      path: 'rfid-read-record/new',
      name: 'RfidReadRecordCreate',
      component: RfidReadRecordUpdate,
      meta: { authorities: [Authority.USER] },
    },
    {
      path: 'rfid-read-record/:rfidReadRecordId/edit',
      name: 'RfidReadRecordEdit',
      component: RfidReadRecordUpdate,
      meta: { authorities: [Authority.USER] },
    },
    {
      path: 'rfid-read-record/:rfidReadRecordId/view',
      name: 'RfidReadRecordView',
      component: RfidReadRecordDetails,
      meta: { authorities: [Authority.USER] },
    },
    {
      path: 'solar-power-station',
      name: 'SolarPowerStation',
      component: SolarPowerStation,
      meta: { authorities: [Authority.USER] },
    },
    {
      path: 'solar-power-station/new',
      name: 'SolarPowerStationCreate',
      component: SolarPowerStationUpdate,
      meta: { authorities: [Authority.USER] },
    },
    {
      path: 'solar-power-station/:solarPowerStationId/edit',
      name: 'SolarPowerStationEdit',
      component: SolarPowerStationUpdate,
      meta: { authorities: [Authority.USER] },
    },
    {
      path: 'solar-power-station/:solarPowerStationId/view',
      name: 'SolarPowerStationView',
      component: SolarPowerStationDetails,
      meta: { authorities: [Authority.USER] },
    },
    {
      path: 'solar-inverter',
      name: 'SolarInverter',
      component: SolarInverter,
      meta: { authorities: [Authority.USER] },
    },
    {
      path: 'solar-inverter/new',
      name: 'SolarInverterCreate',
      component: SolarInverterUpdate,
      meta: { authorities: [Authority.USER] },
    },
    {
      path: 'solar-inverter/:solarInverterId/edit',
      name: 'SolarInverterEdit',
      component: SolarInverterUpdate,
      meta: { authorities: [Authority.USER] },
    },
    {
      path: 'solar-inverter/:solarInverterId/view',
      name: 'SolarInverterView',
      component: SolarInverterDetails,
      meta: { authorities: [Authority.USER] },
    },
    {
      path: 'solar-panel-model',
      name: 'SolarPanelModel',
      component: SolarPanelModel,
      meta: { authorities: [Authority.USER] },
    },
    {
      path: 'solar-panel-model/new',
      name: 'SolarPanelModelCreate',
      component: SolarPanelModelUpdate,
      meta: { authorities: [Authority.USER] },
    },
    {
      path: 'solar-panel-model/:solarPanelModelId/edit',
      name: 'SolarPanelModelEdit',
      component: SolarPanelModelUpdate,
      meta: { authorities: [Authority.USER] },
    },
    {
      path: 'solar-panel-model/:solarPanelModelId/view',
      name: 'SolarPanelModelView',
      component: SolarPanelModelDetails,
      meta: { authorities: [Authority.USER] },
    },
    {
      path: 'solar-dc-array',
      name: 'SolarDcArray',
      component: SolarDcArray,
      meta: { authorities: [Authority.USER] },
    },
    {
      path: 'solar-dc-array/new',
      name: 'SolarDcArrayCreate',
      component: SolarDcArrayUpdate,
      meta: { authorities: [Authority.USER] },
    },
    {
      path: 'solar-dc-array/:solarDcArrayId/edit',
      name: 'SolarDcArrayEdit',
      component: SolarDcArrayUpdate,
      meta: { authorities: [Authority.USER] },
    },
    {
      path: 'solar-dc-array/:solarDcArrayId/view',
      name: 'SolarDcArrayView',
      component: SolarDcArrayDetails,
      meta: { authorities: [Authority.USER] },
    },
    {
      path: 'solar-inverter-realtime-data',
      name: 'SolarInverterRealtimeData',
      component: SolarInverterRealtimeData,
      meta: { authorities: [Authority.USER] },
    },
    {
      path: 'solar-inverter-realtime-data/new',
      name: 'SolarInverterRealtimeDataCreate',
      component: SolarInverterRealtimeDataUpdate,
      meta: { authorities: [Authority.USER] },
    },
    {
      path: 'solar-inverter-realtime-data/:solarInverterRealtimeDataId/edit',
      name: 'SolarInverterRealtimeDataEdit',
      component: SolarInverterRealtimeDataUpdate,
      meta: { authorities: [Authority.USER] },
    },
    {
      path: 'solar-inverter-realtime-data/:solarInverterRealtimeDataId/view',
      name: 'SolarInverterRealtimeDataView',
      component: SolarInverterRealtimeDataDetails,
      meta: { authorities: [Authority.USER] },
    },
    {
      path: 'solar-generation-history',
      name: 'SolarGenerationHistory',
      component: SolarGenerationHistory,
      meta: { authorities: [Authority.USER] },
    },
    {
      path: 'solar-generation-history/new',
      name: 'SolarGenerationHistoryCreate',
      component: SolarGenerationHistoryUpdate,
      meta: { authorities: [Authority.USER] },
    },
    {
      path: 'solar-generation-history/:solarGenerationHistoryId/edit',
      name: 'SolarGenerationHistoryEdit',
      component: SolarGenerationHistoryUpdate,
      meta: { authorities: [Authority.USER] },
    },
    {
      path: 'solar-generation-history/:solarGenerationHistoryId/view',
      name: 'SolarGenerationHistoryView',
      component: SolarGenerationHistoryDetails,
      meta: { authorities: [Authority.USER] },
    },
    {
      path: 'solar-dc-array-realtime-data',
      name: 'SolarDcArrayRealtimeData',
      component: SolarDcArrayRealtimeData,
      meta: { authorities: [Authority.USER] },
    },
    {
      path: 'solar-dc-array-realtime-data/new',
      name: 'SolarDcArrayRealtimeDataCreate',
      component: SolarDcArrayRealtimeDataUpdate,
      meta: { authorities: [Authority.USER] },
    },
    {
      path: 'solar-dc-array-realtime-data/:solarDcArrayRealtimeDataId/edit',
      name: 'SolarDcArrayRealtimeDataEdit',
      component: SolarDcArrayRealtimeDataUpdate,
      meta: { authorities: [Authority.USER] },
    },
    {
      path: 'solar-dc-array-realtime-data/:solarDcArrayRealtimeDataId/view',
      name: 'SolarDcArrayRealtimeDataView',
      component: SolarDcArrayRealtimeDataDetails,
      meta: { authorities: [Authority.USER] },
    },
    {
      path: 'solar-fault-diagnosis',
      name: 'SolarFaultDiagnosis',
      component: SolarFaultDiagnosis,
      meta: { authorities: [Authority.USER] },
    },
    {
      path: 'solar-fault-diagnosis/new',
      name: 'SolarFaultDiagnosisCreate',
      component: SolarFaultDiagnosisUpdate,
      meta: { authorities: [Authority.USER] },
    },
    {
      path: 'solar-fault-diagnosis/:solarFaultDiagnosisId/edit',
      name: 'SolarFaultDiagnosisEdit',
      component: SolarFaultDiagnosisUpdate,
      meta: { authorities: [Authority.USER] },
    },
    {
      path: 'solar-fault-diagnosis/:solarFaultDiagnosisId/view',
      name: 'SolarFaultDiagnosisView',
      component: SolarFaultDiagnosisDetails,
      meta: { authorities: [Authority.USER] },
    },
    {
      path: 'electricity-consumption',
      name: 'ElectricityConsumption',
      component: ElectricityConsumption,
      meta: { authorities: [Authority.USER] },
    },
    {
      path: 'electricity-consumption/new',
      name: 'ElectricityConsumptionCreate',
      component: ElectricityConsumptionUpdate,
      meta: { authorities: [Authority.USER] },
    },
    {
      path: 'electricity-consumption/:electricityConsumptionId/edit',
      name: 'ElectricityConsumptionEdit',
      component: ElectricityConsumptionUpdate,
      meta: { authorities: [Authority.USER] },
    },
    {
      path: 'electricity-consumption/:electricityConsumptionId/view',
      name: 'ElectricityConsumptionView',
      component: ElectricityConsumptionDetails,
      meta: { authorities: [Authority.USER] },
    },
    {
      path: 'electricity-intensity',
      name: 'ElectricityIntensity',
      component: ElectricityIntensity,
      meta: { authorities: [Authority.USER] },
    },
    {
      path: 'electricity-intensity/new',
      name: 'ElectricityIntensityCreate',
      component: ElectricityIntensityUpdate,
      meta: { authorities: [Authority.USER] },
    },
    {
      path: 'electricity-intensity/:electricityIntensityId/edit',
      name: 'ElectricityIntensityEdit',
      component: ElectricityIntensityUpdate,
      meta: { authorities: [Authority.USER] },
    },
    {
      path: 'electricity-intensity/:electricityIntensityId/view',
      name: 'ElectricityIntensityView',
      component: ElectricityIntensityDetails,
      meta: { authorities: [Authority.USER] },
    },
    {
      path: 'water-intensity',
      name: 'WaterIntensity',
      component: WaterIntensity,
      meta: { authorities: [Authority.USER] },
    },
    {
      path: 'water-intensity/new',
      name: 'WaterIntensityCreate',
      component: WaterIntensityUpdate,
      meta: { authorities: [Authority.USER] },
    },
    {
      path: 'water-intensity/:waterIntensityId/edit',
      name: 'WaterIntensityEdit',
      component: WaterIntensityUpdate,
      meta: { authorities: [Authority.USER] },
    },
    {
      path: 'water-intensity/:waterIntensityId/view',
      name: 'WaterIntensityView',
      component: WaterIntensityDetails,
      meta: { authorities: [Authority.USER] },
    },
    {
      path: 'utility-meter',
      name: 'UtilityMeter',
      component: UtilityMeter,
      meta: { authorities: [Authority.USER] },
    },
    {
      path: 'utility-meter/new',
      name: 'UtilityMeterCreate',
      component: UtilityMeterUpdate,
      meta: { authorities: [Authority.USER] },
    },
    {
      path: 'utility-meter/:utilityMeterId/edit',
      name: 'UtilityMeterEdit',
      component: UtilityMeterUpdate,
      meta: { authorities: [Authority.USER] },
    },
    {
      path: 'utility-meter/:utilityMeterId/view',
      name: 'UtilityMeterView',
      component: UtilityMeterDetails,
      meta: { authorities: [Authority.USER] },
    },
    {
      path: 'water-consumption',
      name: 'WaterConsumption',
      component: WaterConsumption,
      meta: { authorities: [Authority.USER] },
    },
    {
      path: 'water-consumption/new',
      name: 'WaterConsumptionCreate',
      component: WaterConsumptionUpdate,
      meta: { authorities: [Authority.USER] },
    },
    {
      path: 'water-consumption/:waterConsumptionId/edit',
      name: 'WaterConsumptionEdit',
      component: WaterConsumptionUpdate,
      meta: { authorities: [Authority.USER] },
    },
    {
      path: 'water-consumption/:waterConsumptionId/view',
      name: 'WaterConsumptionView',
      component: WaterConsumptionDetails,
      meta: { authorities: [Authority.USER] },
    },
    {
      path: 'utility-cost-record',
      name: 'UtilityCostRecord',
      component: UtilityCostRecord,
      meta: { authorities: [Authority.USER] },
    },
    {
      path: 'utility-cost-record/new',
      name: 'UtilityCostRecordCreate',
      component: UtilityCostRecordUpdate,
      meta: { authorities: [Authority.USER] },
    },
    {
      path: 'utility-cost-record/:utilityCostRecordId/edit',
      name: 'UtilityCostRecordEdit',
      component: UtilityCostRecordUpdate,
      meta: { authorities: [Authority.USER] },
    },
    {
      path: 'utility-cost-record/:utilityCostRecordId/view',
      name: 'UtilityCostRecordView',
      component: UtilityCostRecordDetails,
      meta: { authorities: [Authority.USER] },
    },
    {
      path: 'leave-request',
      name: 'LeaveRequest',
      component: LeaveRequest,
      meta: { authorities: [Authority.USER] },
    },
    {
      path: 'leave-request/new',
      name: 'LeaveRequestCreate',
      component: LeaveRequestUpdate,
      meta: { authorities: [Authority.USER] },
    },
    {
      path: 'leave-request/:leaveRequestId/edit',
      name: 'LeaveRequestEdit',
      component: LeaveRequestUpdate,
      meta: { authorities: [Authority.USER] },
    },
    {
      path: 'leave-request/:leaveRequestId/view',
      name: 'LeaveRequestView',
      component: LeaveRequestDetails,
      meta: { authorities: [Authority.USER] },
    },
    {
      path: 'work-shift',
      name: 'WorkShift',
      component: WorkShift,
      meta: { authorities: [Authority.USER] },
    },
    {
      path: 'work-shift/new',
      name: 'WorkShiftCreate',
      component: WorkShiftUpdate,
      meta: { authorities: [Authority.USER] },
    },
    {
      path: 'work-shift/:workShiftId/edit',
      name: 'WorkShiftEdit',
      component: WorkShiftUpdate,
      meta: { authorities: [Authority.USER] },
    },
    {
      path: 'work-shift/:workShiftId/view',
      name: 'WorkShiftView',
      component: WorkShiftDetails,
      meta: { authorities: [Authority.USER] },
    },
    {
      path: 'production-shift-schedule',
      name: 'ProductionShiftSchedule',
      component: ProductionShiftSchedule,
      meta: { authorities: [Authority.USER] },
    },
    {
      path: 'production-shift-schedule/new',
      name: 'ProductionShiftScheduleCreate',
      component: ProductionShiftScheduleUpdate,
      meta: { authorities: [Authority.USER] },
    },
    {
      path: 'production-shift-schedule/:productionShiftScheduleId/edit',
      name: 'ProductionShiftScheduleEdit',
      component: ProductionShiftScheduleUpdate,
      meta: { authorities: [Authority.USER] },
    },
    {
      path: 'production-shift-schedule/:productionShiftScheduleId/view',
      name: 'ProductionShiftScheduleView',
      component: ProductionShiftScheduleDetails,
      meta: { authorities: [Authority.USER] },
    },
    {
      path: 'shift-assignment',
      name: 'ShiftAssignment',
      component: ShiftAssignment,
      meta: { authorities: [Authority.USER] },
    },
    {
      path: 'shift-assignment/new',
      name: 'ShiftAssignmentCreate',
      component: ShiftAssignmentUpdate,
      meta: { authorities: [Authority.USER] },
    },
    {
      path: 'shift-assignment/:shiftAssignmentId/edit',
      name: 'ShiftAssignmentEdit',
      component: ShiftAssignmentUpdate,
      meta: { authorities: [Authority.USER] },
    },
    {
      path: 'shift-assignment/:shiftAssignmentId/view',
      name: 'ShiftAssignmentView',
      component: ShiftAssignmentDetails,
      meta: { authorities: [Authority.USER] },
    },
    {
      path: 'attendance-record',
      name: 'AttendanceRecord',
      component: AttendanceRecord,
      meta: { authorities: [Authority.USER] },
    },
    {
      path: 'attendance-record/new',
      name: 'AttendanceRecordCreate',
      component: AttendanceRecordUpdate,
      meta: { authorities: [Authority.USER] },
    },
    {
      path: 'attendance-record/:attendanceRecordId/edit',
      name: 'AttendanceRecordEdit',
      component: AttendanceRecordUpdate,
      meta: { authorities: [Authority.USER] },
    },
    {
      path: 'attendance-record/:attendanceRecordId/view',
      name: 'AttendanceRecordView',
      component: AttendanceRecordDetails,
      meta: { authorities: [Authority.USER] },
    },
    {
      path: 'work-hour-summary',
      name: 'WorkHourSummary',
      component: WorkHourSummary,
      meta: { authorities: [Authority.USER] },
    },
    {
      path: 'work-hour-summary/new',
      name: 'WorkHourSummaryCreate',
      component: WorkHourSummaryUpdate,
      meta: { authorities: [Authority.USER] },
    },
    {
      path: 'work-hour-summary/:workHourSummaryId/edit',
      name: 'WorkHourSummaryEdit',
      component: WorkHourSummaryUpdate,
      meta: { authorities: [Authority.USER] },
    },
    {
      path: 'work-hour-summary/:workHourSummaryId/view',
      name: 'WorkHourSummaryView',
      component: WorkHourSummaryDetails,
      meta: { authorities: [Authority.USER] },
    },
    {
      path: 'overtime-register',
      name: 'OvertimeRegister',
      component: OvertimeRegister,
      meta: { authorities: [Authority.USER] },
    },
    {
      path: 'overtime-register/new',
      name: 'OvertimeRegisterCreate',
      component: OvertimeRegisterUpdate,
      meta: { authorities: [Authority.USER] },
    },
    {
      path: 'overtime-register/:overtimeRegisterId/edit',
      name: 'OvertimeRegisterEdit',
      component: OvertimeRegisterUpdate,
      meta: { authorities: [Authority.USER] },
    },
    {
      path: 'overtime-register/:overtimeRegisterId/view',
      name: 'OvertimeRegisterView',
      component: OvertimeRegisterDetails,
      meta: { authorities: [Authority.USER] },
    },
    {
      path: 'production-record',
      name: 'ProductionRecord',
      component: ProductionRecord,
      meta: { authorities: [Authority.USER] },
    },
    {
      path: 'production-record/new',
      name: 'ProductionRecordCreate',
      component: ProductionRecordUpdate,
      meta: { authorities: [Authority.USER] },
    },
    {
      path: 'production-record/:productionRecordId/edit',
      name: 'ProductionRecordEdit',
      component: ProductionRecordUpdate,
      meta: { authorities: [Authority.USER] },
    },
    {
      path: 'production-record/:productionRecordId/view',
      name: 'ProductionRecordView',
      component: ProductionRecordDetails,
      meta: { authorities: [Authority.USER] },
    },
    {
      path: 'project',
      name: 'Project',
      component: Project,
      meta: { authorities: [Authority.USER] },
    },
    {
      path: 'project/new',
      name: 'ProjectCreate',
      component: ProjectUpdate,
      meta: { authorities: [Authority.USER] },
    },
    {
      path: 'project/:projectId/edit',
      name: 'ProjectEdit',
      component: ProjectUpdate,
      meta: { authorities: [Authority.USER] },
    },
    {
      path: 'project/:projectId/view',
      name: 'ProjectView',
      component: ProjectDetails,
      meta: { authorities: [Authority.USER] },
    },
    {
      path: 'project-plan',
      name: 'ProjectPlan',
      component: ProjectPlan,
      meta: { authorities: [Authority.USER] },
    },
    {
      path: 'project-plan/new',
      name: 'ProjectPlanCreate',
      component: ProjectPlanUpdate,
      meta: { authorities: [Authority.USER] },
    },
    {
      path: 'project-plan/:projectPlanId/edit',
      name: 'ProjectPlanEdit',
      component: ProjectPlanUpdate,
      meta: { authorities: [Authority.USER] },
    },
    {
      path: 'project-plan/:projectPlanId/view',
      name: 'ProjectPlanView',
      component: ProjectPlanDetails,
      meta: { authorities: [Authority.USER] },
    },
    {
      path: 'project-task',
      name: 'ProjectTask',
      component: ProjectTask,
      meta: { authorities: [Authority.USER] },
    },
    {
      path: 'project-task/new',
      name: 'ProjectTaskCreate',
      component: ProjectTaskUpdate,
      meta: { authorities: [Authority.USER] },
    },
    {
      path: 'project-task/:projectTaskId/edit',
      name: 'ProjectTaskEdit',
      component: ProjectTaskUpdate,
      meta: { authorities: [Authority.USER] },
    },
    {
      path: 'project-task/:projectTaskId/view',
      name: 'ProjectTaskView',
      component: ProjectTaskDetails,
      meta: { authorities: [Authority.USER] },
    },
    {
      path: 'project-resource-allocation',
      name: 'ProjectResourceAllocation',
      component: ProjectResourceAllocation,
      meta: { authorities: [Authority.USER] },
    },
    {
      path: 'project-resource-allocation/new',
      name: 'ProjectResourceAllocationCreate',
      component: ProjectResourceAllocationUpdate,
      meta: { authorities: [Authority.USER] },
    },
    {
      path: 'project-resource-allocation/:projectResourceAllocationId/edit',
      name: 'ProjectResourceAllocationEdit',
      component: ProjectResourceAllocationUpdate,
      meta: { authorities: [Authority.USER] },
    },
    {
      path: 'project-resource-allocation/:projectResourceAllocationId/view',
      name: 'ProjectResourceAllocationView',
      component: ProjectResourceAllocationDetails,
      meta: { authorities: [Authority.USER] },
    },
    {
      path: 'project-execution-record',
      name: 'ProjectExecutionRecord',
      component: ProjectExecutionRecord,
      meta: { authorities: [Authority.USER] },
    },
    {
      path: 'project-execution-record/new',
      name: 'ProjectExecutionRecordCreate',
      component: ProjectExecutionRecordUpdate,
      meta: { authorities: [Authority.USER] },
    },
    {
      path: 'project-execution-record/:projectExecutionRecordId/edit',
      name: 'ProjectExecutionRecordEdit',
      component: ProjectExecutionRecordUpdate,
      meta: { authorities: [Authority.USER] },
    },
    {
      path: 'project-execution-record/:projectExecutionRecordId/view',
      name: 'ProjectExecutionRecordView',
      component: ProjectExecutionRecordDetails,
      meta: { authorities: [Authority.USER] },
    },
    {
      path: 'project-cost-record',
      name: 'ProjectCostRecord',
      component: ProjectCostRecord,
      meta: { authorities: [Authority.USER] },
    },
    {
      path: 'project-cost-record/new',
      name: 'ProjectCostRecordCreate',
      component: ProjectCostRecordUpdate,
      meta: { authorities: [Authority.USER] },
    },
    {
      path: 'project-cost-record/:projectCostRecordId/edit',
      name: 'ProjectCostRecordEdit',
      component: ProjectCostRecordUpdate,
      meta: { authorities: [Authority.USER] },
    },
    {
      path: 'project-cost-record/:projectCostRecordId/view',
      name: 'ProjectCostRecordView',
      component: ProjectCostRecordDetails,
      meta: { authorities: [Authority.USER] },
    },
    {
      path: 'project-summary',
      name: 'ProjectSummary',
      component: ProjectSummary,
      meta: { authorities: [Authority.USER] },
    },
    {
      path: 'project-summary/new',
      name: 'ProjectSummaryCreate',
      component: ProjectSummaryUpdate,
      meta: { authorities: [Authority.USER] },
    },
    {
      path: 'project-summary/:projectSummaryId/edit',
      name: 'ProjectSummaryEdit',
      component: ProjectSummaryUpdate,
      meta: { authorities: [Authority.USER] },
    },
    {
      path: 'project-summary/:projectSummaryId/view',
      name: 'ProjectSummaryView',
      component: ProjectSummaryDetails,
      meta: { authorities: [Authority.USER] },
    },
    {
      path: 'inspection-standard',
      name: 'InspectionStandard',
      component: InspectionStandard,
      meta: { authorities: [Authority.USER] },
    },
    {
      path: 'inspection-standard/new',
      name: 'InspectionStandardCreate',
      component: InspectionStandardUpdate,
      meta: { authorities: [Authority.USER] },
    },
    {
      path: 'inspection-standard/:inspectionStandardId/edit',
      name: 'InspectionStandardEdit',
      component: InspectionStandardUpdate,
      meta: { authorities: [Authority.USER] },
    },
    {
      path: 'inspection-standard/:inspectionStandardId/view',
      name: 'InspectionStandardView',
      component: InspectionStandardDetails,
      meta: { authorities: [Authority.USER] },
    },
    {
      path: 'inspection-standard-item',
      name: 'InspectionStandardItem',
      component: InspectionStandardItem,
      meta: { authorities: [Authority.USER] },
    },
    {
      path: 'inspection-standard-item/new',
      name: 'InspectionStandardItemCreate',
      component: InspectionStandardItemUpdate,
      meta: { authorities: [Authority.USER] },
    },
    {
      path: 'inspection-standard-item/:inspectionStandardItemId/edit',
      name: 'InspectionStandardItemEdit',
      component: InspectionStandardItemUpdate,
      meta: { authorities: [Authority.USER] },
    },
    {
      path: 'inspection-standard-item/:inspectionStandardItemId/view',
      name: 'InspectionStandardItemView',
      component: InspectionStandardItemDetails,
      meta: { authorities: [Authority.USER] },
    },
    {
      path: 'maintenance-standard',
      name: 'MaintenanceStandard',
      component: MaintenanceStandard,
      meta: { authorities: [Authority.USER] },
    },
    {
      path: 'maintenance-standard/new',
      name: 'MaintenanceStandardCreate',
      component: MaintenanceStandardUpdate,
      meta: { authorities: [Authority.USER] },
    },
    {
      path: 'maintenance-standard/:maintenanceStandardId/edit',
      name: 'MaintenanceStandardEdit',
      component: MaintenanceStandardUpdate,
      meta: { authorities: [Authority.USER] },
    },
    {
      path: 'maintenance-standard/:maintenanceStandardId/view',
      name: 'MaintenanceStandardView',
      component: MaintenanceStandardDetails,
      meta: { authorities: [Authority.USER] },
    },
    {
      path: 'maintenance-standard-item',
      name: 'MaintenanceStandardItem',
      component: MaintenanceStandardItem,
      meta: { authorities: [Authority.USER] },
    },
    {
      path: 'maintenance-standard-item/new',
      name: 'MaintenanceStandardItemCreate',
      component: MaintenanceStandardItemUpdate,
      meta: { authorities: [Authority.USER] },
    },
    {
      path: 'maintenance-standard-item/:maintenanceStandardItemId/edit',
      name: 'MaintenanceStandardItemEdit',
      component: MaintenanceStandardItemUpdate,
      meta: { authorities: [Authority.USER] },
    },
    {
      path: 'maintenance-standard-item/:maintenanceStandardItemId/view',
      name: 'MaintenanceStandardItemView',
      component: MaintenanceStandardItemDetails,
      meta: { authorities: [Authority.USER] },
    },
    {
      path: 'maintenance-condition-rule',
      name: 'MaintenanceConditionRule',
      component: MaintenanceConditionRule,
      meta: { authorities: [Authority.USER] },
    },
    {
      path: 'maintenance-condition-rule/new',
      name: 'MaintenanceConditionRuleCreate',
      component: MaintenanceConditionRuleUpdate,
      meta: { authorities: [Authority.USER] },
    },
    {
      path: 'maintenance-condition-rule/:maintenanceConditionRuleId/edit',
      name: 'MaintenanceConditionRuleEdit',
      component: MaintenanceConditionRuleUpdate,
      meta: { authorities: [Authority.USER] },
    },
    {
      path: 'maintenance-condition-rule/:maintenanceConditionRuleId/view',
      name: 'MaintenanceConditionRuleView',
      component: MaintenanceConditionRuleDetails,
      meta: { authorities: [Authority.USER] },
    },
    {
      path: 'overhaul-standard',
      name: 'OverhaulStandard',
      component: OverhaulStandard,
      meta: { authorities: [Authority.USER] },
    },
    {
      path: 'overhaul-standard/new',
      name: 'OverhaulStandardCreate',
      component: OverhaulStandardUpdate,
      meta: { authorities: [Authority.USER] },
    },
    {
      path: 'overhaul-standard/:overhaulStandardId/edit',
      name: 'OverhaulStandardEdit',
      component: OverhaulStandardUpdate,
      meta: { authorities: [Authority.USER] },
    },
    {
      path: 'overhaul-standard/:overhaulStandardId/view',
      name: 'OverhaulStandardView',
      component: OverhaulStandardDetails,
      meta: { authorities: [Authority.USER] },
    },
    {
      path: 'overhaul-standard-step',
      name: 'OverhaulStandardStep',
      component: OverhaulStandardStep,
      meta: { authorities: [Authority.USER] },
    },
    {
      path: 'overhaul-standard-step/new',
      name: 'OverhaulStandardStepCreate',
      component: OverhaulStandardStepUpdate,
      meta: { authorities: [Authority.USER] },
    },
    {
      path: 'overhaul-standard-step/:overhaulStandardStepId/edit',
      name: 'OverhaulStandardStepEdit',
      component: OverhaulStandardStepUpdate,
      meta: { authorities: [Authority.USER] },
    },
    {
      path: 'overhaul-standard-step/:overhaulStandardStepId/view',
      name: 'OverhaulStandardStepView',
      component: OverhaulStandardStepDetails,
      meta: { authorities: [Authority.USER] },
    },
    {
      path: 'equipment-maintenance-plan',
      name: 'EquipmentMaintenancePlan',
      component: EquipmentMaintenancePlan,
      meta: { authorities: [Authority.USER] },
    },
    {
      path: 'equipment-maintenance-plan/new',
      name: 'EquipmentMaintenancePlanCreate',
      component: EquipmentMaintenancePlanUpdate,
      meta: { authorities: [Authority.USER] },
    },
    {
      path: 'equipment-maintenance-plan/:equipmentMaintenancePlanId/edit',
      name: 'EquipmentMaintenancePlanEdit',
      component: EquipmentMaintenancePlanUpdate,
      meta: { authorities: [Authority.USER] },
    },
    {
      path: 'equipment-maintenance-plan/:equipmentMaintenancePlanId/view',
      name: 'EquipmentMaintenancePlanView',
      component: EquipmentMaintenancePlanDetails,
      meta: { authorities: [Authority.USER] },
    },
    {
      path: 'maintenance-execution',
      name: 'MaintenanceExecution',
      component: MaintenanceExecution,
      meta: { authorities: [Authority.USER] },
    },
    {
      path: 'maintenance-execution/new',
      name: 'MaintenanceExecutionCreate',
      component: MaintenanceExecutionUpdate,
      meta: { authorities: [Authority.USER] },
    },
    {
      path: 'maintenance-execution/:maintenanceExecutionId/edit',
      name: 'MaintenanceExecutionEdit',
      component: MaintenanceExecutionUpdate,
      meta: { authorities: [Authority.USER] },
    },
    {
      path: 'maintenance-execution/:maintenanceExecutionId/view',
      name: 'MaintenanceExecutionView',
      component: MaintenanceExecutionDetails,
      meta: { authorities: [Authority.USER] },
    },
    {
      path: 'maintenance-execution-item',
      name: 'MaintenanceExecutionItem',
      component: MaintenanceExecutionItem,
      meta: { authorities: [Authority.USER] },
    },
    {
      path: 'maintenance-execution-item/new',
      name: 'MaintenanceExecutionItemCreate',
      component: MaintenanceExecutionItemUpdate,
      meta: { authorities: [Authority.USER] },
    },
    {
      path: 'maintenance-execution-item/:maintenanceExecutionItemId/edit',
      name: 'MaintenanceExecutionItemEdit',
      component: MaintenanceExecutionItemUpdate,
      meta: { authorities: [Authority.USER] },
    },
    {
      path: 'maintenance-execution-item/:maintenanceExecutionItemId/view',
      name: 'MaintenanceExecutionItemView',
      component: MaintenanceExecutionItemDetails,
      meta: { authorities: [Authority.USER] },
    },
    {
      path: 'fixed-asset-inventory',
      name: 'FixedAssetInventory',
      component: FixedAssetInventory,
      meta: { authorities: [Authority.USER] },
    },
    {
      path: 'fixed-asset-inventory/new',
      name: 'FixedAssetInventoryCreate',
      component: FixedAssetInventoryUpdate,
      meta: { authorities: [Authority.USER] },
    },
    {
      path: 'fixed-asset-inventory/:fixedAssetInventoryId/edit',
      name: 'FixedAssetInventoryEdit',
      component: FixedAssetInventoryUpdate,
      meta: { authorities: [Authority.USER] },
    },
    {
      path: 'fixed-asset-inventory/:fixedAssetInventoryId/view',
      name: 'FixedAssetInventoryView',
      component: FixedAssetInventoryDetails,
      meta: { authorities: [Authority.USER] },
    },
    {
      path: 'fixed-asset-inventory-item',
      name: 'FixedAssetInventoryItem',
      component: FixedAssetInventoryItem,
      meta: { authorities: [Authority.USER] },
    },
    {
      path: 'fixed-asset-inventory-item/new',
      name: 'FixedAssetInventoryItemCreate',
      component: FixedAssetInventoryItemUpdate,
      meta: { authorities: [Authority.USER] },
    },
    {
      path: 'fixed-asset-inventory-item/:fixedAssetInventoryItemId/edit',
      name: 'FixedAssetInventoryItemEdit',
      component: FixedAssetInventoryItemUpdate,
      meta: { authorities: [Authority.USER] },
    },
    {
      path: 'fixed-asset-inventory-item/:fixedAssetInventoryItemId/view',
      name: 'FixedAssetInventoryItemView',
      component: FixedAssetInventoryItemDetails,
      meta: { authorities: [Authority.USER] },
    },
    {
      path: 'material-stock-balance',
      name: 'MaterialStockBalance',
      component: MaterialStockBalance,
      meta: { authorities: [Authority.USER] },
    },
    {
      path: 'material-stock-balance/new',
      name: 'MaterialStockBalanceCreate',
      component: MaterialStockBalanceUpdate,
      meta: { authorities: [Authority.USER] },
    },
    {
      path: 'material-stock-balance/:materialStockBalanceId/edit',
      name: 'MaterialStockBalanceEdit',
      component: MaterialStockBalanceUpdate,
      meta: { authorities: [Authority.USER] },
    },
    {
      path: 'material-stock-balance/:materialStockBalanceId/view',
      name: 'MaterialStockBalanceView',
      component: MaterialStockBalanceDetails,
      meta: { authorities: [Authority.USER] },
    },
    {
      path: 'material-stock-document',
      name: 'MaterialStockDocument',
      component: MaterialStockDocument,
      meta: { authorities: [Authority.USER] },
    },
    {
      path: 'material-stock-document/new',
      name: 'MaterialStockDocumentCreate',
      component: MaterialStockDocumentUpdate,
      meta: { authorities: [Authority.USER] },
    },
    {
      path: 'material-stock-document/:materialStockDocumentId/edit',
      name: 'MaterialStockDocumentEdit',
      component: MaterialStockDocumentUpdate,
      meta: { authorities: [Authority.USER] },
    },
    {
      path: 'material-stock-document/:materialStockDocumentId/view',
      name: 'MaterialStockDocumentView',
      component: MaterialStockDocumentDetails,
      meta: { authorities: [Authority.USER] },
    },
    {
      path: 'material-stock-line',
      name: 'MaterialStockLine',
      component: MaterialStockLine,
      meta: { authorities: [Authority.USER] },
    },
    {
      path: 'material-stock-line/new',
      name: 'MaterialStockLineCreate',
      component: MaterialStockLineUpdate,
      meta: { authorities: [Authority.USER] },
    },
    {
      path: 'material-stock-line/:materialStockLineId/edit',
      name: 'MaterialStockLineEdit',
      component: MaterialStockLineUpdate,
      meta: { authorities: [Authority.USER] },
    },
    {
      path: 'material-stock-line/:materialStockLineId/view',
      name: 'MaterialStockLineView',
      component: MaterialStockLineDetails,
      meta: { authorities: [Authority.USER] },
    },
    {
      path: 'material-stock-reconciliation',
      name: 'MaterialStockReconciliation',
      component: MaterialStockReconciliation,
      meta: { authorities: [Authority.USER] },
    },
    {
      path: 'material-stock-reconciliation/new',
      name: 'MaterialStockReconciliationCreate',
      component: MaterialStockReconciliationUpdate,
      meta: { authorities: [Authority.USER] },
    },
    {
      path: 'material-stock-reconciliation/:materialStockReconciliationId/edit',
      name: 'MaterialStockReconciliationEdit',
      component: MaterialStockReconciliationUpdate,
      meta: { authorities: [Authority.USER] },
    },
    {
      path: 'material-stock-reconciliation/:materialStockReconciliationId/view',
      name: 'MaterialStockReconciliationView',
      component: MaterialStockReconciliationDetails,
      meta: { authorities: [Authority.USER] },
    },
    {
      path: 'stock-location',
      name: 'StockLocation',
      component: StockLocation,
      meta: { authorities: [Authority.USER] },
    },
    {
      path: 'stock-location/new',
      name: 'StockLocationCreate',
      component: StockLocationUpdate,
      meta: { authorities: [Authority.USER] },
    },
    {
      path: 'stock-location/:stockLocationId/edit',
      name: 'StockLocationEdit',
      component: StockLocationUpdate,
      meta: { authorities: [Authority.USER] },
    },
    {
      path: 'stock-location/:stockLocationId/view',
      name: 'StockLocationView',
      component: StockLocationDetails,
      meta: { authorities: [Authority.USER] },
    },
    {
      path: 'dashboard-carousel',
      name: 'DashboardCarousel',
      component: DashboardCarousel,
      meta: { authorities: [Authority.USER] },
    },
    {
      path: 'dashboard-carousel/new',
      name: 'DashboardCarouselCreate',
      component: DashboardCarouselUpdate,
      meta: { authorities: [Authority.USER] },
    },
    {
      path: 'dashboard-carousel/:dashboardCarouselId/edit',
      name: 'DashboardCarouselEdit',
      component: DashboardCarouselUpdate,
      meta: { authorities: [Authority.USER] },
    },
    {
      path: 'dashboard-carousel/:dashboardCarouselId/view',
      name: 'DashboardCarouselView',
      component: DashboardCarouselDetails,
      meta: { authorities: [Authority.USER] },
    },
    {
      path: 'menu-item',
      name: 'MenuItem',
      component: MenuItem,
      meta: { authorities: [Authority.USER] },
    },
    {
      path: 'menu-item/new',
      name: 'MenuItemCreate',
      component: MenuItemUpdate,
      meta: { authorities: [Authority.USER] },
    },
    {
      path: 'menu-item/:menuItemId/edit',
      name: 'MenuItemEdit',
      component: MenuItemUpdate,
      meta: { authorities: [Authority.USER] },
    },
    {
      path: 'menu-item/:menuItemId/view',
      name: 'MenuItemView',
      component: MenuItemDetails,
      meta: { authorities: [Authority.USER] },
    },
    {
      path: 'table-column',
      name: 'TableColumn',
      component: TableColumn,
      meta: { authorities: [Authority.USER] },
    },
    {
      path: 'table-column/new',
      name: 'TableColumnCreate',
      component: TableColumnUpdate,
      meta: { authorities: [Authority.USER] },
    },
    {
      path: 'table-column/:tableColumnId/edit',
      name: 'TableColumnEdit',
      component: TableColumnUpdate,
      meta: { authorities: [Authority.USER] },
    },
    {
      path: 'table-column/:tableColumnId/view',
      name: 'TableColumnView',
      component: TableColumnDetails,
      meta: { authorities: [Authority.USER] },
    },
    {
      path: 'language-translation',
      name: 'LanguageTranslation',
      component: LanguageTranslation,
      meta: { authorities: [Authority.USER] },
    },
    {
      path: 'language-translation/new',
      name: 'LanguageTranslationCreate',
      component: LanguageTranslationUpdate,
      meta: { authorities: [Authority.USER] },
    },
    {
      path: 'language-translation/:languageTranslationId/edit',
      name: 'LanguageTranslationEdit',
      component: LanguageTranslationUpdate,
      meta: { authorities: [Authority.USER] },
    },
    {
      path: 'language-translation/:languageTranslationId/view',
      name: 'LanguageTranslationView',
      component: LanguageTranslationDetails,
      meta: { authorities: [Authority.USER] },
    },
    {
      path: 'material-instock',
      name: 'MaterialInstock',
      component: MaterialInstock,
      meta: { authorities: [Authority.USER] },
    },
    {
      path: 'material-instock/new',
      name: 'MaterialInstockCreate',
      component: MaterialInstockUpdate,
      meta: { authorities: [Authority.USER] },
    },
    {
      path: 'material-instock/:materialInstockId/edit',
      name: 'MaterialInstockEdit',
      component: MaterialInstockUpdate,
      meta: { authorities: [Authority.USER] },
    },
    {
      path: 'material-instock/:materialInstockId/view',
      name: 'MaterialInstockView',
      component: MaterialInstockDetails,
      meta: { authorities: [Authority.USER] },
    },
    {
      path: 'material-outstock',
      name: 'MaterialOutstock',
      component: MaterialOutstock,
      meta: { authorities: [Authority.USER] },
    },
    {
      path: 'material-outstock/new',
      name: 'MaterialOutstockCreate',
      component: MaterialOutstockUpdate,
      meta: { authorities: [Authority.USER] },
    },
    {
      path: 'material-outstock/:materialOutstockId/edit',
      name: 'MaterialOutstockEdit',
      component: MaterialOutstockUpdate,
      meta: { authorities: [Authority.USER] },
    },
    {
      path: 'material-outstock/:materialOutstockId/view',
      name: 'MaterialOutstockView',
      component: MaterialOutstockDetails,
      meta: { authorities: [Authority.USER] },
    },
    {
      path: 'material-inventory-count',
      name: 'MaterialInventoryCount',
      component: MaterialInventoryCount,
      meta: { authorities: [Authority.USER] },
    },
    {
      path: 'material-inventory-count/new',
      name: 'MaterialInventoryCountCreate',
      component: MaterialInventoryCountUpdate,
      meta: { authorities: [Authority.USER] },
    },
    {
      path: 'material-inventory-count/:materialInventoryCountId/edit',
      name: 'MaterialInventoryCountEdit',
      component: MaterialInventoryCountUpdate,
      meta: { authorities: [Authority.USER] },
    },
    {
      path: 'material-inventory-count/:materialInventoryCountId/view',
      name: 'MaterialInventoryCountView',
      component: MaterialInventoryCountDetails,
      meta: { authorities: [Authority.USER] },
    },
    {
      path: 'material-inventory-count-item',
      name: 'MaterialInventoryCountItem',
      component: MaterialInventoryCountItem,
      meta: { authorities: [Authority.USER] },
    },
    {
      path: 'material-inventory-count-item/new',
      name: 'MaterialInventoryCountItemCreate',
      component: MaterialInventoryCountItemUpdate,
      meta: { authorities: [Authority.USER] },
    },
    {
      path: 'material-inventory-count-item/:materialInventoryCountItemId/edit',
      name: 'MaterialInventoryCountItemEdit',
      component: MaterialInventoryCountItemUpdate,
      meta: { authorities: [Authority.USER] },
    },
    {
      path: 'material-inventory-count-item/:materialInventoryCountItemId/view',
      name: 'MaterialInventoryCountItemView',
      component: MaterialInventoryCountItemDetails,
      meta: { authorities: [Authority.USER] },
    },
    {
      path: 'visitor-registration',
      name: 'VisitorRegistration',
      component: VisitorRegistration,
      meta: { authorities: [Authority.USER] },
    },
    {
      path: 'visitor-registration/new',
      name: 'VisitorRegistrationCreate',
      component: VisitorRegistrationUpdate,
      meta: { authorities: [Authority.USER] },
    },
    {
      path: 'visitor-registration/:visitorRegistrationId/edit',
      name: 'VisitorRegistrationEdit',
      component: VisitorRegistrationUpdate,
      meta: { authorities: [Authority.USER] },
    },
    {
      path: 'visitor-registration/:visitorRegistrationId/view',
      name: 'VisitorRegistrationView',
      component: VisitorRegistrationDetails,
      meta: { authorities: [Authority.USER] },
    },
    // jhipster-needle-add-entity-to-router - JHipster will add entities to the router here
  ],
};
