package com.ocmms.cmms.service.criteria;

import com.ocmms.cmms.domain.enumeration.RfidProtocol;
import com.ocmms.cmms.domain.enumeration.RfidTerminalType;
import java.io.Serial;
import java.io.Serializable;
import java.util.Objects;
import java.util.Optional;
import org.springdoc.core.annotations.ParameterObject;
import tech.jhipster.service.Criteria;
import tech.jhipster.service.filter.*;

/**
 * Criteria class for the {@link com.ocmms.cmms.domain.RfidReaderTerminal} entity. This class is used
 * in {@link com.ocmms.cmms.web.rest.RfidReaderTerminalResource} to receive all the possible filtering options from
 * the Http GET request parameters.
 * For example the following could be a valid request:
 * {@code /rfid-reader-terminals?id.greaterThan=5&attr1.contains=something&attr2.specified=false}
 * As Spring is unable to properly convert the types, unless specific {@link Filter} class are used, we need to use
 * fix type specific filters.
 */
@ParameterObject
@SuppressWarnings("common-java:DuplicatedBlocks")
public class RfidReaderTerminalCriteria implements Serializable, Criteria {

    /**
     * Class for filtering RfidTerminalType
     */
    public static class RfidTerminalTypeFilter extends Filter<RfidTerminalType> {

        public RfidTerminalTypeFilter() {}

        public RfidTerminalTypeFilter(RfidTerminalTypeFilter filter) {
            super(filter);
        }

        @Override
        public RfidTerminalTypeFilter copy() {
            return new RfidTerminalTypeFilter(this);
        }
    }

    /**
     * Class for filtering RfidProtocol
     */
    public static class RfidProtocolFilter extends Filter<RfidProtocol> {

        public RfidProtocolFilter() {}

        public RfidProtocolFilter(RfidProtocolFilter filter) {
            super(filter);
        }

        @Override
        public RfidProtocolFilter copy() {
            return new RfidProtocolFilter(this);
        }
    }

    @Serial
    private static final long serialVersionUID = 1L;

    private LongFilter id;

    private StringFilter terminalCode;

    private StringFilter name;

    private StringFilter manufacturer;

    private StringFilter model;

    private StringFilter serialNumber;

    private RfidTerminalTypeFilter terminalType;

    private RfidProtocolFilter protocol;

    private StringFilter endpointUrl;

    private StringFilter credentialReference;

    private StringFilter decoderKey;

    private StringFilter configuration;

    private IntegerFilter antennaCount;

    private StringFilter firmwareVersion;

    private BooleanFilter enabled;

    private ZonedDateTimeFilter lastHeartbeatAt;

    private StringFilter createdBy;

    private InstantFilter createdDate;

    private StringFilter lastModifiedBy;

    private InstantFilter lastModifiedDate;

    private LongFilter warehouseId;

    private LongFilter functionalLocationId;

    private Boolean distinct;

    public RfidReaderTerminalCriteria() {}

