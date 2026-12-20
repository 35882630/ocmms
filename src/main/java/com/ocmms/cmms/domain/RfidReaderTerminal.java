package com.ocmms.cmms.domain;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.ocmms.cmms.domain.enumeration.RfidProtocol;
import com.ocmms.cmms.domain.enumeration.RfidTerminalType;
import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import java.io.Serial;
import java.io.Serializable;
import java.time.Instant;
import java.time.ZonedDateTime;
import org.hibernate.annotations.Cache;
import org.hibernate.annotations.CacheConcurrencyStrategy;
import org.springframework.data.domain.Persistable;

/**
 * A RfidReaderTerminal.
 */
@Entity
@Table(name = "rfid_reader_terminal")
@Cache(usage = CacheConcurrencyStrategy.READ_WRITE)
@JsonIgnoreProperties(value = { "new" })
@SuppressWarnings("common-java:DuplicatedBlocks")
public class RfidReaderTerminal extends AbstractAuditingEntity<Long> implements Serializable, Persistable<Long> {

    @Serial
    private static final long serialVersionUID = 1L;

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Long id;

    @NotNull
    @Column(name = "terminal_code", nullable = false, unique = true)
    private String terminalCode;

    @NotNull
    @Column(name = "name", nullable = false)
    private String name;

    @Column(name = "manufacturer")
    private String manufacturer;

    @Column(name = "model")
    private String model;

    @Column(name = "serial_number", unique = true)
    private String serialNumber;

    @NotNull
    @Enumerated(EnumType.STRING)
    @Column(name = "terminal_type", nullable = false)
    private RfidTerminalType terminalType;

    @NotNull
    @Enumerated(EnumType.STRING)
    @Column(name = "protocol", nullable = false)
    private RfidProtocol protocol;

    @Column(name = "endpoint_url")
    private String endpointUrl;

    @Column(name = "credential_reference")
    private String credentialReference;

    @Column(name = "decoder_key")
    private String decoderKey;

    @Column(name = "configuration")
    private String configuration;

    @Column(name = "antenna_count")
    private Integer antennaCount;

    @Column(name = "firmware_version")
    private String firmwareVersion;

    @NotNull
    @Column(name = "enabled", nullable = false)
    private Boolean enabled;

    @Column(name = "last_heartbeat_at")
    private ZonedDateTime lastHeartbeatAt;

    @Column(name = "created_by")
    private String createdBy;

    @Column(name = "created_date")
    private Instant createdDate;

    @Column(name = "last_modified_by")
    private String lastModifiedBy;

    @Column(name = "last_modified_date")
    private Instant lastModifiedDate;

    @org.springframework.data.annotation.Transient
    @Transient
    private boolean isPersisted;

    @ManyToOne(fetch = FetchType.LAZY)
    private Warehouse warehouse;

    @ManyToOne(fetch = FetchType.LAZY)
    @JsonIgnoreProperties(
        value = { "abcIndicator", "organization", "plantSection", "plantLocation", "owner", "parentLocation", "workTasks" },
        allowSetters = true
    )
    private FunctionalLocation functionalLocation;

    // jhipster-needle-entity-add-field - JHipster will add fields here

    public Long getId() {
        return this.id;
    }

