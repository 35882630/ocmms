package com.ocmms.cmms.domain;

import static com.ocmms.cmms.domain.EhssCriticalTypeTestSamples.*;
import static com.ocmms.cmms.domain.EquipmentCategoryTestSamples.*;
import static com.ocmms.cmms.domain.EquipmentStatusTestSamples.*;
import static com.ocmms.cmms.domain.EquipmentTestSamples.*;
import static com.ocmms.cmms.domain.EquipmentTypeTestSamples.*;
import static com.ocmms.cmms.domain.FixedAssetTestSamples.*;
import static com.ocmms.cmms.domain.MaterialInventoryTestSamples.*;
import static com.ocmms.cmms.domain.OrganizationMemberTestSamples.*;
import static com.ocmms.cmms.domain.OrganizationTestSamples.*;
import static com.ocmms.cmms.domain.PlantLocationTestSamples.*;
import static com.ocmms.cmms.domain.PlantSectionTestSamples.*;
import static com.ocmms.cmms.domain.ProcurementInformationTestSamples.*;
import static com.ocmms.cmms.domain.RegulatoryTypeTestSamples.*;
import static com.ocmms.cmms.domain.UnitOfMeasureTestSamples.*;
import static com.ocmms.cmms.domain.WorkTaskTestSamples.*;
import static org.assertj.core.api.Assertions.assertThat;

import com.ocmms.cmms.web.rest.TestUtil;
import java.util.HashSet;
import java.util.Set;
import org.junit.jupiter.api.Test;

class EquipmentTest {

    @Test
    void equalsVerifier() throws Exception {
        TestUtil.equalsVerifier(Equipment.class);
        Equipment equipment1 = getEquipmentSample1();
        Equipment equipment2 = new Equipment();
        assertThat(equipment1).isNotEqualTo(equipment2);

        equipment2.setId(equipment1.getId());
        assertThat(equipment1).isEqualTo(equipment2);

        equipment2 = getEquipmentSample2();
        assertThat(equipment1).isNotEqualTo(equipment2);
    }

    @Test
    void manufacturerTest() {
        Equipment equipment = getEquipmentRandomSampleGenerator();
        Organization organizationBack = getOrganizationRandomSampleGenerator();

        equipment.setManufacturer(organizationBack);
        assertThat(equipment.getManufacturer()).isEqualTo(organizationBack);

        equipment.manufacturer(null);
        assertThat(equipment.getManufacturer()).isNull();
    }

    @Test
    void plantSectionTest() {
        Equipment equipment = getEquipmentRandomSampleGenerator();
        PlantSection plantSectionBack = getPlantSectionRandomSampleGenerator();

        equipment.setPlantSection(plantSectionBack);
        assertThat(equipment.getPlantSection()).isEqualTo(plantSectionBack);

        equipment.plantSection(null);
        assertThat(equipment.getPlantSection()).isNull();
    }

    @Test
    void equipmentCategoryTest() {
        Equipment equipment = getEquipmentRandomSampleGenerator();
        EquipmentCategory equipmentCategoryBack = getEquipmentCategoryRandomSampleGenerator();

        equipment.setEquipmentCategory(equipmentCategoryBack);
        assertThat(equipment.getEquipmentCategory()).isEqualTo(equipmentCategoryBack);

        equipment.equipmentCategory(null);
        assertThat(equipment.getEquipmentCategory()).isNull();
    }

    @Test
    void equipmentTypeTest() {
        Equipment equipment = getEquipmentRandomSampleGenerator();
        EquipmentType equipmentTypeBack = getEquipmentTypeRandomSampleGenerator();

        equipment.setEquipmentType(equipmentTypeBack);
        assertThat(equipment.getEquipmentType()).isEqualTo(equipmentTypeBack);

        equipment.equipmentType(null);
        assertThat(equipment.getEquipmentType()).isNull();
    }

    @Test
    void plantLocationTest() {
        Equipment equipment = getEquipmentRandomSampleGenerator();
        PlantLocation plantLocationBack = getPlantLocationRandomSampleGenerator();

        equipment.setPlantLocation(plantLocationBack);
        assertThat(equipment.getPlantLocation()).isEqualTo(plantLocationBack);

        equipment.plantLocation(null);
        assertThat(equipment.getPlantLocation()).isNull();
    }

    @Test
    void weightUomTest() {
        Equipment equipment = getEquipmentRandomSampleGenerator();
        UnitOfMeasure unitOfMeasureBack = getUnitOfMeasureRandomSampleGenerator();

        equipment.setWeightUom(unitOfMeasureBack);
        assertThat(equipment.getWeightUom()).isEqualTo(unitOfMeasureBack);

        equipment.weightUom(null);
        assertThat(equipment.getWeightUom()).isNull();
    }