    public RfidReaderTerminalCriteria(RfidReaderTerminalCriteria other) {
        this.id = other.optionalId().map(LongFilter::copy).orElse(null);
        this.terminalCode = other.optionalTerminalCode().map(StringFilter::copy).orElse(null);
        this.name = other.optionalName().map(StringFilter::copy).orElse(null);
        this.manufacturer = other.optionalManufacturer().map(StringFilter::copy).orElse(null);
        this.model = other.optionalModel().map(StringFilter::copy).orElse(null);
        this.serialNumber = other.optionalSerialNumber().map(StringFilter::copy).orElse(null);
        this.terminalType = other.optionalTerminalType().map(RfidTerminalTypeFilter::copy).orElse(null);
        this.protocol = other.optionalProtocol().map(RfidProtocolFilter::copy).orElse(null);
        this.endpointUrl = other.optionalEndpointUrl().map(StringFilter::copy).orElse(null);
        this.credentialReference = other.optionalCredentialReference().map(StringFilter::copy).orElse(null);
        this.decoderKey = other.optionalDecoderKey().map(StringFilter::copy).orElse(null);
        this.configuration = other.optionalConfiguration().map(StringFilter::copy).orElse(null);
        this.antennaCount = other.optionalAntennaCount().map(IntegerFilter::copy).orElse(null);
        this.firmwareVersion = other.optionalFirmwareVersion().map(StringFilter::copy).orElse(null);
        this.enabled = other.optionalEnabled().map(BooleanFilter::copy).orElse(null);
        this.lastHeartbeatAt = other.optionalLastHeartbeatAt().map(ZonedDateTimeFilter::copy).orElse(null);
        this.createdBy = other.optionalCreatedBy().map(StringFilter::copy).orElse(null);
        this.createdDate = other.optionalCreatedDate().map(InstantFilter::copy).orElse(null);
        this.lastModifiedBy = other.optionalLastModifiedBy().map(StringFilter::copy).orElse(null);
        this.lastModifiedDate = other.optionalLastModifiedDate().map(InstantFilter::copy).orElse(null);
        this.warehouseId = other.optionalWarehouseId().map(LongFilter::copy).orElse(null);
        this.functionalLocationId = other.optionalFunctionalLocationId().map(LongFilter::copy).orElse(null);
        this.distinct = other.distinct;
    }

    @Override
    public RfidReaderTerminalCriteria copy() {
        return new RfidReaderTerminalCriteria(this);
    }

    public LongFilter getId() {
        return id;
    }

    public Optional<LongFilter> optionalId() {
        return Optional.ofNullable(id);
    }

    public LongFilter id() {
        if (id == null) {
            setId(new LongFilter());
        }
        return id;
    }

    public void setId(LongFilter id) {
        this.id = id;
    }

    public StringFilter getTerminalCode() {
        return terminalCode;
    }

    public Optional<StringFilter> optionalTerminalCode() {
        return Optional.ofNullable(terminalCode);
    }

    public StringFilter terminalCode() {
        if (terminalCode == null) {
            setTerminalCode(new StringFilter());
        }
        return terminalCode;
    }

    public void setTerminalCode(StringFilter terminalCode) {
        this.terminalCode = terminalCode;
    }

    public StringFilter getName() {
        return name;
    }

    public Optional<StringFilter> optionalName() {
        return Optional.ofNullable(name);
    }

    public StringFilter name() {
        if (name == null) {
            setName(new StringFilter());
        }
        return name;
    }

    public void setName(StringFilter name) {
        this.name = name;
    }

    public StringFilter getManufacturer() {
        return manufacturer;
    }

    public Optional<StringFilter> optionalManufacturer() {
        return Optional.ofNullable(manufacturer);
    }

    public StringFilter manufacturer() {
        if (manufacturer == null) {
            setManufacturer(new StringFilter());
        }
        return manufacturer;
    }

    public void setManufacturer(StringFilter manufacturer) {
        this.manufacturer = manufacturer;
    }

    public StringFilter getModel() {
        return model;
    }

    public Optional<StringFilter> optionalModel() {
        return Optional.ofNullable(model);
    }

    public StringFilter model() {
        if (model == null) {
            setModel(new StringFilter());
        }
        return model;
    }

    public void setModel(StringFilter model) {
        this.model = model;
    }

    public StringFilter getSerialNumber() {
        return serialNumber;
    }

    public Optional<StringFilter> optionalSerialNumber() {
        return Optional.ofNullable(serialNumber);
    }

    public StringFilter serialNumber() {
        if (serialNumber == null) {
            setSerialNumber(new StringFilter());
        }
        return serialNumber;
    }

    public void setSerialNumber(StringFilter serialNumber) {
        this.serialNumber = serialNumber;
    }

    public RfidTerminalTypeFilter getTerminalType() {
        return terminalType;
    }

    public Optional<RfidTerminalTypeFilter> optionalTerminalType() {
        return Optional.ofNullable(terminalType);
    }

    public RfidTerminalTypeFilter terminalType() {
        if (terminalType == null) {
            setTerminalType(new RfidTerminalTypeFilter());
        }
        return terminalType;
    }

