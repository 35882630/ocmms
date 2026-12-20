<template>
  <div>
    <b-dropdown-item to="/asset-status">
      <font-awesome-icon icon="asterisk" />
      <span>{{ t$('global.menu.entities.assetStatus') }}</span>
    </b-dropdown-item>
    <b-dropdown-item to="/asset-type">
      <font-awesome-icon icon="asterisk" />
      <span>{{ t$('global.menu.entities.assetType') }}</span>
    </b-dropdown-item>
    <b-dropdown-item to="/organization">
      <font-awesome-icon icon="asterisk" />
      <span>{{ t$('global.menu.entities.organization') }}</span>
    </b-dropdown-item>
    <b-dropdown-item to="/organization-member">
      <font-awesome-icon icon="asterisk" />
      <span>{{ t$('global.menu.entities.organizationMember') }}</span>
    </b-dropdown-item>
    <b-dropdown-item to="/currency">
      <font-awesome-icon icon="asterisk" />
      <span>{{ t$('global.menu.entities.currency') }}</span>
    </b-dropdown-item>
    <b-dropdown-item to="/cost-center">
      <font-awesome-icon icon="asterisk" />
      <span>{{ t$('global.menu.entities.costCenter') }}</span>
    </b-dropdown-item>
    <b-dropdown-item to="/fixed-asset">
      <font-awesome-icon icon="asterisk" />
      <span>{{ t$('global.menu.entities.fixedAsset') }}</span>
    </b-dropdown-item>
    <b-dropdown-item to="/access-control-door">
      <font-awesome-icon icon="asterisk" />
      <span>{{ t$('global.menu.entities.accessControlDoor') }}</span>
    </b-dropdown-item>
    <b-dropdown-item to="/access-member">
      <font-awesome-icon icon="asterisk" />
      <span>{{ t$('global.menu.entities.accessMember') }}</span>
    </b-dropdown-item>
    <b-dropdown-item to="/artemis-configuration">
      <font-awesome-icon icon="asterisk" />
      <span>{{ t$('global.menu.entities.artemisConfiguration') }}</span>
    </b-dropdown-item>
    <b-dropdown-item to="/door-access-event">
      <font-awesome-icon icon="asterisk" />
      <span>{{ t$('global.menu.entities.doorAccessEvent') }}</span>
    </b-dropdown-item>
    <b-dropdown-item to="/on-site-head-count">
      <font-awesome-icon icon="asterisk" />
      <span>{{ t$('global.menu.entities.onSiteHeadCount') }}</span>
    </b-dropdown-item>
    <b-dropdown-item to="/abc-indicator">
      <font-awesome-icon icon="asterisk" />
      <span>{{ t$('global.menu.entities.abcIndicator') }}</span>
    </b-dropdown-item>
    <b-dropdown-item to="/plant-section">
      <font-awesome-icon icon="asterisk" />
      <span>{{ t$('global.menu.entities.plantSection') }}</span>
    </b-dropdown-item>
    <b-dropdown-item to="/plant-location">
      <font-awesome-icon icon="asterisk" />
      <span>{{ t$('global.menu.entities.plantLocation') }}</span>
    </b-dropdown-item>
    <b-dropdown-item to="/functional-location">
      <font-awesome-icon icon="asterisk" />
      <span>{{ t$('global.menu.entities.functionalLocation') }}</span>
    </b-dropdown-item>
    <b-dropdown-item to="/equipment-category">
      <font-awesome-icon icon="asterisk" />
      <span>{{ t$('global.menu.entities.equipmentCategory') }}</span>
    </b-dropdown-item>
    <b-dropdown-item to="/equipment-type">
      <font-awesome-icon icon="asterisk" />
      <span>{{ t$('global.menu.entities.equipmentType') }}</span>
    </b-dropdown-item>
    <b-dropdown-item to="/unit-of-measure">
      <font-awesome-icon icon="asterisk" />
      <span>{{ t$('global.menu.entities.unitOfMeasure') }}</span>
    </b-dropdown-item>
    <b-dropdown-item to="/material-type">
      <font-awesome-icon icon="asterisk" />
      <span>{{ t$('global.menu.entities.materialType') }}</span>
    </b-dropdown-item>
    <b-dropdown-item to="/material-discipline">
      <font-awesome-icon icon="asterisk" />
      <span>{{ t$('global.menu.entities.materialDiscipline') }}</span>
    </b-dropdown-item>
    <b-dropdown-item to="/material-category">
      <font-awesome-icon icon="asterisk" />
      <span>{{ t$('global.menu.entities.materialCategory') }}</span>
    </b-dropdown-item>
    <b-dropdown-item to="/instock-type">
      <font-awesome-icon icon="asterisk" />
      <span>{{ t$('global.menu.entities.instockType') }}</span>
    </b-dropdown-item>
    <b-dropdown-item to="/unspsc-code">
      <font-awesome-icon icon="asterisk" />
      <span>{{ t$('global.menu.entities.unspscCode') }}</span>
    </b-dropdown-item>
    <b-dropdown-item to="/material-inventory">
      <font-awesome-icon icon="asterisk" />
      <span>{{ t$('global.menu.entities.materialInventory') }}</span>
    </b-dropdown-item>
    <b-dropdown-item to="/purchase-request-priority">
      <font-awesome-icon icon="asterisk" />
      <span>{{ t$('global.menu.entities.purchaseRequestPriority') }}</span>
    </b-dropdown-item>
    <b-dropdown-item to="/purchase-request-category">
      <font-awesome-icon icon="asterisk" />
      <span>{{ t$('global.menu.entities.purchaseRequestCategory') }}</span>
    </b-dropdown-item>
    <b-dropdown-item to="/procurement-information">
      <font-awesome-icon icon="asterisk" />
      <span>{{ t$('global.menu.entities.procurementInformation') }}</span>
    </b-dropdown-item>
    <b-dropdown-item to="/ehss-critical-type">
      <font-awesome-icon icon="asterisk" />
      <span>{{ t$('global.menu.entities.ehssCriticalType') }}</span>
    </b-dropdown-item>
    <b-dropdown-item to="/regulatory-type">
      <font-awesome-icon icon="asterisk" />
      <span>{{ t$('global.menu.entities.regulatoryType') }}</span>
    </b-dropdown-item>
    <b-dropdown-item to="/equipment-status">
      <font-awesome-icon icon="asterisk" />
      <span>{{ t$('global.menu.entities.equipmentStatus') }}</span>
    </b-dropdown-item>
    <b-dropdown-item to="/equipment">
      <font-awesome-icon icon="asterisk" />
      <span>{{ t$('global.menu.entities.equipment') }}</span>
    </b-dropdown-item>
    <b-dropdown-item to="/observation-hazardous">
      <font-awesome-icon icon="asterisk" />
      <span>{{ t$('global.menu.entities.observationHazardous') }}</span>
    </b-dropdown-item>
    <b-dropdown-item to="/incident-category">
      <font-awesome-icon icon="asterisk" />
      <span>{{ t$('global.menu.entities.incidentCategory') }}</span>
    </b-dropdown-item>
    <b-dropdown-item to="/incident-severity">
      <font-awesome-icon icon="asterisk" />
      <span>{{ t$('global.menu.entities.incidentSeverity') }}</span>
    </b-dropdown-item>
    <b-dropdown-item to="/incident-type">
      <font-awesome-icon icon="asterisk" />
      <span>{{ t$('global.menu.entities.incidentType') }}</span>
    </b-dropdown-item>
    <b-dropdown-item to="/observation-status">
      <font-awesome-icon icon="asterisk" />
      <span>{{ t$('global.menu.entities.observationStatus') }}</span>
    </b-dropdown-item>
    <b-dropdown-item to="/work-task-category">
      <font-awesome-icon icon="asterisk" />
      <span>{{ t$('global.menu.entities.workTaskCategory') }}</span>
    </b-dropdown-item>
    <b-dropdown-item to="/work-task-priority">
      <font-awesome-icon icon="asterisk" />
      <span>{{ t$('global.menu.entities.workTaskPriority') }}</span>
    </b-dropdown-item>
    <b-dropdown-item to="/work-task">
      <font-awesome-icon icon="asterisk" />
      <span>{{ t$('global.menu.entities.workTask') }}</span>
    </b-dropdown-item>
    <b-dropdown-item to="/dashboard-topic">
      <font-awesome-icon icon="asterisk" />
      <span>{{ t$('global.menu.entities.dashboardTopic') }}</span>
    </b-dropdown-item>
    <b-dropdown-item to="/dashboard-sub-topic">
      <font-awesome-icon icon="asterisk" />
      <span>{{ t$('global.menu.entities.dashboardSubTopic') }}</span>
    </b-dropdown-item>
    <b-dropdown-item to="/dashboard-chart-type">
      <font-awesome-icon icon="asterisk" />
      <span>{{ t$('global.menu.entities.dashboardChartType') }}</span>
    </b-dropdown-item>
    <b-dropdown-item to="/dashboard-period-type">
      <font-awesome-icon icon="asterisk" />
      <span>{{ t$('global.menu.entities.dashboardPeriodType') }}</span>
    </b-dropdown-item>
    <b-dropdown-item to="/ot-device">
      <font-awesome-icon icon="asterisk" />
      <span>{{ t$('global.menu.entities.otDevice') }}</span>
    </b-dropdown-item>
    <b-dropdown-item to="/ot-data-source">
      <font-awesome-icon icon="asterisk" />
      <span>{{ t$('global.menu.entities.otDataSource') }}</span>
    </b-dropdown-item>
    <b-dropdown-item to="/ot-tag-configuration">
      <font-awesome-icon icon="asterisk" />
      <span>{{ t$('global.menu.entities.otTagConfiguration') }}</span>
    </b-dropdown-item>
    <b-dropdown-item to="/reward-recognition">
      <font-awesome-icon icon="asterisk" />
      <span>{{ t$('global.menu.entities.rewardRecognition') }}</span>
    </b-dropdown-item>
    <b-dropdown-item to="/safety-operation-day">
      <font-awesome-icon icon="asterisk" />
      <span>{{ t$('global.menu.entities.safetyOperationDay') }}</span>
    </b-dropdown-item>
    <b-dropdown-item to="/short-message">
      <font-awesome-icon icon="asterisk" />
      <span>{{ t$('global.menu.entities.shortMessage') }}</span>
    </b-dropdown-item>
    <b-dropdown-item to="/alarm-priority">
      <font-awesome-icon icon="asterisk" />
      <span>{{ t$('global.menu.entities.alarmPriority') }}</span>
    </b-dropdown-item>
    <b-dropdown-item to="/process-alarm-definition">
      <font-awesome-icon icon="asterisk" />
      <span>{{ t$('global.menu.entities.processAlarmDefinition') }}</span>
    </b-dropdown-item>
    <b-dropdown-item to="/process-alarm-change-log">
      <font-awesome-icon icon="asterisk" />
      <span>{{ t$('global.menu.entities.processAlarmChangeLog') }}</span>
    </b-dropdown-item>
    <b-dropdown-item to="/product-label-template">
      <font-awesome-icon icon="asterisk" />
      <span>{{ t$('global.menu.entities.productLabelTemplate') }}</span>
    </b-dropdown-item>
    <b-dropdown-item to="/process-order">
      <font-awesome-icon icon="asterisk" />
      <span>{{ t$('global.menu.entities.processOrder') }}</span>
    </b-dropdown-item>
    <b-dropdown-item to="/special-equipment">
      <font-awesome-icon icon="asterisk" />
      <span>{{ t$('global.menu.entities.specialEquipment') }}</span>
    </b-dropdown-item>
    <b-dropdown-item to="/warehouse">
      <font-awesome-icon icon="asterisk" />
      <span>{{ t$('global.menu.entities.warehouse') }}</span>
    </b-dropdown-item>
    <b-dropdown-item to="/ehss-rate">
      <font-awesome-icon icon="asterisk" />
      <span>{{ t$('global.menu.entities.ehssRate') }}</span>
    </b-dropdown-item>
    <b-dropdown-item to="/customer-voice">
      <font-awesome-icon icon="asterisk" />
      <span>{{ t$('global.menu.entities.customerVoice') }}</span>
    </b-dropdown-item>
    <b-dropdown-item to="/quality-issue">
      <font-awesome-icon icon="asterisk" />
      <span>{{ t$('global.menu.entities.qualityIssue') }}</span>
    </b-dropdown-item>
    <b-dropdown-item to="/product-grade">
      <font-awesome-icon icon="asterisk" />
      <span>{{ t$('global.menu.entities.productGrade') }}</span>
    </b-dropdown-item>
    <b-dropdown-item to="/product-item">
      <font-awesome-icon icon="asterisk" />
      <span>{{ t$('global.menu.entities.productItem') }}</span>
    </b-dropdown-item>
    <b-dropdown-item to="/on-stream-factor">
      <font-awesome-icon icon="asterisk" />
      <span>{{ t$('global.menu.entities.onStreamFactor') }}</span>
    </b-dropdown-item>
    <b-dropdown-item to="/quality-rate">
      <font-awesome-icon icon="asterisk" />
      <span>{{ t$('global.menu.entities.qualityRate') }}</span>
    </b-dropdown-item>
    <b-dropdown-item to="/effective-capability">
      <font-awesome-icon icon="asterisk" />
      <span>{{ t$('global.menu.entities.effectiveCapability') }}</span>
    </b-dropdown-item>
    <b-dropdown-item to="/total-finished-goods">
      <font-awesome-icon icon="asterisk" />
      <span>{{ t$('global.menu.entities.totalFinishedGoods') }}</span>
    </b-dropdown-item>
    <b-dropdown-item to="/output-per-man-hour">
      <font-awesome-icon icon="asterisk" />
      <span>{{ t$('global.menu.entities.outputPerManHour') }}</span>
    </b-dropdown-item>
    <b-dropdown-item to="/mail-template">
      <font-awesome-icon icon="asterisk" />
      <span>{{ t$('global.menu.entities.mailTemplate') }}</span>
    </b-dropdown-item>
    <b-dropdown-item to="/report-define">
      <font-awesome-icon icon="asterisk" />
      <span>{{ t$('global.menu.entities.reportDefine') }}</span>
    </b-dropdown-item>
    <b-dropdown-item to="/report-template">
      <font-awesome-icon icon="asterisk" />
      <span>{{ t$('global.menu.entities.reportTemplate') }}</span>
    </b-dropdown-item>
    <b-dropdown-item to="/loto-general-information">
      <font-awesome-icon icon="asterisk" />
      <span>{{ t$('global.menu.entities.lotoGeneralInformation') }}</span>
    </b-dropdown-item>
    <b-dropdown-item to="/loto-label-information">
      <font-awesome-icon icon="asterisk" />
      <span>{{ t$('global.menu.entities.lotoLabelInformation') }}</span>
    </b-dropdown-item>
    <b-dropdown-item to="/loto-potential-hazardous">
      <font-awesome-icon icon="asterisk" />
      <span>{{ t$('global.menu.entities.lotoPotentialHazardous') }}</span>
    </b-dropdown-item>
    <b-dropdown-item to="/loto-hazardous-point">
      <font-awesome-icon icon="asterisk" />
      <span>{{ t$('global.menu.entities.lotoHazardousPoint') }}</span>
    </b-dropdown-item>
    <b-dropdown-item to="/document-access">
      <font-awesome-icon icon="asterisk" />
      <span>{{ t$('global.menu.entities.documentAccess') }}</span>
    </b-dropdown-item>
    <b-dropdown-item to="/work-permit">
      <font-awesome-icon icon="asterisk" />
      <span>{{ t$('global.menu.entities.workPermit') }}</span>
    </b-dropdown-item>
    <b-dropdown-item to="/work-permit-approval">
      <font-awesome-icon icon="asterisk" />
      <span>{{ t$('global.menu.entities.workPermitApproval') }}</span>
    </b-dropdown-item>
    <b-dropdown-item to="/hot-work-permit">
      <font-awesome-icon icon="asterisk" />
      <span>{{ t$('global.menu.entities.hotWorkPermit') }}</span>
    </b-dropdown-item>
    <b-dropdown-item to="/confined-space-permit">
      <font-awesome-icon icon="asterisk" />
      <span>{{ t$('global.menu.entities.confinedSpacePermit') }}</span>
    </b-dropdown-item>
    <b-dropdown-item to="/work-at-height-permit">
      <font-awesome-icon icon="asterisk" />
      <span>{{ t$('global.menu.entities.workAtHeightPermit') }}</span>
    </b-dropdown-item>
    <b-dropdown-item to="/electrical-work-permit">
      <font-awesome-icon icon="asterisk" />
      <span>{{ t$('global.menu.entities.electricalWorkPermit') }}</span>
    </b-dropdown-item>
    <b-dropdown-item to="/excavation-permit">
      <font-awesome-icon icon="asterisk" />
      <span>{{ t$('global.menu.entities.excavationPermit') }}</span>
    </b-dropdown-item>
    <b-dropdown-item to="/rfid-reader-terminal">
      <font-awesome-icon icon="asterisk" />
      <span>{{ t$('global.menu.entities.rfidReaderTerminal') }}</span>
    </b-dropdown-item>
    <b-dropdown-item to="/ppe-type">
      <font-awesome-icon icon="asterisk" />
      <span>{{ t$('global.menu.entities.ppeType') }}</span>
    </b-dropdown-item>
    <b-dropdown-item to="/work-permit-ppe">
      <font-awesome-icon icon="asterisk" />
      <span>{{ t$('global.menu.entities.workPermitPpe') }}</span>
    </b-dropdown-item>
    <b-dropdown-item to="/work-permit-risk-analysis">
      <font-awesome-icon icon="asterisk" />
      <span>{{ t$('global.menu.entities.workPermitRiskAnalysis') }}</span>
    </b-dropdown-item>
    <b-dropdown-item to="/low-temperature-work-permit">
      <font-awesome-icon icon="asterisk" />
      <span>{{ t$('global.menu.entities.lowTemperatureWorkPermit') }}</span>
    </b-dropdown-item>
    <b-dropdown-item to="/radiation-work-permit">
      <font-awesome-icon icon="asterisk" />
      <span>{{ t$('global.menu.entities.radiationWorkPermit') }}</span>
    </b-dropdown-item>
    <b-dropdown-item to="/lifting-work-permit">
      <font-awesome-icon icon="asterisk" />
      <span>{{ t$('global.menu.entities.liftingWorkPermit') }}</span>
    </b-dropdown-item>
    <b-dropdown-item to="/document">
      <font-awesome-icon icon="asterisk" />
      <span>{{ t$('global.menu.entities.document') }}</span>
    </b-dropdown-item>
    <b-dropdown-item to="/document-version">
      <font-awesome-icon icon="asterisk" />
      <span>{{ t$('global.menu.entities.documentVersion') }}</span>
    </b-dropdown-item>
    <b-dropdown-item to="/document-change">
      <font-awesome-icon icon="asterisk" />
      <span>{{ t$('global.menu.entities.documentChange') }}</span>
    </b-dropdown-item>
    <b-dropdown-item to="/rfid-tag">
      <font-awesome-icon icon="asterisk" />
      <span>{{ t$('global.menu.entities.rfidTag') }}</span>
    </b-dropdown-item>
    <b-dropdown-item to="/rfid-read-record">
      <font-awesome-icon icon="asterisk" />
      <span>{{ t$('global.menu.entities.rfidReadRecord') }}</span>
    </b-dropdown-item>
    <b-dropdown-item to="/solar-power-station">
      <font-awesome-icon icon="asterisk" />
      <span>{{ t$('global.menu.entities.solarPowerStation') }}</span>
    </b-dropdown-item>
    <b-dropdown-item to="/solar-inverter">
      <font-awesome-icon icon="asterisk" />
      <span>{{ t$('global.menu.entities.solarInverter') }}</span>
    </b-dropdown-item>
    <b-dropdown-item to="/solar-panel-model">
      <font-awesome-icon icon="asterisk" />
      <span>{{ t$('global.menu.entities.solarPanelModel') }}</span>
    </b-dropdown-item>
    <b-dropdown-item to="/solar-dc-array">
      <font-awesome-icon icon="asterisk" />
      <span>{{ t$('global.menu.entities.solarDcArray') }}</span>
    </b-dropdown-item>
    <b-dropdown-item to="/solar-inverter-realtime-data">
      <font-awesome-icon icon="asterisk" />
      <span>{{ t$('global.menu.entities.solarInverterRealtimeData') }}</span>
    </b-dropdown-item>
    <b-dropdown-item to="/solar-generation-history">
      <font-awesome-icon icon="asterisk" />
      <span>{{ t$('global.menu.entities.solarGenerationHistory') }}</span>
    </b-dropdown-item>
    <b-dropdown-item to="/solar-dc-array-realtime-data">
      <font-awesome-icon icon="asterisk" />
      <span>{{ t$('global.menu.entities.solarDcArrayRealtimeData') }}</span>
    </b-dropdown-item>
    <b-dropdown-item to="/solar-fault-diagnosis">
      <font-awesome-icon icon="asterisk" />
      <span>{{ t$('global.menu.entities.solarFaultDiagnosis') }}</span>
    </b-dropdown-item>
    <b-dropdown-item to="/electricity-consumption">
      <font-awesome-icon icon="asterisk" />
      <span>{{ t$('global.menu.entities.electricityConsumption') }}</span>
    </b-dropdown-item>
    <b-dropdown-item to="/electricity-intensity">
      <font-awesome-icon icon="asterisk" />
      <span>{{ t$('global.menu.entities.electricityIntensity') }}</span>
    </b-dropdown-item>
    <b-dropdown-item to="/water-intensity">
      <font-awesome-icon icon="asterisk" />
      <span>{{ t$('global.menu.entities.waterIntensity') }}</span>
    </b-dropdown-item>
    <b-dropdown-item to="/utility-meter">
      <font-awesome-icon icon="asterisk" />
      <span>{{ t$('global.menu.entities.utilityMeter') }}</span>
    </b-dropdown-item>
    <b-dropdown-item to="/water-consumption">
      <font-awesome-icon icon="asterisk" />
      <span>{{ t$('global.menu.entities.waterConsumption') }}</span>
    </b-dropdown-item>
    <b-dropdown-item to="/utility-cost-record">
      <font-awesome-icon icon="asterisk" />
      <span>{{ t$('global.menu.entities.utilityCostRecord') }}</span>
    </b-dropdown-item>
    <b-dropdown-item to="/leave-request">
      <font-awesome-icon icon="asterisk" />
      <span>{{ t$('global.menu.entities.leaveRequest') }}</span>
    </b-dropdown-item>
    <b-dropdown-item to="/work-shift">
      <font-awesome-icon icon="asterisk" />
      <span>{{ t$('global.menu.entities.workShift') }}</span>
    </b-dropdown-item>
    <b-dropdown-item to="/production-shift-schedule">
      <font-awesome-icon icon="asterisk" />
      <span>{{ t$('global.menu.entities.productionShiftSchedule') }}</span>
    </b-dropdown-item>
    <b-dropdown-item to="/shift-assignment">
      <font-awesome-icon icon="asterisk" />
      <span>{{ t$('global.menu.entities.shiftAssignment') }}</span>
    </b-dropdown-item>
    <b-dropdown-item to="/attendance-record">
      <font-awesome-icon icon="asterisk" />
      <span>{{ t$('global.menu.entities.attendanceRecord') }}</span>
    </b-dropdown-item>
    <b-dropdown-item to="/work-hour-summary">
      <font-awesome-icon icon="asterisk" />
      <span>{{ t$('global.menu.entities.workHourSummary') }}</span>
    </b-dropdown-item>
    <b-dropdown-item to="/overtime-register">
      <font-awesome-icon icon="asterisk" />
      <span>{{ t$('global.menu.entities.overtimeRegister') }}</span>
    </b-dropdown-item>
    <b-dropdown-item to="/production-record">
      <font-awesome-icon icon="asterisk" />
      <span>{{ t$('global.menu.entities.productionRecord') }}</span>
    </b-dropdown-item>
    <b-dropdown-item to="/project">
      <font-awesome-icon icon="asterisk" />
      <span>{{ t$('global.menu.entities.project') }}</span>
    </b-dropdown-item>
    <b-dropdown-item to="/project-plan">
      <font-awesome-icon icon="asterisk" />
      <span>{{ t$('global.menu.entities.projectPlan') }}</span>
    </b-dropdown-item>
    <b-dropdown-item to="/project-task">
      <font-awesome-icon icon="asterisk" />
      <span>{{ t$('global.menu.entities.projectTask') }}</span>
    </b-dropdown-item>
    <b-dropdown-item to="/project-resource-allocation">
      <font-awesome-icon icon="asterisk" />
      <span>{{ t$('global.menu.entities.projectResourceAllocation') }}</span>
    </b-dropdown-item>
    <b-dropdown-item to="/project-execution-record">
      <font-awesome-icon icon="asterisk" />
      <span>{{ t$('global.menu.entities.projectExecutionRecord') }}</span>
    </b-dropdown-item>
    <b-dropdown-item to="/project-cost-record">
      <font-awesome-icon icon="asterisk" />
      <span>{{ t$('global.menu.entities.projectCostRecord') }}</span>
    </b-dropdown-item>
    <b-dropdown-item to="/project-summary">
      <font-awesome-icon icon="asterisk" />
      <span>{{ t$('global.menu.entities.projectSummary') }}</span>
    </b-dropdown-item>
    <b-dropdown-item to="/inspection-standard">
      <font-awesome-icon icon="asterisk" />
      <span>{{ t$('global.menu.entities.inspectionStandard') }}</span>
    </b-dropdown-item>
    <b-dropdown-item to="/inspection-standard-item">
      <font-awesome-icon icon="asterisk" />
      <span>{{ t$('global.menu.entities.inspectionStandardItem') }}</span>
    </b-dropdown-item>
    <b-dropdown-item to="/maintenance-standard">
      <font-awesome-icon icon="asterisk" />
      <span>{{ t$('global.menu.entities.maintenanceStandard') }}</span>
    </b-dropdown-item>
    <b-dropdown-item to="/maintenance-standard-item">
      <font-awesome-icon icon="asterisk" />
      <span>{{ t$('global.menu.entities.maintenanceStandardItem') }}</span>
    </b-dropdown-item>
    <b-dropdown-item to="/maintenance-condition-rule">
      <font-awesome-icon icon="asterisk" />
      <span>{{ t$('global.menu.entities.maintenanceConditionRule') }}</span>
    </b-dropdown-item>
    <b-dropdown-item to="/overhaul-standard">
      <font-awesome-icon icon="asterisk" />
      <span>{{ t$('global.menu.entities.overhaulStandard') }}</span>
    </b-dropdown-item>
    <b-dropdown-item to="/overhaul-standard-step">
      <font-awesome-icon icon="asterisk" />
      <span>{{ t$('global.menu.entities.overhaulStandardStep') }}</span>
    </b-dropdown-item>
    <b-dropdown-item to="/equipment-maintenance-plan">
      <font-awesome-icon icon="asterisk" />
      <span>{{ t$('global.menu.entities.equipmentMaintenancePlan') }}</span>
    </b-dropdown-item>
    <b-dropdown-item to="/maintenance-execution">
      <font-awesome-icon icon="asterisk" />
      <span>{{ t$('global.menu.entities.maintenanceExecution') }}</span>
    </b-dropdown-item>
    <b-dropdown-item to="/maintenance-execution-item">
      <font-awesome-icon icon="asterisk" />
      <span>{{ t$('global.menu.entities.maintenanceExecutionItem') }}</span>
    </b-dropdown-item>
    <b-dropdown-item to="/fixed-asset-inventory">
      <font-awesome-icon icon="asterisk" />
      <span>{{ t$('global.menu.entities.fixedAssetInventory') }}</span>
    </b-dropdown-item>
    <b-dropdown-item to="/fixed-asset-inventory-item">
      <font-awesome-icon icon="asterisk" />
      <span>{{ t$('global.menu.entities.fixedAssetInventoryItem') }}</span>
    </b-dropdown-item>
    <b-dropdown-item to="/material-stock-balance">
      <font-awesome-icon icon="asterisk" />
      <span>{{ t$('global.menu.entities.materialStockBalance') }}</span>
    </b-dropdown-item>
    <b-dropdown-item to="/material-stock-document">
      <font-awesome-icon icon="asterisk" />
      <span>{{ t$('global.menu.entities.materialStockDocument') }}</span>
    </b-dropdown-item>
    <b-dropdown-item to="/material-stock-line">
      <font-awesome-icon icon="asterisk" />
      <span>{{ t$('global.menu.entities.materialStockLine') }}</span>
    </b-dropdown-item>
    <b-dropdown-item to="/material-stock-reconciliation">
      <font-awesome-icon icon="asterisk" />
      <span>{{ t$('global.menu.entities.materialStockReconciliation') }}</span>
    </b-dropdown-item>
    <b-dropdown-item to="/stock-location">
      <font-awesome-icon icon="asterisk" />
      <span>{{ t$('global.menu.entities.stockLocation') }}</span>
    </b-dropdown-item>
    <b-dropdown-item to="/dashboard-carousel">
      <font-awesome-icon icon="asterisk" />
      <span>{{ t$('global.menu.entities.dashboardCarousel') }}</span>
    </b-dropdown-item>
    <b-dropdown-item to="/menu-item">
      <font-awesome-icon icon="asterisk" />
      <span>{{ t$('global.menu.entities.menuItem') }}</span>
    </b-dropdown-item>
    <b-dropdown-item to="/table-column">
      <font-awesome-icon icon="asterisk" />
      <span>{{ t$('global.menu.entities.tableColumn') }}</span>
    </b-dropdown-item>
    <b-dropdown-item to="/language-translation">
      <font-awesome-icon icon="asterisk" />
      <span>{{ t$('global.menu.entities.languageTranslation') }}</span>
    </b-dropdown-item>
    <b-dropdown-item to="/material-instock">
      <font-awesome-icon icon="asterisk" />
      <span>{{ t$('global.menu.entities.materialInstock') }}</span>
    </b-dropdown-item>
    <b-dropdown-item to="/material-outstock">
      <font-awesome-icon icon="asterisk" />
      <span>{{ t$('global.menu.entities.materialOutstock') }}</span>
    </b-dropdown-item>
    <b-dropdown-item to="/material-inventory-count">
      <font-awesome-icon icon="asterisk" />
      <span>{{ t$('global.menu.entities.materialInventoryCount') }}</span>
    </b-dropdown-item>
    <b-dropdown-item to="/material-inventory-count-item">
      <font-awesome-icon icon="asterisk" />
      <span>{{ t$('global.menu.entities.materialInventoryCountItem') }}</span>
    </b-dropdown-item>
    <b-dropdown-item to="/visitor-registration">
      <font-awesome-icon icon="asterisk" />
      <span>{{ t$('global.menu.entities.visitorRegistration') }}</span>
    </b-dropdown-item>
    <!-- jhipster-needle-add-entity-to-menu - JHipster will add entities to the menu here -->
  </div>
</template>

<script lang="ts" src="./entities-menu.component.ts"></script>
