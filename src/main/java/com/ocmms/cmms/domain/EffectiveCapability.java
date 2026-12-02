package com.ocmms.cmms.domain;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import jakarta.persistence.*;
import java.io.Serial;
import java.io.Serializable;
import java.math.BigDecimal;
import java.time.ZonedDateTime;
import org.hibernate.annotations.Cache;
import org.hibernate.annotations.CacheConcurrencyStrategy;

/**
 * A EffectiveCapability.
 */
@Entity
@Table(name = "effective_capability")
@Cache(usage = CacheConcurrencyStrategy.READ_WRITE)
@SuppressWarnings("common-java:DuplicatedBlocks")
public class EffectiveCapability implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Long id;

    @Column(name = "data_record_time")
    private ZonedDateTime dataRecordTime;

    @Column(name = "result_value", precision = 21, scale = 2)
    private BigDecimal resultValue;

    @Column(name = "memo")
    private String memo;

    @ManyToOne(fetch = FetchType.LAZY)
    private UnitOfMeasure uom;

    @ManyToOne(fetch = FetchType.LAZY)
    @JsonIgnoreProperties(value = { "dashboardTopic", "owner", "otTagName" }, allowSetters = true)
    private DashboardSubTopic dashboardSubTopic;

    // jhipster-needle-entity-add-field - JHipster will add fields here

    public Long getId() {
        return this.id;
    }

    public EffectiveCapability id(Long id) {
        this.setId(id);
        return this;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public ZonedDateTime getDataRecordTime() {
        return this.dataRecordTime;
    }

    public EffectiveCapability dataRecordTime(ZonedDateTime dataRecordTime) {
        this.setDataRecordTime(dataRecordTime);
        return this;
    }

    public void setDataRecordTime(ZonedDateTime dataRecordTime) {
        this.dataRecordTime = dataRecordTime;
    }

    public BigDecimal getResultValue() {
        return this.resultValue;
    }

    public EffectiveCapability resultValue(BigDecimal resultValue) {
        this.setResultValue(resultValue);
        return this;
    }

    public void setResultValue(BigDecimal resultValue) {
        this.resultValue = resultValue;
    }

    public String getMemo() {
        return this.memo;
    }

    public EffectiveCapability memo(String memo) {
        this.setMemo(memo);
        return this;
    }

    public void setMemo(String memo) {
        this.memo = memo;
    }

    public UnitOfMeasure getUom() {
        return this.uom;
    }

    public void setUom(UnitOfMeasure unitOfMeasure) {
        this.uom = unitOfMeasure;
    }

    public EffectiveCapability uom(UnitOfMeasure unitOfMeasure) {
        this.setUom(unitOfMeasure);
        return this;
    }

    public DashboardSubTopic getDashboardSubTopic() {
        return this.dashboardSubTopic;
    }

    public void setDashboardSubTopic(DashboardSubTopic dashboardSubTopic) {
        this.dashboardSubTopic = dashboardSubTopic;
    }

    public EffectiveCapability dashboardSubTopic(DashboardSubTopic dashboardSubTopic) {
        this.setDashboardSubTopic(dashboardSubTopic);
        return this;
    }

    // jhipster-needle-entity-add-getters-setters - JHipster will add getters and setters here

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof EffectiveCapability)) {
            return false;
        }
        return getId() != null && getId().equals(((EffectiveCapability) o).getId());
    }

    @Override
    public int hashCode() {
        // see https://vladmihalcea.com/how-to-implement-equals-and-hashcode-using-the-jpa-entity-identifier/
        return getClass().hashCode();
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "EffectiveCapability{" +
            "id=" + getId() +
            ", dataRecordTime='" + getDataRecordTime() + "'" +
            ", resultValue=" + getResultValue() +
            ", memo='" + getMemo() + "'" +
            "}";
    }
}
