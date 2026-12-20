package com.ocmms.cmms.service.dto;

import java.io.Serializable;
import java.math.BigDecimal;
import java.time.Instant;
import java.util.Objects;

/**
 * A DTO for the {@link com.ocmms.cmms.domain.ProcessAlarmDefinition} entity.
 */
@SuppressWarnings("common-java:DuplicatedBlocks")
public class ProcessAlarmDefinitionDTO implements Serializable {

    private Long id;

    private BigDecimal setValue;

    private BigDecimal lowLow;

    private BigDecimal low;

    private BigDecimal high;

    private BigDecimal highHigh;

    private String description;

    private BigDecimal alarmDeadband;

    private BigDecimal onDelay;

    private BigDecimal offDelay;

    private String alarmGroup;

    private String alarmMessage;

    private String interlockAction;

    private String recommendAction;

    private String memo;

    private String alarmAction;

    private String createdBy;

    private Instant createdDate;

    private String lastModifiedBy;

    private Instant lastModifiedDate;

    private OtDeviceDTO otDevice;

    private EquipmentDTO equipment;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public BigDecimal getSetValue() {
        return setValue;
    }

    public void setSetValue(BigDecimal setValue) {
        this.setValue = setValue;
    }

    public BigDecimal getLowLow() {
        return lowLow;
    }

    public void setLowLow(BigDecimal lowLow) {
        this.lowLow = lowLow;
    }

    public BigDecimal getLow() {
        return low;
    }

    public void setLow(BigDecimal low) {
        this.low = low;
    }

    public BigDecimal getHigh() {
        return high;
    }

    public void setHigh(BigDecimal high) {
        this.high = high;
    }

    public BigDecimal getHighHigh() {
        return highHigh;
    }

    public void setHighHigh(BigDecimal highHigh) {
        this.highHigh = highHigh;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public BigDecimal getAlarmDeadband() {
        return alarmDeadband;
    }

    public void setAlarmDeadband(BigDecimal alarmDeadband) {
        this.alarmDeadband = alarmDeadband;
    }

    public BigDecimal getOnDelay() {
        return onDelay;
    }

    public void setOnDelay(BigDecimal onDelay) {
        this.onDelay = onDelay;
    }

    public BigDecimal getOffDelay() {
        return offDelay;
    }

    public void setOffDelay(BigDecimal offDelay) {
        this.offDelay = offDelay;
    }

    public String getAlarmGroup() {
        return alarmGroup;
    }

    public void setAlarmGroup(String alarmGroup) {
        this.alarmGroup = alarmGroup;
    }

    public String getAlarmMessage() {
        return alarmMessage;
    }

    public void setAlarmMessage(String alarmMessage) {
        this.alarmMessage = alarmMessage;
    }

    public String getInterlockAction() {
        return interlockAction;
    }

    public void setInterlockAction(String interlockAction) {
        this.interlockAction = interlockAction;
    }

    public String getRecommendAction() {
        return recommendAction;
    }

    public void setRecommendAction(String recommendAction) {
        this.recommendAction = recommendAction;
    }

    public String getMemo() {
        return memo;
    }

    public void setMemo(String memo) {
        this.memo = memo;
    }

    public String getAlarmAction() {
        return alarmAction;
    }

    public void setAlarmAction(String alarmAction) {
        this.alarmAction = alarmAction;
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

    public OtDeviceDTO getOtDevice() {
        return otDevice;
    }

    public void setOtDevice(OtDeviceDTO otDevice) {
        this.otDevice = otDevice;
    }

    public EquipmentDTO getEquipment() {
        return equipment;
    }

    public void setEquipment(EquipmentDTO equipment) {
        this.equipment = equipment;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof ProcessAlarmDefinitionDTO)) {
            return false;
        }

        ProcessAlarmDefinitionDTO processAlarmDefinitionDTO = (ProcessAlarmDefinitionDTO) o;
        if (this.id == null) {
            return false;
        }
        return Objects.equals(this.id, processAlarmDefinitionDTO.id);
    }

    @Override
    public int hashCode() {
        return Objects.hash(this.id);
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "ProcessAlarmDefinitionDTO{" +
            "id=" + getId() +
            ", setValue=" + getSetValue() +
            ", lowLow=" + getLowLow() +
            ", low=" + getLow() +
            ", high=" + getHigh() +
            ", highHigh=" + getHighHigh() +
            ", description='" + getDescription() + "'" +
            ", alarmDeadband=" + getAlarmDeadband() +
            ", onDelay=" + getOnDelay() +
            ", offDelay=" + getOffDelay() +
            ", alarmGroup='" + getAlarmGroup() + "'" +
            ", alarmMessage='" + getAlarmMessage() + "'" +
            ", interlockAction='" + getInterlockAction() + "'" +
            ", recommendAction='" + getRecommendAction() + "'" +
            ", memo='" + getMemo() + "'" +
            ", alarmAction='" + getAlarmAction() + "'" +
            ", createdBy='" + getCreatedBy() + "'" +
            ", createdDate='" + getCreatedDate() + "'" +
            ", lastModifiedBy='" + getLastModifiedBy() + "'" +
            ", lastModifiedDate='" + getLastModifiedDate() + "'" +
            ", otDevice=" + getOtDevice() +
            ", equipment=" + getEquipment() +
            "}";
    }
}