    public RfidReaderTerminal id(Long id) {
        this.setId(id);
        return this;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getTerminalCode() {
        return this.terminalCode;
    }

    public RfidReaderTerminal terminalCode(String terminalCode) {
        this.setTerminalCode(terminalCode);
        return this;
    }

    public void setTerminalCode(String terminalCode) {
        this.terminalCode = terminalCode;
    }

    public String getName() {
        return this.name;
    }

    public RfidReaderTerminal name(String name) {
        this.setName(name);
        return this;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getManufacturer() {
        return this.manufacturer;
    }

    public RfidReaderTerminal manufacturer(String manufacturer) {
        this.setManufacturer(manufacturer);
        return this;
    }

    public void setManufacturer(String manufacturer) {
        this.manufacturer = manufacturer;
    }

    public String getModel() {
        return this.model;
    }

    public RfidReaderTerminal model(String model) {
        this.setModel(model);
        return this;
    }

    public void setModel(String model) {
        this.model = model;
    }

    public String getSerialNumber() {
        return this.serialNumber;
    }

    public RfidReaderTerminal serialNumber(String serialNumber) {
        this.setSerialNumber(serialNumber);
        return this;
    }

    public void setSerialNumber(String serialNumber) {
        this.serialNumber = serialNumber;
    }

    public RfidTerminalType getTerminalType() {
        return this.terminalType;
    }

    public RfidReaderTerminal terminalType(RfidTerminalType terminalType) {
        this.setTerminalType(terminalType);
        return this;
    }

    public void setTerminalType(RfidTerminalType terminalType) {
        this.terminalType = terminalType;
    }

    public RfidProtocol getProtocol() {
        return this.protocol;
    }

    public RfidReaderTerminal protocol(RfidProtocol protocol) {
        this.setProtocol(protocol);
        return this;
    }

    public void setProtocol(RfidProtocol protocol) {
        this.protocol = protocol;
    }

    public String getEndpointUrl() {
        return this.endpointUrl;
    }

    public RfidReaderTerminal endpointUrl(String endpointUrl) {
        this.setEndpointUrl(endpointUrl);
        return this;
    }

    public void setEndpointUrl(String endpointUrl) {
        this.endpointUrl = endpointUrl;
    }

    public String getCredentialReference() {
        return this.credentialReference;
    }

    public RfidReaderTerminal credentialReference(String credentialReference) {
        this.setCredentialReference(credentialReference);
        return this;
    }

    public void setCredentialReference(String credentialReference) {
        this.credentialReference = credentialReference;
    }

    public String getDecoderKey() {
        return this.decoderKey;
    }

    public RfidReaderTerminal decoderKey(String decoderKey) {
        this.setDecoderKey(decoderKey);
        return this;
    }

    public void setDecoderKey(String decoderKey) {
        this.decoderKey = decoderKey;
    }

    public String getConfiguration() {
        return this.configuration;
    }

    public RfidReaderTerminal configuration(String configuration) {
        this.setConfiguration(configuration);
        return this;
    }

    public void setConfiguration(String configuration) {
        this.configuration = configuration;
    }

    public Integer getAntennaCount() {
        return this.antennaCount;
    }

    public RfidReaderTerminal antennaCount(Integer antennaCount) {
        this.setAntennaCount(antennaCount);
        return this;
    }

    public void setAntennaCount(Integer antennaCount) {
        this.antennaCount = antennaCount;
    }

    public String getFirmwareVersion() {
        return this.firmwareVersion;
    }

    public RfidReaderTerminal firmwareVersion(String firmwareVersion) {
        this.setFirmwareVersion(firmwareVersion);
        return this;
    }

    public void setFirmwareVersion(String firmwareVersion) {
        this.firmwareVersion = firmwareVersion;
    }

    public Boolean getEnabled() {
        return this.enabled;
    }

    public RfidReaderTerminal enabled(Boolean enabled) {
        this.setEnabled(enabled);
        return this;
    }

    public void setEnabled(Boolean enabled) {
        this.enabled = enabled;
    }

    public ZonedDateTime getLastHeartbeatAt() {
        return this.lastHeartbeatAt;
    }

    public RfidReaderTerminal lastHeartbeatAt(ZonedDateTime lastHeartbeatAt) {
        this.setLastHeartbeatAt(lastHeartbeatAt);
        return this;
    }

    public void setLastHeartbeatAt(ZonedDateTime lastHeartbeatAt) {
        this.lastHeartbeatAt = lastHeartbeatAt;
    }

    public String getCreatedBy() {
        return this.createdBy;
    }

    public RfidReaderTerminal createdBy(String createdBy) {
        this.setCreatedBy(createdBy);
        return this;
    }

    public void setCreatedBy(String createdBy) {
        this.createdBy = createdBy;
    }

    public Instant getCreatedDate() {
        return this.createdDate;
    }

    public RfidReaderTerminal createdDate(Instant createdDate) {
        this.setCreatedDate(createdDate);
        return this;
    }

    public void setCreatedDate(Instant createdDate) {
        this.createdDate = createdDate;
    }

    public String getLastModifiedBy() {
        return this.lastModifiedBy;
    }

    public RfidReaderTerminal lastModifiedBy(String lastModifiedBy) {
        this.setLastModifiedBy(lastModifiedBy);
        return this;
    }

    public void setLastModifiedBy(String lastModifiedBy) {
        this.lastModifiedBy = lastModifiedBy;
    }

    public Instant getLastModifiedDate() {
        return this.lastModifiedDate;
    }

    public RfidReaderTerminal lastModifiedDate(Instant lastModifiedDate) {
        this.setLastModifiedDate(lastModifiedDate);
        return this;
    }

    public void setLastModifiedDate(Instant lastModifiedDate) {
        this.lastModifiedDate = lastModifiedDate;
    }

    @PostLoad
    @PostPersist
    public void updateEntityState() {
        this.setIsPersisted();
    }

    @org.springframework.data.annotation.Transient
    @Transient
    @Override
    public boolean isNew() {
        return !this.isPersisted;
    }

    public RfidReaderTerminal setIsPersisted() {
        this.isPersisted = true;
        return this;
    }

    public Warehouse getWarehouse() {
        return this.warehouse;
    }

    public void setWarehouse(Warehouse warehouse) {
        this.warehouse = warehouse;
    }

    public RfidReaderTerminal warehouse(Warehouse warehouse) {
        this.setWarehouse(warehouse);
        return this;
    }

    public FunctionalLocation getFunctionalLocation() {
        return this.functionalLocation;
    }

    public void setFunctionalLocation(FunctionalLocation functionalLocation) {
        this.functionalLocation = functionalLocation;
    }

    public RfidReaderTerminal functionalLocation(FunctionalLocation functionalLocation) {
        this.setFunctionalLocation(functionalLocation);
        return this;
    }

    // jhipster-needle-entity-add-getters-setters - JHipster will add getters and setters here

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof RfidReaderTerminal)) {
            return false;
        }
        return getId() != null && getId().equals(((RfidReaderTerminal) o).getId());
    }

    @Override
    public int hashCode() {
        // see https://vladmihalcea.com/how-to-implement-equals-and-hashcode-using-the-jpa-entity-identifier/
        return getClass().hashCode();
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "RfidReaderTerminal{" +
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
            "}";
    }
}
