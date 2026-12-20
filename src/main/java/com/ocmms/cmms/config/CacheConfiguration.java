package com.ocmms.cmms.config;

import java.time.Duration;
import org.ehcache.config.builders.*;
import org.ehcache.jsr107.Eh107Configuration;
import org.hibernate.cache.jcache.ConfigSettings;
import org.springframework.boot.cache.autoconfigure.JCacheManagerCustomizer;
import org.springframework.boot.hibernate.autoconfigure.HibernatePropertiesCustomizer;
import org.springframework.cache.annotation.EnableCaching;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import tech.jhipster.config.JHipsterProperties;

@Configuration
@EnableCaching
public class CacheConfiguration {

    private final javax.cache.configuration.Configuration<Object, Object> jcacheConfiguration;

    public CacheConfiguration(JHipsterProperties jHipsterProperties) {
        var ehcache = jHipsterProperties.getCache().getEhcache();

        jcacheConfiguration = Eh107Configuration.fromEhcacheCacheConfiguration(
            CacheConfigurationBuilder.newCacheConfigurationBuilder(
                Object.class,
                Object.class,
                ResourcePoolsBuilder.heap(ehcache.getMaxEntries())
            )
                .withExpiry(ExpiryPolicyBuilder.timeToLiveExpiration(Duration.ofSeconds(ehcache.getTimeToLiveSeconds())))
                .build()
        );
    }

    @Bean
    public HibernatePropertiesCustomizer hibernatePropertiesCustomizer(javax.cache.CacheManager cacheManager) {
        return hibernateProperties -> hibernateProperties.put(ConfigSettings.CACHE_MANAGER, cacheManager);
    }

