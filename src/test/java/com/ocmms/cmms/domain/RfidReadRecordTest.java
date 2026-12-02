package com.ocmms.cmms.domain;

import static com.ocmms.cmms.domain.AccessControlDoorTestSamples.*;
import static com.ocmms.cmms.domain.EquipmentTestSamples.*;
import static com.ocmms.cmms.domain.FunctionalLocationTestSamples.*;
import static com.ocmms.cmms.domain.OrganizationMemberTestSamples.*;
import static com.ocmms.cmms.domain.RfidReadRecordTestSamples.*;
import static com.ocmms.cmms.domain.RfidReaderTerminalTestSamples.*;
import static com.ocmms.cmms.domain.RfidTagTestSamples.*;
import static com.ocmms.cmms.domain.WarehouseTestSamples.*;
import static org.assertj.core.api.Assertions.assertThat;

import com.ocmms.cmms.web.rest.TestUtil;
import org.junit.jupiter.api.Test;

class RfidReadRecordTest {

    @Test
    void equalsVerifier() throws Exception {
        TestUtil.equalsVerifier(RfidReadRecord.class);
        RfidReadRecord rfidReadRecord1 = getRfidReadRecordSample1();
        RfidReadRecord rfidReadRecord2 = new RfidReadRecord();
        assertThat(rfidReadRecord1).isNotEqualTo(rfidReadRecord2);

        rfidReadRecord2.setId(rfidReadRecord1.getId());
        assertThat(rfidReadRecord1).isEqualTo(rfidReadRecord2);

        rfidReadRecord2 = getRfidReadRecordSample2();
        assertThat(rfidReadRecord1).isNotEqualTo(rfidReadRecord2);
    }

    @Test
    void rfidTagTest() {
        RfidReadRecord rfidReadRecord = getRfidReadRecordRandomSampleGenerator();
        RfidTag rfidTagBack = getRfidTagRandomSampleGenerator();

        rfidReadRecord.setRfidTag(rfidTagBack);
        assertThat(rfidReadRecord.getRfidTag()).isEqualTo(rfidTagBack);

        rfidReadRecord.rfidTag(null);
        assertThat(rfidReadRecord.getRfidTag()).isNull();
    }

    @Test
    void functionalLocationAtReadTest() {
        RfidReadRecord rfidReadRecord = getRfidReadRecordRandomSampleGenerator();
        FunctionalLocation functionalLocationBack = getFunctionalLocationRandomSampleGenerator();

        rfidReadRecord.setFunctionalLocationAtRead(functionalLocationBack);
        assertThat(rfidReadRecord.getFunctionalLocationAtRead()).isEqualTo(functionalLocationBack);

        rfidReadRecord.functionalLocationAtRead(null);
        assertThat(rfidReadRecord.getFunctionalLocationAtRead()).isNull();
    }

    @Test
    void warehouseAtReadTest() {
        RfidReadRecord rfidReadRecord = getRfidReadRecordRandomSampleGenerator();
        Warehouse warehouseBack = getWarehouseRandomSampleGenerator();

        rfidReadRecord.setWarehouseAtRead(warehouseBack);
        assertThat(rfidReadRecord.getWarehouseAtRead()).isEqualTo(warehouseBack);

        rfidReadRecord.warehouseAtRead(null);
        assertThat(rfidReadRecord.getWarehouseAtRead()).isNull();
    }

    @Test
    void terminalTest() {
        RfidReadRecord rfidReadRecord = getRfidReadRecordRandomSampleGenerator();
        RfidReaderTerminal rfidReaderTerminalBack = getRfidReaderTerminalRandomSampleGenerator();

        rfidReadRecord.setTerminal(rfidReaderTerminalBack);
        assertThat(rfidReadRecord.getTerminal()).isEqualTo(rfidReaderTerminalBack);

        rfidReadRecord.terminal(null);
        assertThat(rfidReadRecord.getTerminal()).isNull();
    }

    @Test
    void equipmentTest() {
        RfidReadRecord rfidReadRecord = getRfidReadRecordRandomSampleGenerator();
        Equipment equipmentBack = getEquipmentRandomSampleGenerator();

        rfidReadRecord.setEquipment(equipmentBack);
        assertThat(rfidReadRecord.getEquipment()).isEqualTo(equipmentBack);

        rfidReadRecord.equipment(null);
        assertThat(rfidReadRecord.getEquipment()).isNull();
    }

    @Test
    void memberTest() {
        RfidReadRecord rfidReadRecord = getRfidReadRecordRandomSampleGenerator();
        OrganizationMember organizationMemberBack = getOrganizationMemberRandomSampleGenerator();

        rfidReadRecord.setMember(organizationMemberBack);
        assertThat(rfidReadRecord.getMember()).isEqualTo(organizationMemberBack);

        rfidReadRecord.member(null);
        assertThat(rfidReadRecord.getMember()).isNull();
    }

    @Test
    void accessControlDoorTest() {
        RfidReadRecord rfidReadRecord = getRfidReadRecordRandomSampleGenerator();
        AccessControlDoor accessControlDoorBack = getAccessControlDoorRandomSampleGenerator();

        rfidReadRecord.setAccessControlDoor(accessControlDoorBack);
        assertThat(rfidReadRecord.getAccessControlDoor()).isEqualTo(accessControlDoorBack);

        rfidReadRecord.accessControlDoor(null);
        assertThat(rfidReadRecord.getAccessControlDoor()).isNull();
    }
}