    public void setTerminalType(RfidTerminalTypeFilter terminalType) {
        this.terminalType = terminalType;
    }

    public RfidProtocolFilter getProtocol() {
        return protocol;
    }

    public Optional<RfidProtocolFilter> optionalProtocol() {
        return Optional.ofNullable(protocol);
    }

    public RfidProtocolFilter protocol() {
        if (protocol == null) {
            setProtocol(new RfidProtocolFilter());
        }
        return protocol;
    }

    public void setProtocol(RfidProtocolFilter protocol) {
        this.protocol = protocol;
    }

    public StringFilter getEndpointUrl() {
        return endpointUrl;
    }

    public Optional<StringFilter> optionalEndpointUrl() {
        return Optional.ofNullable(endpointUrl);
    }

    public StringFilter endpointUrl() {
        if (endpointUrl == null) {
            setEndpointUrl(new StringFilter());
        }
        return endpointUrl;
    }

    public void setEndpointUrl(StringFilter endpointUrl) {
        this.endpointUrl = endpointUrl;
    }

    public StringFilter getCredentialReference() {
        return credentialReference;
    }

    public Optional<StringFilter> optionalCredentialReference() {
        return Optional.ofNullable(credentialReference);
    }

    public StringFilter credentialReference() {
        if (credentialReference == null) {
            setCredentialReference(new StringFilter());
        }
        return credentialReference;
    }

    public void setCredentialReference(StringFilter credentialReference) {
        this.credentialReference = credentialReference;
    }

    public StringFilter getDecoderKey() {
        return decoderKey;
    }

    public Optional<StringFilter> optionalDecoderKey() {
        return Optional.ofNullable(decoderKey);
    }

    public StringFilter decoderKey() {
        if (decoderKey == null) {
            setDecoderKey(new StringFilter());
        }
        return decoderKey;
    }

    public void setDecoderKey(StringFilter decoderKey) {
        this.decoderKey = decoderKey;
    }

    public StringFilter getConfiguration() {
        return configuration;
    }

    public Optional<StringFilter> optionalConfiguration() {
        return Optional.ofNullable(configuration);
    }

    public StringFilter configuration() {
        if (configuration == null) {
            setConfiguration(new StringFilter());
        }
        return configuration;
    }

    public void setConfiguration(StringFilter configuration) {
        this.configuration = configuration;
    }

    public IntegerFilter getAntennaCount() {
        return antennaCount;
    }

    public Optional<IntegerFilter> optionalAntennaCount() {
        return Optional.ofNullable(antennaCount);
    }

    public IntegerFilter antennaCount() {
        if (antennaCount == null) {
            setAntennaCount(new IntegerFilter());
        }
        return antennaCount;
    }

    public void setAntennaCount(IntegerFilter antennaCount) {
        this.antennaCount = antennaCount;
    }

    public StringFilter getFirmwareVersion() {
        return firmwareVersion;
    }

    public Optional<StringFilter> optionalFirmwareVersion() {
        return Optional.ofNullable(firmwareVersion);
    }

    public StringFilter firmwareVersion() {
        if (firmwareVersion == null) {
            setFirmwareVersion(new StringFilter());
        }
        return firmwareVersion;
    }

    public void setFirmwareVersion(StringFilter firmwareVersion) {
        this.firmwareVersion = firmwareVersion;
    }

    public BooleanFilter getEnabled() {
        return enabled;
    }

    public Optional<BooleanFilter> optionalEnabled() {
        return Optional.ofNullable(enabled);
    }

    public BooleanFilter enabled() {
        if (enabled == null) {
            setEnabled(new BooleanFilter());
        }
        return enabled;
    }

    public void setEnabled(BooleanFilter enabled) {
        this.enabled = enabled;
    }

    public ZonedDateTimeFilter getLastHeartbeatAt() {
        return lastHeartbeatAt;
    }

    public Optional<ZonedDateTimeFilter> optionalLastHeartbeatAt() {
        return Optional.ofNullable(lastHeartbeatAt);
    }

