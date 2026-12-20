package com.ocmms.cmms.domain;

import static com.ocmms.cmms.domain.AbcIndicatorTestSamples.*;
import static com.ocmms.cmms.domain.InstockTypeTestSamples.*;
import static com.ocmms.cmms.domain.MaterialCategoryTestSamples.*;
import static com.ocmms.cmms.domain.MaterialDisciplineTestSamples.*;
import static com.ocmms.cmms.domain.MaterialInstockTestSamples.*;
import static com.ocmms.cmms.domain.MaterialInventoryTestSamples.*;
import static com.ocmms.cmms.domain.MaterialTypeTestSamples.*;
import static com.ocmms.cmms.domain.OrganizationMemberTestSamples.*;
import static com.ocmms.cmms.domain.UnitOfMeasureTestSamples.*;
import static com.ocmms.cmms.domain.UnspscCodeTestSamples.*;
import static org.assertj.core.api.Assertions.assertThat;

import com.ocmms.cmms.web.rest.TestUtil;
import java.util.HashSet;
import java.util.Set;
import org.junit.jupiter.api.Test;

class MaterialInventoryTest {

    @Test
    void equalsVerifier() throws Exception {
        TestUtil.equalsVerifier(MaterialInventory.class);
        MaterialInventory materialInventory1 = getMaterialInventorySample1();
        MaterialInventory materialInventory2 = new MaterialInventory();
        assertThat(materialInventory1).isNotEqualTo(materialInventory2);

        materialInventory2.setId(materialInventory1.getId());
        assertThat(materialInventory1).isEqualTo(materialInventory2);

        materialInventory2 = getMaterialInventorySample2();
        assertThat(materialInventory1).isNotEqualTo(materialInventory2);
    }

    @Test
    void ownerTest() {
        MaterialInventory materialInventory = getMaterialInventoryRandomSampleGenerator();
        OrganizationMember organizationMemberBack = getOrganizationMemberRandomSampleGenerator();

        materialInventory.setOwner(organizationMemberBack);
        assertThat(materialInventory.getOwner()).isEqualTo(organizationMemberBack);

        materialInventory.owner(null);
        assertThat(materialInventory.getOwner()).isNull();
    }

    @Test
    void abcIndicatorTest() {
        MaterialInventory materialInventory = getMaterialInventoryRandomSampleGenerator();
        AbcIndicator abcIndicatorBack = getAbcIndicatorRandomSampleGenerator();

        materialInventory.setAbcIndicator(abcIndicatorBack);
        assertThat(materialInventory.getAbcIndicator()).isEqualTo(abcIndicatorBack);

        materialInventory.abcIndicator(null);
        assertThat(materialInventory.getAbcIndicator()).isNull();
    }

    @Test
    void unitOfMeasureTest() {
        MaterialInventory materialInventory = getMaterialInventoryRandomSampleGenerator();
        UnitOfMeasure unitOfMeasureBack = getUnitOfMeasureRandomSampleGenerator();

        materialInventory.setUnitOfMeasure(unitOfMeasureBack);
        assertThat(materialInventory.getUnitOfMeasure()).isEqualTo(unitOfMeasureBack);

        materialInventory.unitOfMeasure(null);
        assertThat(materialInventory.getUnitOfMeasure()).isNull();
    }

    @Test
    void materialTypeTest() {
        MaterialInventory materialInventory = getMaterialInventoryRandomSampleGenerator();
        MaterialType materialTypeBack = getMaterialTypeRandomSampleGenerator();

        materialInventory.setMaterialType(materialTypeBack);
        assertThat(materialInventory.getMaterialType()).isEqualTo(materialTypeBack);

        materialInventory.materialType(null);
        assertThat(materialInventory.getMaterialType()).isNull();
    }

    @Test
    void materialDisciplineTest() {
        MaterialInventory materialInventory = getMaterialInventoryRandomSampleGenerator();
        MaterialDiscipline materialDisciplineBack = getMaterialDisciplineRandomSampleGenerator();

        materialInventory.setMaterialDiscipline(materialDisciplineBack);
        assertThat(materialInventory.getMaterialDiscipline()).isEqualTo(materialDisciplineBack);

        materialInventory.materialDiscipline(null);
        assertThat(materialInventory.getMaterialDiscipline()).isNull();
    }

    @Test
    void materialCategoryTest() {
        MaterialInventory materialInventory = getMaterialInventoryRandomSampleGenerator();
        MaterialCategory materialCategoryBack = getMaterialCategoryRandomSampleGenerator();

        materialInventory.setMaterialCategory(materialCategoryBack);
        assertThat(materialInventory.getMaterialCategory()).isEqualTo(materialCategoryBack);

        materialInventory.materialCategory(null);
        assertThat(materialInventory.getMaterialCategory()).isNull();
    }

    @Test
    void instockTypeTest() {
        MaterialInventory materialInventory = getMaterialInventoryRandomSampleGenerator();
        InstockType instockTypeBack = getInstockTypeRandomSampleGenerator();

        materialInventory.setInstockType(instockTypeBack);
        assertThat(materialInventory.getInstockType()).isEqualTo(instockTypeBack);

        materialInventory.instockType(null);
        assertThat(materialInventory.getInstockType()).isNull();
    }

    @Test
    void unspscCodeTest() {
        MaterialInventory materialInventory = getMaterialInventoryRandomSampleGenerator();
        UnspscCode unspscCodeBack = getUnspscCodeRandomSampleGenerator();

        materialInventory.setUnspscCode(unspscCodeBack);
        assertThat(materialInventory.getUnspscCode()).isEqualTo(unspscCodeBack);

        materialInventory.unspscCode(null);
        assertThat(materialInventory.getUnspscCode()).isNull();
    }

    @Test
    void materialInstockTest() {
        MaterialInventory materialInventory = getMaterialInventoryRandomSampleGenerator();
        MaterialInstock materialInstockBack = getMaterialInstockRandomSampleGenerator();

        materialInventory.addMaterialInstock(materialInstockBack);
        assertThat(materialInventory.getMaterialInstocks()).containsOnly(materialInstockBack);
        assertThat(materialInstockBack.getMaterialInventory()).isEqualTo(materialInventory);

        materialInventory.removeMaterialInstock(materialInstockBack);
        assertThat(materialInventory.getMaterialInstocks()).doesNotContain(materialInstockBack);
        assertThat(materialInstockBack.getMaterialInventory()).isNull();

        materialInventory.materialInstocks(new HashSet<>(Set.of(materialInstockBack)));
        assertThat(materialInventory.getMaterialInstocks()).containsOnly(materialInstockBack);
        assertThat(materialInstockBack.getMaterialInventory()).isEqualTo(materialInventory);

        materialInventory.setMaterialInstocks(new HashSet<>());
        assertThat(materialInventory.getMaterialInstocks()).doesNotContain(materialInstockBack);
        assertThat(materialInstockBack.getMaterialInventory()).isNull();
    }
}