    @Bean
    public JCacheManagerCustomizer cacheManagerCustomizer() {
        return cm -> {
            createCache(cm, com.ocmms.cmms.repository.UserRepository.USERS_BY_LOGIN_CACHE);
            createCache(cm, com.ocmms.cmms.repository.UserRepository.USERS_BY_EMAIL_CACHE);
            createCache(cm, com.ocmms.cmms.domain.User.class.getName());
            createCache(cm, com.ocmms.cmms.domain.Authority.class.getName());
            createCache(cm, com.ocmms.cmms.domain.User.class.getName() + ".authorities");
            createCache(cm, com.ocmms.cmms.domain.AssetStatus.class.getName());
            createCache(cm, com.ocmms.cmms.domain.AssetType.class.getName());
            createCache(cm, com.ocmms.cmms.domain.Organization.class.getName());
            createCache(cm, com.ocmms.cmms.domain.OrganizationMember.class.getName());
            createCache(cm, com.ocmms.cmms.domain.Currency.class.getName());
            createCache(cm, com.ocmms.cmms.domain.CostCenter.class.getName());
            createCache(cm, com.ocmms.cmms.domain.FixedAsset.class.getName());
            createCache(cm, com.ocmms.cmms.domain.AccessControlDoor.class.getName());
            createCache(cm, com.ocmms.cmms.domain.AccessMember.class.getName());
            createCache(cm, com.ocmms.cmms.domain.ArtemisConfiguration.class.getName());
            createCache(cm, com.ocmms.cmms.domain.DoorAccessEvent.class.getName());
            createCache(cm, com.ocmms.cmms.domain.OnSiteHeadCount.class.getName());
            createCache(cm, com.ocmms.cmms.domain.AbcIndicator.class.getName());
            createCache(cm, com.ocmms.cmms.domain.PlantSection.class.getName());
            createCache(cm, com.ocmms.cmms.domain.PlantLocation.class.getName());
            createCache(cm, com.ocmms.cmms.domain.FunctionalLocation.class.getName());
            createCache(cm, com.ocmms.cmms.domain.EquipmentCategory.class.getName());
            createCache(cm, com.ocmms.cmms.domain.EquipmentType.class.getName());
            createCache(cm, com.ocmms.cmms.domain.UnitOfMeasure.class.getName());
            createCache(cm, com.ocmms.cmms.domain.MaterialType.class.getName());
            createCache(cm, com.ocmms.cmms.domain.MaterialDiscipline.class.getName());
            createCache(cm, com.ocmms.cmms.domain.MaterialCategory.class.getName());
            createCache(cm, com.ocmms.cmms.domain.InstockType.class.getName());
            createCache(cm, com.ocmms.cmms.domain.UnspscCode.class.getName());
            createCache(cm, com.ocmms.cmms.domain.MaterialInventory.class.getName());
            createCache(cm, com.ocmms.cmms.domain.PurchaseRequestPriority.class.getName());
            createCache(cm, com.ocmms.cmms.domain.PurchaseRequestCategory.class.getName());
            createCache(cm, com.ocmms.cmms.domain.ProcurementInformation.class.getName());
            createCache(cm, com.ocmms.cmms.domain.EhssCriticalType.class.getName());
            createCache(cm, com.ocmms.cmms.domain.RegulatoryType.class.getName());
            createCache(cm, com.ocmms.cmms.domain.EquipmentStatus.class.getName());
            createCache(cm, com.ocmms.cmms.domain.Equipment.class.getName());
            createCache(cm, com.ocmms.cmms.domain.ObservationHazardous.class.getName());
            createCache(cm, com.ocmms.cmms.domain.IncidentCategory.class.getName());
            createCache(cm, com.ocmms.cmms.domain.IncidentSeverity.class.getName());
            createCache(cm, com.ocmms.cmms.domain.IncidentType.class.getName());
            createCache(cm, com.ocmms.cmms.domain.ObservationStatus.class.getName());
            createCache(cm, com.ocmms.cmms.domain.WorkTaskCategory.class.getName());
            createCache(cm, com.ocmms.cmms.domain.WorkTaskCategory.class.getName() + ".workTasks");
            createCache(cm, com.ocmms.cmms.domain.WorkTaskPriority.class.getName());
            createCache(cm, com.ocmms.cmms.domain.WorkTask.class.getName());
            createCache(cm, com.ocmms.cmms.domain.WorkTask.class.getName() + ".workTaskCategorieses");
            createCache(cm, com.ocmms.cmms.domain.DashboardTopic.class.getName());
            createCache(cm, com.ocmms.cmms.domain.DashboardSubTopic.class.getName());
            createCache(cm, com.ocmms.cmms.domain.DashboardChartType.class.getName());
            createCache(cm, com.ocmms.cmms.domain.DashboardPeriodType.class.getName());
            createCache(cm, com.ocmms.cmms.domain.OtDevice.class.getName());
            createCache(cm, com.ocmms.cmms.domain.OtDataSource.class.getName());
            createCache(cm, com.ocmms.cmms.domain.OtTagConfiguration.class.getName());
            createCache(cm, com.ocmms.cmms.domain.RewardRecognition.class.getName());
            createCache(cm, com.ocmms.cmms.domain.SafetyOperationDay.class.getName());
            createCache(cm, com.ocmms.cmms.domain.ShortMessage.class.getName());
            createCache(cm, com.ocmms.cmms.domain.AlarmPriority.class.getName());
            createCache(cm, com.ocmms.cmms.domain.ProcessAlarmDefinition.class.getName());
            createCache(cm, com.ocmms.cmms.domain.ProcessAlarmChangeLog.class.getName());
            createCache(cm, com.ocmms.cmms.domain.ProductLabelTemplate.class.getName());
            createCache(cm, com.ocmms.cmms.domain.ProcessOrder.class.getName());
            createCache(cm, com.ocmms.cmms.domain.SpecialEquipment.class.getName());
            createCache(cm, com.ocmms.cmms.domain.Warehouse.class.getName());
            createCache(cm, com.ocmms.cmms.domain.EhssRate.class.getName());
            createCache(cm, com.ocmms.cmms.domain.CustomerVoice.class.getName());
            createCache(cm, com.ocmms.cmms.domain.QualityIssue.class.getName());
            createCache(cm, com.ocmms.cmms.domain.ProductGrade.class.getName());
            createCache(cm, com.ocmms.cmms.domain.ProductItem.class.getName());
            createCache(cm, com.ocmms.cmms.domain.OnStreamFactor.class.getName());
            createCache(cm, com.ocmms.cmms.domain.QualityRate.class.getName());
            createCache(cm, com.ocmms.cmms.domain.EffectiveCapability.class.getName());
            createCache(cm, com.ocmms.cmms.domain.TotalFinishedGoods.class.getName());
            createCache(cm, com.ocmms.cmms.domain.OutputPerManHour.class.getName());
            createCache(cm, com.ocmms.cmms.domain.MailTemplate.class.getName());
            createCache(cm, com.ocmms.cmms.domain.MailTemplate.class.getName() + ".reportTemplates");
            createCache(cm, com.ocmms.cmms.domain.ReportDefine.class.getName());
            createCache(cm, com.ocmms.cmms.domain.ReportDefine.class.getName() + ".reportTemplates");
            createCache(cm, com.ocmms.cmms.domain.ReportTemplate.class.getName());
            createCache(cm, com.ocmms.cmms.domain.ReportTemplate.class.getName() + ".mailTemplates");
            createCache(cm, com.ocmms.cmms.domain.ReportTemplate.class.getName() + ".reportDefines");
            createCache(cm, com.ocmms.cmms.domain.LotoGeneralInformation.class.getName());
            createCache(cm, com.ocmms.cmms.domain.LotoLabelInformation.class.getName());
            createCache(cm, com.ocmms.cmms.domain.LotoLabelInformation.class.getName() + ".lotoHazardousPoints");
            createCache(cm, com.ocmms.cmms.domain.LotoPotentialHazardous.class.getName());
            createCache(cm, com.ocmms.cmms.domain.LotoHazardousPoint.class.getName());
            createCache(cm, com.ocmms.cmms.domain.LotoHazardousPoint.class.getName() + ".lotoLabelInformations");
            createCache(cm, com.ocmms.cmms.domain.DocumentAccess.class.getName());
            createCache(cm, com.ocmms.cmms.domain.WorkPermit.class.getName());
            createCache(cm, com.ocmms.cmms.domain.WorkPermit.class.getName() + ".supportingDocumentses");
            createCache(cm, com.ocmms.cmms.domain.WorkPermitApproval.class.getName());
            createCache(cm, com.ocmms.cmms.domain.HotWorkPermit.class.getName());
            createCache(cm, com.ocmms.cmms.domain.ConfinedSpacePermit.class.getName());
            createCache(cm, com.ocmms.cmms.domain.WorkAtHeightPermit.class.getName());
            createCache(cm, com.ocmms.cmms.domain.ElectricalWorkPermit.class.getName());
            createCache(cm, com.ocmms.cmms.domain.ExcavationPermit.class.getName());
            createCache(cm, com.ocmms.cmms.domain.RfidReaderTerminal.class.getName());
            createCache(cm, com.ocmms.cmms.domain.PpeType.class.getName());
            createCache(cm, com.ocmms.cmms.domain.WorkPermitPpe.class.getName());
            createCache(cm, com.ocmms.cmms.domain.WorkPermitRiskAnalysis.class.getName());
            createCache(cm, com.ocmms.cmms.domain.LowTemperatureWorkPermit.class.getName());
            createCache(cm, com.ocmms.cmms.domain.RadiationWorkPermit.class.getName());
            createCache(cm, com.ocmms.cmms.domain.LiftingWorkPermit.class.getName());
            createCache(cm, com.ocmms.cmms.domain.Document.class.getName());
            createCache(cm, com.ocmms.cmms.domain.Document.class.getName() + ".childrens");
            createCache(cm, com.ocmms.cmms.domain.Document.class.getName() + ".workPermits");
            createCache(cm, com.ocmms.cmms.domain.DocumentVersion.class.getName());
            createCache(cm, com.ocmms.cmms.domain.DocumentChange.class.getName());
            createCache(cm, com.ocmms.cmms.domain.RfidTag.class.getName());
            createCache(cm, com.ocmms.cmms.domain.RfidReadRecord.class.getName());
            createCache(cm, com.ocmms.cmms.domain.SolarPowerStation.class.getName());
            createCache(cm, com.ocmms.cmms.domain.SolarInverter.class.getName());
            createCache(cm, com.ocmms.cmms.domain.SolarPanelModel.class.getName());
            createCache(cm, com.ocmms.cmms.domain.SolarDcArray.class.getName());
            createCache(cm, com.ocmms.cmms.domain.SolarInverterRealtimeData.class.getName());
            createCache(cm, com.ocmms.cmms.domain.SolarGenerationHistory.class.getName());
            createCache(cm, com.ocmms.cmms.domain.SolarDcArrayRealtimeData.class.getName());
            createCache(cm, com.ocmms.cmms.domain.SolarFaultDiagnosis.class.getName());
            createCache(cm, com.ocmms.cmms.domain.ElectricityConsumption.class.getName());
            createCache(cm, com.ocmms.cmms.domain.ElectricityIntensity.class.getName());
            createCache(cm, com.ocmms.cmms.domain.WaterIntensity.class.getName());
            createCache(cm, com.ocmms.cmms.domain.UtilityMeter.class.getName());
            createCache(cm, com.ocmms.cmms.domain.WaterConsumption.class.getName());
            createCache(cm, com.ocmms.cmms.domain.UtilityCostRecord.class.getName());
            createCache(cm, com.ocmms.cmms.domain.LeaveRequest.class.getName());
            createCache(cm, com.ocmms.cmms.domain.WorkShift.class.getName());
            createCache(cm, com.ocmms.cmms.domain.ProductionShiftSchedule.class.getName());
            createCache(cm, com.ocmms.cmms.domain.ShiftAssignment.class.getName());
            createCache(cm, com.ocmms.cmms.domain.AttendanceRecord.class.getName());
            createCache(cm, com.ocmms.cmms.domain.WorkHourSummary.class.getName());
            createCache(cm, com.ocmms.cmms.domain.OvertimeRegister.class.getName());
            createCache(cm, com.ocmms.cmms.domain.ProductionRecord.class.getName());
            createCache(cm, com.ocmms.cmms.domain.Project.class.getName());
            createCache(cm, com.ocmms.cmms.domain.ProjectPlan.class.getName());
            createCache(cm, com.ocmms.cmms.domain.ProjectTask.class.getName());
            createCache(cm, com.ocmms.cmms.domain.ProjectTask.class.getName() + ".childrens");
            createCache(cm, com.ocmms.cmms.domain.ProjectResourceAllocation.class.getName());
            createCache(cm, com.ocmms.cmms.domain.ProjectExecutionRecord.class.getName());
            createCache(cm, com.ocmms.cmms.domain.ProjectCostRecord.class.getName());
            createCache(cm, com.ocmms.cmms.domain.ProjectSummary.class.getName());
            createCache(cm, com.ocmms.cmms.domain.InspectionStandard.class.getName());
            createCache(cm, com.ocmms.cmms.domain.InspectionStandardItem.class.getName());
            createCache(cm, com.ocmms.cmms.domain.MaintenanceStandard.class.getName());
            createCache(cm, com.ocmms.cmms.domain.MaintenanceStandardItem.class.getName());
            createCache(cm, com.ocmms.cmms.domain.MaintenanceConditionRule.class.getName());
            createCache(cm, com.ocmms.cmms.domain.OverhaulStandard.class.getName());
            createCache(cm, com.ocmms.cmms.domain.OverhaulStandardStep.class.getName());
            createCache(cm, com.ocmms.cmms.domain.EquipmentMaintenancePlan.class.getName());
            createCache(cm, com.ocmms.cmms.domain.MaintenanceExecution.class.getName());
            createCache(cm, com.ocmms.cmms.domain.MaintenanceExecutionItem.class.getName());
            createCache(cm, com.ocmms.cmms.domain.FixedAssetInventory.class.getName());
            createCache(cm, com.ocmms.cmms.domain.FixedAssetInventoryItem.class.getName());
            createCache(cm, com.ocmms.cmms.domain.Organization.class.getName() + ".childOrganizationses");
            createCache(cm, com.ocmms.cmms.domain.FunctionalLocation.class.getName() + ".workTasks");
            createCache(cm, com.ocmms.cmms.domain.MaterialInventory.class.getName() + ".materialInstocks");
            createCache(cm, com.ocmms.cmms.domain.ProcurementInformation.class.getName() + ".materialInstocks");
            createCache(cm, com.ocmms.cmms.domain.Equipment.class.getName() + ".workTasks");
            createCache(cm, com.ocmms.cmms.domain.WorkTask.class.getName() + ".functionalLocations");
            createCache(cm, com.ocmms.cmms.domain.WorkTask.class.getName() + ".equipments");
            createCache(cm, com.ocmms.cmms.domain.MaterialStockBalance.class.getName());
            createCache(cm, com.ocmms.cmms.domain.MaterialStockDocument.class.getName());
            createCache(cm, com.ocmms.cmms.domain.MaterialStockLine.class.getName());
            createCache(cm, com.ocmms.cmms.domain.MaterialStockReconciliation.class.getName());
            createCache(cm, com.ocmms.cmms.domain.StockLocation.class.getName());
            createCache(cm, com.ocmms.cmms.domain.DashboardCarousel.class.getName());
            createCache(cm, com.ocmms.cmms.domain.MenuItem.class.getName());
            createCache(cm, com.ocmms.cmms.domain.MenuItem.class.getName() + ".menuItemses");
            createCache(cm, com.ocmms.cmms.domain.TableColumn.class.getName());
            createCache(cm, com.ocmms.cmms.domain.LanguageTranslation.class.getName());
            createCache(cm, com.ocmms.cmms.domain.MaterialInstock.class.getName());
            createCache(cm, com.ocmms.cmms.domain.MaterialOutstock.class.getName());
            createCache(cm, com.ocmms.cmms.domain.MaterialInventoryCount.class.getName());
            createCache(cm, com.ocmms.cmms.domain.MaterialInventoryCountItem.class.getName());
            createCache(cm, com.ocmms.cmms.domain.AccessMember.class.getName() + ".visitorRegistrations");
            createCache(cm, com.ocmms.cmms.domain.VisitorRegistration.class.getName());
            // jhipster-needle-ehcache-add-entry
        };
    }

    private void createCache(javax.cache.CacheManager cm, String cacheName) {
        javax.cache.Cache<Object, Object> cache = cm.getCache(cacheName);
        if (cache != null) {
            cache.clear();
        } else {
            cm.createCache(cacheName, jcacheConfiguration);
        }
    }
}
