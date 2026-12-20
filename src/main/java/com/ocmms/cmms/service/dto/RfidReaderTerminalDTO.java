package com.ocmms.cmms.service.dto;

import com.ocmms.cmms.domain.enumeration.RfidProtocol;
import com.ocmms.cmms.domain.enumeration.RfidTerminalType;
import jakarta.validation.constraints.*;
import java.io.Serializable;
import java.time.Instant;
import java.time.ZonedDateTime;
import java.util.Objects;

/**
 * A DTO for the {@link com.ocmms.cmms.domain.RfidReaderTerminal} entity.
 */
@SuppressWarnings("common-java:DuplicatedBlocks")
public class RfidReaderTerminalDTO implements Serializable {

    private Long id;

    @NotNull
    private String terminalCode;

    @NotNull
    private String name;

    private String manufacturer;

    private String model;

    private String serialNumber;

    @NotNull
    private RfidTerminalType terminalType;

    @NotNull
    private RfidProtocol protocol;

    private String endpointUrl;

    private String credentialReference;

    private String decoderKey;

    private String configuration;

    private Integer antennaCount;

    private String firmwareVersion;

    @NotNull
    private Boolean enabled;

    private ZonedDateTime lastHeartbeatAt;

    private String createdBy;

    private Instant createdDate;

    private String lastModifiedBy;

    private Instant lastModifiedDate;

    private WarehouseDTO warehouse;

    private FunctionalLocationDTO functionalLocation;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getTerminalCode() {
        return terminalCode;
    }

    public void setTerminalCode(String terminalCode) {
        this.terminalCode = terminalCode;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getManufacturer() {
        return manufacturer;
    }

    public void setManufacturer(String manufacturer) {
        this.manufacturer = manufacturer;
    }

    public String getModel() {
        return model;
    }

    public void setModel(String model) {
        this.model = model;
    }

    public String getSerialNumber() {
        return serialNumber;
    }

    public void setSerialNumber(String serialNumber) {
        this.serialNumber = serialNumber;
    }

    public RfidTerminalType getTerminalType() {
        return terminalType;
    }

    public void setTerminalType(RfidTerminalType terminalType) {
        this.terminalType = terminalType;
    }

    public RfidProtocol getProtocol() {
        return protocol;
    }

    public void setProtocol(RfidProtocol protocol) {
        this.protocol = protocol;
    }

    public String getEndpointUrl() {
        return endpointUrl;
    }

    public void setEndpointUrl(String endpointUrl) {
        this.endpointUrl = endpointUrl;
    }

    public String getCredentialReference() {
        return credentialReference;
    }

    public void setCredentialReference(String credentialReference) {
        this.credentialReference = credentialReference;
    }

    public String getDecoderKey() {
        return decoderKey;
    }

    public void setDecoderKey(String decoderKey) {
        this.decoderKey = decoderKey;
    }

    public String getConfiguration() {
        return configuration;
    }

    public void setConfiguration(String configuration) {
        this.configuration = configuration;
    }

    public Integer getAntennaCount() {
        return antennaCount;
    }

    public void setAntennaCount(Integer antennaCount) {
        this.antennaCount = antennaCount;
    }

    public String getFirmwareVersion() {
        return firmwareVersion;
    }

    public void setFirmwareVersion(String firmwareVersion) {
        this.firmwareVersion = firmwareVersion;
    }

    public Boolean getEnabled() {
        return enabled;
    }

    public void setEnabled(Boolean enabled) {
        this.enabled = enabled;
    }

    public ZonedDateTime getLastHeartbeatAt() {
        return lastHeartbeatAt;
    }

    public void setLastHeartbeatAt(ZonedDateTime lastHeartbeatAt) {
        this.lastHeartbeatAt = lastHeartbeatAt;
    }

    public String getCreatedBy() {
        return createdBy;
    }

    public void setCreatedBy(String createdBy) {
        this.createdBy = createdBy;
    }

    public Instant getCreatedDate() {
        return createdDate;
    }

    public void setCreatedDate(Instant createdDate) {
        this.createdDate = createdDate;
    }

    public String getLastModifiedBy() {
        return lastModifiedBy;
    }

    public void setLastModifiedBy(String lastModifiedBy) {
        this.lastModifiedBy = lastModifiedBy;
    }

    public Instant getLastModifiedDate() {
        return lastModifiedDate;
    }

    public void setLastModifiedDate(Instant lastModifiedDate) {
        this.lastModifiedDate = lastModifiedDate;
    }

    public WarehouseDTO getWarehouse() {
        return warehouse;
    }

    public void setWarehouse(WarehouseDTO warehouse) {
        this.warehouse = warehouse;
    }

    public FunctionalLocationDTO getFunctionalLocation() {
        return functionalLocation;
    }

    public void setFunctionalLocation(FunctionalLocationDTO functionalLocation) {
        this.functionalLocation = functionalLocation;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof RfidReaderTerminalDTO)) {
            return false;
        }

        RfidReaderTerminalDTO rfidReaderTerminalDTO = (RfidReaderTerminalDTO) o;
        if (this.id == null) {
            return false;
        }
        return Objects.equals(this.id, rfidReaderTerminalDTO.id);
    }

    @Override
    public int hashCode() {
        return Objects.hash(this.id);
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "RfidReaderTerminalDTO{" +
            "id=" + getId() +
            ", terminalCode='" + getTerminalCode() + "'" +
            ", name='" + getName() + "'" +
            ", manufacturer='" + getManufacturer() + "'" +
            ", model='" + getModel() + "'" +
            ", serialNumber='" + getSerialNumber() + "'" +
            ", terminalType='" + getTerminalType() + "'" +
            ", protocol='" + getProtocol() + "'" +
            ", endpointUrl='" + getEndpointUrl() + "'" +
            ", credentialReference='" + getCredentialReference() + "'" +
            ", decoderKey='" + getDecoderKey() + "'" +
            ", configuration='" + getConfiguration() + "'" +
            ", antennaCount=" + getAntennaCount() +
            ", firmwareVersion='" + getFirmwareVersion() + "'" +
            ", enabled='" + getEnabled() + "'" +
            ", lastHeartbeatAt='" + getLastHeartbeatAt() + "'" +
            ", createdBy='" + getCreatedBy() + "'" +
            ", createdDate='" + getCreatedDate() + "'" +
            ", lastModifiedBy='" + getLastModifiedBy() + "'" +
            ", lastModifiedDate='" + getLastModifiedDate() + "'" +
            ", warehouse=" + getWarehouse() +
            ", functionalLocation=" + getFunctionalLocation() +
            "}";
    }
}
