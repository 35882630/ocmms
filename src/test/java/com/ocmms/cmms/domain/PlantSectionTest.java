package com.ocmms.cmms.domain;

import static com.ocmms.cmms.domain.OrganizationTestSamples.*;
import static com.ocmms.cmms.domain.PlantSectionTestSamples.*;
import static org.assertj.core.api.Assertions.assertThat;

import com.ocmms.cmms.web.rest.TestUtil;
import org.junit.jupiter.api.Test;

class PlantSectionTest {

    @Test
    void equalsVerifier() throws Exception {
        TestUtil.equalsVerifier(PlantSection.class);
        PlantSection plantSection1 = getPlantSectionSample1();
        PlantSection plantSection2 = new PlantSection();
        assertThat(plantSection1).isNotEqualTo(plantSection2);

        plantSection2.setId(plantSection1.getId());
        assertThat(plantSection1).isEqualTo(plantSection2);

        plantSection2 = getPlantSectionSample2();
        assertThat(plantSection1).isNotEqualTo(plantSection2);
    }

    @Test
    void organizationTest() {
        PlantSection plantSection = getPlantSectionRandomSampleGenerator();
        Organization organizationBack = getOrganizationRandomSampleGenerator();

        plantSection.setOrganization(organizationBack);
        assertThat(plantSection.getOrganization()).isEqualTo(organizationBack);

        plantSection.organization(null);
        assertThat(plantSection.getOrganization()).isNull();
    }
}
