package com.ocmms.cmms.domain;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import jakarta.persistence.*;
import java.io.Serial;
import java.io.Serializable;
import java.math.BigDecimal;
import java.time.Instant;
import org.hibernate.annotations.Cache;
import org.hibernate.annotations.CacheConcurrencyStrategy;
import org.springframework.data.domain.Persistable;

/**
 * A ProcessAlarmDefinition.
 */
@Entity
@Table(name = "process_alarm_definition")
@Cache(usage = CacheConcurrencyStrategy.READ_WRITE)
@JsonIgnoreProperties(value = { "new" })
@SuppressWarnings("common-java:DuplicatedBlocks")
public class ProcessAlarmDefinition extends AbstractAuditingEntity<Long> implements Serializable, Persistable<Long> {

    @Serial
    private static final long serialVersionUID = 1L;

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Long id;

    @Column(name = "set_value", precision = 21, scale = 2)
    private BigDecimal setValue;

    @Column(name = "low_low", precision = 21, scale = 2)
    private BigDecimal lowLow;

    @Column(name = "low", precision = 21, scale = 2)
    private BigDecimal low;

    @Column(name = "high", precision = 21, scale = 2)
    private BigDecimal high;

    @Column(name = "high_high", precision = 21, scale = 2)
    private BigDecimal highHigh;

    @Column(name = "description")
    private String description;

    @Column(name = "alarm_deadband", precision = 21, scale = 2)
    private BigDecimal alarmDeadband;

    @Column(name = "on_delay", precision = 21, scale = 2)
    private BigDecimal onDelay;

    @Column(name = "off_delay", precision = 21, scale = 2)
    private BigDecimal offDelay;

    @Column(name = "alarm_group")
    private String alarmGroup;

    @Column(name = "alarm_message")
    private String alarmMessage;

    @Column(name = "interlock_action")
    private String interlockAction;

    @Column(name = "recommend_action")
    private String recommendAction;

    @Column(name = "memo")
    private String memo;

    @Column(name = "alarm_action")
    private String alarmAction;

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
    private OtDevice otDevice;

    @ManyToOne(fetch = FetchType.LAZY)
    @JsonIgnoreProperties(
        value = {
            "manufacturer",
            "plantSection",
            "equipmentCategory",
            "equipmentType",
            "plantLocation",
            "weightUom",
            "procurementInformation",
            "ehssCriticalType",
            "regulatoryType",
            "equipmentStatus",
            "owner",
            "fixedAsset",
            "materialInventory",
            "workTasks",
        },
        allowSetters = true
    )
    private Equipment equipment;

    // jhipster-needle-entity-add-field - JHipster will add fields here

    public Long getId() {
        return this.id;
    }

