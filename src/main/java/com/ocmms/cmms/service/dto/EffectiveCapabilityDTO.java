package com.ocmms.cmms.service.dto;

import java.io.Serializable;
import java.math.BigDecimal;
import java.time.ZonedDateTime;
import java.util.Objects;

/**
 * A DTO for the {@link com.ocmms.cmms.domain.EffectiveCapability} entity.
 */
@SuppressWarnings("common-java:DuplicatedBlocks")
public class EffectiveCapabilityDTO implements Serializable {

    private Long id;

    private ZonedDateTime dataRecordTime;

    private BigDecimal resultValue;

    private String memo;

    private UnitOfMeasureDTO uom;

    private DashboardSubTopicDTO dashboardSubTopic;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public ZonedDateTime getDataRecordTime() {
        return dataRecordTime;
    }

    public void setDataRecordTime(ZonedDateTime dataRecordTime) {
        this.dataRecordTime = dataRecordTime;
    }

    public BigDecimal getResultValue() {
        return resultValue;
    }

    public void setResultValue(BigDecimal resultValue) {
        this.resultValue = resultValue;
    }

    public String getMemo() {
        return memo;
    }

    public void setMemo(String memo) {
        this.memo = memo;
    }

    public UnitOfMeasureDTO getUom() {
        return uom;
    }

    public void setUom(UnitOfMeasureDTO uom) {
        this.uom = uom;
    }

    public DashboardSubTopicDTO getDashboardSubTopic() {
        return dashboardSubTopic;
    }

    public void setDashboardSubTopic(DashboardSubTopicDTO dashboardSubTopic) {
        this.dashboardSubTopic = dashboardSubTopic;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof EffectiveCapabilityDTO)) {
            return false;
        }

        EffectiveCapabilityDTO effectiveCapabilityDTO = (EffectiveCapabilityDTO) o;
        if (this.id == null) {
            return false;
        }
        return Objects.equals(this.id, effectiveCapabilityDTO.id);
    }

    @Override
    public int hashCode() {
        return Objects.hash(this.id);
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "EffectiveCapabilityDTO{" +
            "id=" + getId() +
            ", dataRecordTime='" + getDataRecordTime() + "'" +
            ", resultValue=" + getResultValue() +
            ", memo='" + getMemo() + "'" +
            ", uom=" + getUom() +
            ", dashboardSubTopic=" + getDashboardSubTopic() +
            "}";
    }
}
