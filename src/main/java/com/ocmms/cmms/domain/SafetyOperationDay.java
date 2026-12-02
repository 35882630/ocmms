package com.ocmms.cmms.domain;

import com.ocmms.cmms.domain.enumeration.SafetyDayType;
import jakarta.persistence.*;
import java.io.Serial;
import java.io.Serializable;
import java.time.ZonedDateTime;
import org.hibernate.annotations.Cache;
import org.hibernate.annotations.CacheConcurrencyStrategy;

/**
 * A SafetyOperationDay.
 */
@Entity
@Table(name = "safety_operation_day")
@Cache(usage = CacheConcurrencyStrategy.READ_WRITE)
@SuppressWarnings("common-java:DuplicatedBlocks")
public class SafetyOperationDay implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Long id;

    @Enumerated(EnumType.STRING)
    @Column(name = "safety_day_type")
    private SafetyDayType safetyDayType;

    @Column(name = "start_day")
    private ZonedDateTime startDay;

    @Column(name = "days")
    private Integer days;

    @Column(name = "end_day")
    private ZonedDateTime endDay;

    @Column(name = "memo")
    private String memo;

    // jhipster-needle-entity-add-field - JHipster will add fields here

    public Long getId() {
        return this.id;
    }

    public SafetyOperationDay id(Long id) {
        this.setId(id);
        return this;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public SafetyDayType getSafetyDayType() {
        return this.safetyDayType;
    }

    public SafetyOperationDay safetyDayType(SafetyDayType safetyDayType) {
        this.setSafetyDayType(safetyDayType);
        return this;
    }

    public void setSafetyDayType(SafetyDayType safetyDayType) {
        this.safetyDayType = safetyDayType;
    }

    public ZonedDateTime getStartDay() {
        return this.startDay;
    }

    public SafetyOperationDay startDay(ZonedDateTime startDay) {
        this.setStartDay(startDay);
        return this;
    }

    public void setStartDay(ZonedDateTime startDay) {
        this.startDay = startDay;
    }

    public Integer getDays() {
        return this.days;
    }

    public SafetyOperationDay days(Integer days) {
        this.setDays(days);
        return this;
    }

    public void setDays(Integer days) {
        this.days = days;
    }

    public ZonedDateTime getEndDay() {
        return this.endDay;
    }

    public SafetyOperationDay endDay(ZonedDateTime endDay) {
        this.setEndDay(endDay);
        return this;
    }

    public void setEndDay(ZonedDateTime endDay) {
        this.endDay = endDay;
    }

    public String getMemo() {
        return this.memo;
    }

    public SafetyOperationDay memo(String memo) {
        this.setMemo(memo);
        return this;
    }

    public void setMemo(String memo) {
        this.memo = memo;
    }

    // jhipster-needle-entity-add-getters-setters - JHipster will add getters and setters here

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof SafetyOperationDay)) {
            return false;
        }
        return getId() != null && getId().equals(((SafetyOperationDay) o).getId());
    }

    @Override
    public int hashCode() {
        // see https://vladmihalcea.com/how-to-implement-equals-and-hashcode-using-the-jpa-entity-identifier/
        return getClass().hashCode();
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "SafetyOperationDay{" +
            "id=" + getId() +
            ", safetyDayType='" + getSafetyDayType() + "'" +
            ", startDay='" + getStartDay() + "'" +
            ", days=" + getDays() +
            ", endDay='" + getEndDay() + "'" +
            ", memo='" + getMemo() + "'" +
            "}";
    }
}