    public ZonedDateTimeFilter lastHeartbeatAt() {
        if (lastHeartbeatAt == null) {
            setLastHeartbeatAt(new ZonedDateTimeFilter());
        }
        return lastHeartbeatAt;
    }

    public void setLastHeartbeatAt(ZonedDateTimeFilter lastHeartbeatAt) {
        this.lastHeartbeatAt = lastHeartbeatAt;
    }

    public StringFilter getCreatedBy() {
        return createdBy;
    }

    public Optional<StringFilter> optionalCreatedBy() {
        return Optional.ofNullable(createdBy);
    }

    public StringFilter createdBy() {
        if (createdBy == null) {
            setCreatedBy(new StringFilter());
        }
        return createdBy;
    }

    public void setCreatedBy(StringFilter createdBy) {
        this.createdBy = createdBy;
    }

    public InstantFilter getCreatedDate() {
        return createdDate;
    }

    public Optional<InstantFilter> optionalCreatedDate() {
        return Optional.ofNullable(createdDate);
    }

    public InstantFilter createdDate() {
        if (createdDate == null) {
            setCreatedDate(new InstantFilter());
        }
        return createdDate;
    }

    public void setCreatedDate(InstantFilter createdDate) {
        this.createdDate = createdDate;
    }

    public StringFilter getLastModifiedBy() {
        return lastModifiedBy;
    }

    public Optional<StringFilter> optionalLastModifiedBy() {
        return Optional.ofNullable(lastModifiedBy);
    }

    public StringFilter lastModifiedBy() {
        if (lastModifiedBy == null) {
            setLastModifiedBy(new StringFilter());
        }
        return lastModifiedBy;
    }

    public void setLastModifiedBy(StringFilter lastModifiedBy) {
        this.lastModifiedBy = lastModifiedBy;
    }

    public InstantFilter getLastModifiedDate() {
        return lastModifiedDate;
    }

    public Optional<InstantFilter> optionalLastModifiedDate() {
        return Optional.ofNullable(lastModifiedDate);
    }

    public InstantFilter lastModifiedDate() {
        if (lastModifiedDate == null) {
            setLastModifiedDate(new InstantFilter());
        }
        return lastModifiedDate;
    }

    public void setLastModifiedDate(InstantFilter lastModifiedDate) {
        this.lastModifiedDate = lastModifiedDate;
    }

    public LongFilter getWarehouseId() {
        return warehouseId;
    }

    public Optional<LongFilter> optionalWarehouseId() {
        return Optional.ofNullable(warehouseId);
    }

    public LongFilter warehouseId() {
        if (warehouseId == null) {
            setWarehouseId(new LongFilter());
        }
        return warehouseId;
    }

    public void setWarehouseId(LongFilter warehouseId) {
        this.warehouseId = warehouseId;
    }

    public LongFilter getFunctionalLocationId() {
        return functionalLocationId;
    }

    public Optional<LongFilter> optionalFunctionalLocationId() {
        return Optional.ofNullable(functionalLocationId);
    }

    public LongFilter functionalLocationId() {
        if (functionalLocationId == null) {
            setFunctionalLocationId(new LongFilter());
        }
        return functionalLocationId;
    }

    public void setFunctionalLocationId(LongFilter functionalLocationId) {
        this.functionalLocationId = functionalLocationId;
    }

    public Boolean getDistinct() {
        return distinct;
    }

    public Optional<Boolean> optionalDistinct() {
        return Optional.ofNullable(distinct);
    }

    public Boolean distinct() {
        if (distinct == null) {
            setDistinct(true);
        }
        return distinct;
    }