    public ProcessAlarmDefinition id(Long id) {
        this.setId(id);
        return this;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public BigDecimal getSetValue() {
        return this.setValue;
    }

    public ProcessAlarmDefinition setValue(BigDecimal setValue) {
        this.setSetValue(setValue);
        return this;
    }

    public void setSetValue(BigDecimal setValue) {
        this.setValue = setValue;
    }

    public BigDecimal getLowLow() {
        return this.lowLow;
    }

    public ProcessAlarmDefinition lowLow(BigDecimal lowLow) {
        this.setLowLow(lowLow);
        return this;
    }

    public void setLowLow(BigDecimal lowLow) {
        this.lowLow = lowLow;
    }

    public BigDecimal getLow() {
        return this.low;
    }

    public ProcessAlarmDefinition low(BigDecimal low) {
        this.setLow(low);
        return this;
    }

    public void setLow(BigDecimal low) {
        this.low = low;
    }

    public BigDecimal getHigh() {
        return this.high;
    }

    public ProcessAlarmDefinition high(BigDecimal high) {
        this.setHigh(high);
        return this;
    }

    public void setHigh(BigDecimal high) {
        this.high = high;
    }

    public BigDecimal getHighHigh() {
        return this.highHigh;
    }

    public ProcessAlarmDefinition highHigh(BigDecimal highHigh) {
        this.setHighHigh(highHigh);
        return this;
    }

    public void setHighHigh(BigDecimal highHigh) {
        this.highHigh = highHigh;
    }

    public String getDescription() {
        return this.description;
    }

    public ProcessAlarmDefinition description(String description) {
        this.setDescription(description);
        return this;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public BigDecimal getAlarmDeadband() {
        return this.alarmDeadband;
    }

    public ProcessAlarmDefinition alarmDeadband(BigDecimal alarmDeadband) {
        this.setAlarmDeadband(alarmDeadband);
        return this;
    }

    public void setAlarmDeadband(BigDecimal alarmDeadband) {
        this.alarmDeadband = alarmDeadband;
    }

    public BigDecimal getOnDelay() {
        return this.onDelay;
    }

    public ProcessAlarmDefinition onDelay(BigDecimal onDelay) {
        this.setOnDelay(onDelay);
        return this;
    }

    public void setOnDelay(BigDecimal onDelay) {
        this.onDelay = onDelay;
    }

    public BigDecimal getOffDelay() {
        return this.offDelay;
    }

    public ProcessAlarmDefinition offDelay(BigDecimal offDelay) {
        this.setOffDelay(offDelay);
        return this;
    }

    public void setOffDelay(BigDecimal offDelay) {
        this.offDelay = offDelay;
    }

    public String getAlarmGroup() {
        return this.alarmGroup;
    }

    public ProcessAlarmDefinition alarmGroup(String alarmGroup) {
        this.setAlarmGroup(alarmGroup);
        return this;
    }

    public void setAlarmGroup(String alarmGroup) {
        this.alarmGroup = alarmGroup;
    }

    public String getAlarmMessage() {
        return this.alarmMessage;
    }

    public ProcessAlarmDefinition alarmMessage(String alarmMessage) {
        this.setAlarmMessage(alarmMessage);
        return this;
    }

    public void setAlarmMessage(String alarmMessage) {
        this.alarmMessage = alarmMessage;
    }

    public String getInterlockAction() {
        return this.interlockAction;
    }

    public ProcessAlarmDefinition interlockAction(String interlockAction) {
        this.setInterlockAction(interlockAction);
        return this;
    }

    public void setInterlockAction(String interlockAction) {
        this.interlockAction = interlockAction;
    }

    public String getRecommendAction() {
        return this.recommendAction;
    }

    public ProcessAlarmDefinition recommendAction(String recommendAction) {
        this.setRecommendAction(recommendAction);
        return this;
    }

    public void setRecommendAction(String recommendAction) {
        this.recommendAction = recommendAction;
    }

    public String getMemo() {
        return this.memo;
    }

    public ProcessAlarmDefinition memo(String memo) {
        this.setMemo(memo);
        return this;
    }

    public void setMemo(String memo) {
        this.memo = memo;
    }

    public String getAlarmAction() {
        return this.alarmAction;
    }

    public ProcessAlarmDefinition alarmAction(String alarmAction) {
        this.setAlarmAction(alarmAction);
        return this;
    }

    public void setAlarmAction(String alarmAction) {
        this.alarmAction = alarmAction;
    }

    public String getCreatedBy() {
        return this.createdBy;
    }

    public ProcessAlarmDefinition createdBy(String createdBy) {
        this.setCreatedBy(createdBy);
        return this;
    }

    public void setCreatedBy(String createdBy) {
        this.createdBy = createdBy;
    }

    public Instant getCreatedDate() {
        return this.createdDate;
    }

    public ProcessAlarmDefinition createdDate(Instant createdDate) {
        this.setCreatedDate(createdDate);
        return this;
    }

    public void setCreatedDate(Instant createdDate) {
        this.createdDate = createdDate;
    }

    public String getLastModifiedBy() {
        return this.lastModifiedBy;
    }

    public ProcessAlarmDefinition lastModifiedBy(String lastModifiedBy) {
        this.setLastModifiedBy(lastModifiedBy);
        return this;
    }

    public void setLastModifiedBy(String lastModifiedBy) {
        this.lastModifiedBy = lastModifiedBy;
    }

    public Instant getLastModifiedDate() {
        return this.lastModifiedDate;
    }

    public ProcessAlarmDefinition lastModifiedDate(Instant lastModifiedDate) {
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

    public ProcessAlarmDefinition setIsPersisted() {
        this.isPersisted = true;
        return this;
    }

    public OtDevice getOtDevice() {
        return this.otDevice;
    }

    public void setOtDevice(OtDevice otDevice) {
        this.otDevice = otDevice;
    }

    public ProcessAlarmDefinition otDevice(OtDevice otDevice) {
        this.setOtDevice(otDevice);
        return this;
    }

    public Equipment getEquipment() {
        return this.equipment;
    }

    public void setEquipment(Equipment equipment) {
        this.equipment = equipment;
    }

    public ProcessAlarmDefinition equipment(Equipment equipment) {
        this.setEquipment(equipment);
        return this;
    }

    // jhipster-needle-entity-add-getters-setters - JHipster will add getters and setters here

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof ProcessAlarmDefinition)) {
            return false;
        }
        return getId() != null && getId().equals(((ProcessAlarmDefinition) o).getId());
    }

    @Override
    public int hashCode() {
        // see https://vladmihalcea.com/how-to-implement-equals-and-hashcode-using-the-jpa-entity-identifier/
        return getClass().hashCode();
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "ProcessAlarmDefinition{" +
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
            "}";
    }
}