    @Test
    void procurementInformationTest() {
        Equipment equipment = getEquipmentRandomSampleGenerator();
        ProcurementInformation procurementInformationBack = getProcurementInformationRandomSampleGenerator();

        equipment.setProcurementInformation(procurementInformationBack);
        assertThat(equipment.getProcurementInformation()).isEqualTo(procurementInformationBack);

        equipment.procurementInformation(null);
        assertThat(equipment.getProcurementInformation()).isNull();
    }

    @Test
    void ehssCriticalTypeTest() {
        Equipment equipment = getEquipmentRandomSampleGenerator();
        EhssCriticalType ehssCriticalTypeBack = getEhssCriticalTypeRandomSampleGenerator();

        equipment.setEhssCriticalType(ehssCriticalTypeBack);
        assertThat(equipment.getEhssCriticalType()).isEqualTo(ehssCriticalTypeBack);

        equipment.ehssCriticalType(null);
        assertThat(equipment.getEhssCriticalType()).isNull();
    }

    @Test
    void regulatoryTypeTest() {
        Equipment equipment = getEquipmentRandomSampleGenerator();
        RegulatoryType regulatoryTypeBack = getRegulatoryTypeRandomSampleGenerator();

        equipment.setRegulatoryType(regulatoryTypeBack);
        assertThat(equipment.getRegulatoryType()).isEqualTo(regulatoryTypeBack);

        equipment.regulatoryType(null);
        assertThat(equipment.getRegulatoryType()).isNull();
    }

    @Test
    void equipmentStatusTest() {
        Equipment equipment = getEquipmentRandomSampleGenerator();
        EquipmentStatus equipmentStatusBack = getEquipmentStatusRandomSampleGenerator();

        equipment.setEquipmentStatus(equipmentStatusBack);
        assertThat(equipment.getEquipmentStatus()).isEqualTo(equipmentStatusBack);

        equipment.equipmentStatus(null);
        assertThat(equipment.getEquipmentStatus()).isNull();
    }

    @Test
    void ownerTest() {
        Equipment equipment = getEquipmentRandomSampleGenerator();
        OrganizationMember organizationMemberBack = getOrganizationMemberRandomSampleGenerator();

        equipment.setOwner(organizationMemberBack);
        assertThat(equipment.getOwner()).isEqualTo(organizationMemberBack);

        equipment.owner(null);
        assertThat(equipment.getOwner()).isNull();
    }

    @Test
    void fixedAssetTest() {
        Equipment equipment = getEquipmentRandomSampleGenerator();
        FixedAsset fixedAssetBack = getFixedAssetRandomSampleGenerator();

        equipment.setFixedAsset(fixedAssetBack);
        assertThat(equipment.getFixedAsset()).isEqualTo(fixedAssetBack);

        equipment.fixedAsset(null);
        assertThat(equipment.getFixedAsset()).isNull();
    }

    @Test
    void materialInventoryTest() {
        Equipment equipment = getEquipmentRandomSampleGenerator();
        MaterialInventory materialInventoryBack = getMaterialInventoryRandomSampleGenerator();

        equipment.setMaterialInventory(materialInventoryBack);
        assertThat(equipment.getMaterialInventory()).isEqualTo(materialInventoryBack);

        equipment.materialInventory(null);
        assertThat(equipment.getMaterialInventory()).isNull();
    }

    @Test
    void workTaskTest() {
        Equipment equipment = getEquipmentRandomSampleGenerator();
        WorkTask workTaskBack = getWorkTaskRandomSampleGenerator();

        equipment.addWorkTask(workTaskBack);
        assertThat(equipment.getWorkTasks()).containsOnly(workTaskBack);
        assertThat(workTaskBack.getEquipments()).containsOnly(equipment);

        equipment.removeWorkTask(workTaskBack);
        assertThat(equipment.getWorkTasks()).doesNotContain(workTaskBack);
        assertThat(workTaskBack.getEquipments()).doesNotContain(equipment);

        equipment.workTasks(new HashSet<>(Set.of(workTaskBack)));
        assertThat(equipment.getWorkTasks()).containsOnly(workTaskBack);
        assertThat(workTaskBack.getEquipments()).containsOnly(equipment);

        equipment.setWorkTasks(new HashSet<>());
        assertThat(equipment.getWorkTasks()).doesNotContain(workTaskBack);
        assertThat(workTaskBack.getEquipments()).doesNotContain(equipment);
    }
}