    public void setDistinct(Boolean distinct) {
        this.distinct = distinct;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || getClass() != o.getClass()) {
            return false;
        }
        final RfidReaderTerminalCriteria that = (RfidReaderTerminalCriteria) o;
        return (
            Objects.equals(id, that.id) &&
            Objects.equals(terminalCode, that.terminalCode) &&
            Objects.equals(name, that.name) &&
            Objects.equals(manufacturer, that.manufacturer) &&
            Objects.equals(model, that.model) &&
            Objects.equals(serialNumber, that.serialNumber) &&
            Objects.equals(terminalType, that.terminalType) &&
            Objects.equals(protocol, that.protocol) &&
            Objects.equals(endpointUrl, that.endpointUrl) &&
            Objects.equals(credentialReference, that.credentialReference) &&
            Objects.equals(decoderKey, that.decoderKey) &&
            Objects.equals(configuration, that.configuration) &&
            Objects.equals(antennaCount, that.antennaCount) &&
            Objects.equals(firmwareVersion, that.firmwareVersion) &&
            Objects.equals(enabled, that.enabled) &&
            Objects.equals(lastHeartbeatAt, that.lastHeartbeatAt) &&
            Objects.equals(createdBy, that.createdBy) &&
            Objects.equals(createdDate, that.createdDate) &&
            Objects.equals(lastModifiedBy, that.lastModifiedBy) &&
            Objects.equals(lastModifiedDate, that.lastModifiedDate) &&
            Objects.equals(warehouseId, that.warehouseId) &&
            Objects.equals(functionalLocationId, that.functionalLocationId) &&
            Objects.equals(distinct, that.distinct)
        );
    }

    @Override
    public int hashCode() {
        return Objects.hash(
            id,
            terminalCode,
            name,
            manufacturer,
            model,
            serialNumber,
            terminalType,
            protocol,
            endpointUrl,
            credentialReference,
            decoderKey,
            configuration,
            antennaCount,
            firmwareVersion,
            enabled,
            lastHeartbeatAt,
            createdBy,
            createdDate,
            lastModifiedBy,
            lastModifiedDate,
            warehouseId,
            functionalLocationId,
            distinct
        );
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "RfidReaderTerminalCriteria{" +
            optionalId().map(f -> "id=" + f + ", ").orElse("") +
            optionalTerminalCode().map(f -> "terminalCode=" + f + ", ").orElse("") +
            optionalName().map(f -> "name=" + f + ", ").orElse("") +
            optionalManufacturer().map(f -> "manufacturer=" + f + ", ").orElse("") +
            optionalModel().map(f -> "model=" + f + ", ").orElse("") +
            optionalSerialNumber().map(f -> "serialNumber=" + f + ", ").orElse("") +
            optionalTerminalType().map(f -> "terminalType=" + f + ", ").orElse("") +
            optionalProtocol().map(f -> "protocol=" + f + ", ").orElse("") +
            optionalEndpointUrl().map(f -> "endpointUrl=" + f + ", ").orElse("") +
            optionalCredentialReference().map(f -> "credentialReference=" + f + ", ").orElse("") +
            optionalDecoderKey().map(f -> "decoderKey=" + f + ", ").orElse("") +
            optionalConfiguration().map(f -> "configuration=" + f + ", ").orElse("") +
            optionalAntennaCount().map(f -> "antennaCount=" + f + ", ").orElse("") +
            optionalFirmwareVersion().map(f -> "firmwareVersion=" + f + ", ").orElse("") +
            optionalEnabled().map(f -> "enabled=" + f + ", ").orElse("") +
            optionalLastHeartbeatAt().map(f -> "lastHeartbeatAt=" + f + ", ").orElse("") +
            optionalCreatedBy().map(f -> "createdBy=" + f + ", ").orElse("") +
            optionalCreatedDate().map(f -> "createdDate=" + f + ", ").orElse("") +
            optionalLastModifiedBy().map(f -> "lastModifiedBy=" + f + ", ").orElse("") +
            optionalLastModifiedDate().map(f -> "lastModifiedDate=" + f + ", ").orElse("") +
            optionalWarehouseId().map(f -> "warehouseId=" + f + ", ").orElse("") +
            optionalFunctionalLocationId().map(f -> "functionalLocationId=" + f + ", ").orElse("") +
            optionalDistinct().map(f -> "distinct=" + f + ", ").orElse("") +
        "}";
    }
}
