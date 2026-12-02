package com.ocmms.cmms.domain;

import static com.ocmms.cmms.domain.OrganizationTestSamples.*;
import static com.ocmms.cmms.domain.PlantLocationTestSamples.*;
import static org.assertj.core.api.Assertions.assertThat;

import com.ocmms.cmms.web.rest.TestUtil;
import org.junit.jupiter.api.Test;

class PlantLocationTest {

    @Test
    void equalsVerifier() throws Exception {
        TestUtil.equalsVerifier(PlantLocation.class);
        PlantLocation plantLocation1 = getPlantLocationSample1();
        PlantLocation plantLocation2 = new PlantLocation();
        assertThat(plantLocation1).isNotEqualTo(plantLocation2);

        plantLocation2.setId(plantLocation1.getId());
        assertThat(plantLocation1).isEqualTo(plantLocation2);

        plantLocation2 = getPlantLocationSample2();
        assertThat(plantLocation1).isNotEqualTo(plantLocation2);
    }

    @Test
    void organizationTest() {
        PlantLocation plantLocation = getPlantLocationRandomSampleGenerator();
        Organization organizationBack = getOrganizationRandomSampleGenerator();

        plantLocation.setOrganization(organizationBack);
        assertThat(plantLocation.getOrganization()).isEqualTo(organizationBack);

        plantLocation.organization(null);
        assertThat(plantLocation.getOrganization()).isNull();
    }
}
