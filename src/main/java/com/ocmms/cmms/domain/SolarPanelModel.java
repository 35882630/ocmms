package com.ocmms.cmms.domain;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import java.io.Serial;
import java.io.Serializable;
import java.math.BigDecimal;
import java.time.Instant;
import org.hibernate.annotations.Cache;
import org.hibernate.annotations.CacheConcurrencyStrategy;
import org.springframework.data.domain.Persistable;

/**
 * A SolarPanelModel.
 */
@Entity
@Table(name = "solar_panel_model")
@Cache(usage = CacheConcurrencyStrategy.READ_WRITE)
@JsonIgnoreProperties(value = { "new" })
@SuppressWarnings("common-java:DuplicatedBlocks")
public class SolarPanelModel extends AbstractAuditingEntity<Long> implements Serializable, Persistable<Long> {

    @Serial
    private static final long serialVersionUID = 1L;

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Long id;

    @NotNull
    @Column(name = "model_code", nullable = false, unique = true)
    private String modelCode;

    @Column(name = "manufacturer")
    private String manufacturer;

    @NotNull
    @Column(name = "model", nullable = false)
    private String model;

    @NotNull
    @Column(name = "rated_power_w", precision = 21, scale = 2, nullable = false)
    private BigDecimal ratedPowerW;

    @Column(name = "module_efficiency_pct", precision = 21, scale = 2)
    private BigDecimal moduleEfficiencyPct;

    @Column(name = "open_circuit_voltage_v", precision = 21, scale = 2)
    private BigDecimal openCircuitVoltageV;

    @Column(name = "short_circuit_current_a", precision = 21, scale = 2)
    private BigDecimal shortCircuitCurrentA;

    @Column(name = "max_power_voltage_v", precision = 21, scale = 2)
    private BigDecimal maxPowerVoltageV;

    @Column(name = "max_power_current_a", precision = 21, scale = 2)
    private BigDecimal maxPowerCurrentA;

    @Column(name = "power_temperature_coefficient_pct_per_c", precision = 21, scale = 2)
    private BigDecimal powerTemperatureCoefficientPctPerC;

    @Column(name = "warranty_years")
    private Integer warrantyYears;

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

    // jhipster-needle-entity-add-field - JHipster will add fields here

    public Long getId() {
        return this.id;
    }

    public SolarPanelModel id(Long id) {
        this.setId(id);
        return this;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getModelCode() {
        return this.modelCode;
    }

    public SolarPanelModel modelCode(String modelCode) {
        this.setModelCode(modelCode);
        return this;
    }

    public void setModelCode(String modelCode) {
        this.modelCode = modelCode;
    }

    public String getManufacturer() {
        return this.manufacturer;
    }

    public SolarPanelModel manufacturer(String manufacturer) {
        this.setManufacturer(manufacturer);
        return this;
    }

    public void setManufacturer(String manufacturer) {
        this.manufacturer = manufacturer;
    }

    public String getModel() {
        return this.model;
    }

    public SolarPanelModel model(String model) {
        this.setModel(model);
        return this;
    }

    public void setModel(String model) {
        this.model = model;
    }

    public BigDecimal getRatedPowerW() {
        return this.ratedPowerW;
    }

    public SolarPanelModel ratedPowerW(BigDecimal ratedPowerW) {
        this.setRatedPowerW(ratedPowerW);
        return this;
    }

    public void setRatedPowerW(BigDecimal ratedPowerW) {
        this.ratedPowerW = ratedPowerW;
    }

    public BigDecimal getModuleEfficiencyPct() {
        return this.moduleEfficiencyPct;
    }

    public SolarPanelModel moduleEfficiencyPct(BigDecimal moduleEfficiencyPct) {
        this.setModuleEfficiencyPct(moduleEfficiencyPct);
        return this;
    }

    public void setModuleEfficiencyPct(BigDecimal moduleEfficiencyPct) {
        this.moduleEfficiencyPct = moduleEfficiencyPct;
    }

    public BigDecimal getOpenCircuitVoltageV() {
        return this.openCircuitVoltageV;
    }

    public SolarPanelModel openCircuitVoltageV(BigDecimal openCircuitVoltageV) {
        this.setOpenCircuitVoltageV(openCircuitVoltageV);
        return this;
    }

    public void setOpenCircuitVoltageV(BigDecimal openCircuitVoltageV) {
        this.openCircuitVoltageV = openCircuitVoltageV;
    }

    public BigDecimal getShortCircuitCurrentA() {
        return this.shortCircuitCurrentA;
    }

    public SolarPanelModel shortCircuitCurrentA(BigDecimal shortCircuitCurrentA) {
        this.setShortCircuitCurrentA(shortCircuitCurrentA);
        return this;
    }

    public void setShortCircuitCurrentA(BigDecimal shortCircuitCurrentA) {
        this.shortCircuitCurrentA = shortCircuitCurrentA;
    }

    public BigDecimal getMaxPowerVoltageV() {
        return this.maxPowerVoltageV;
    }

    public SolarPanelModel maxPowerVoltageV(BigDecimal maxPowerVoltageV) {
        this.setMaxPowerVoltageV(maxPowerVoltageV);
        return this;
    }

    public void setMaxPowerVoltageV(BigDecimal maxPowerVoltageV) {
        this.maxPowerVoltageV = maxPowerVoltageV;
    }

    public BigDecimal getMaxPowerCurrentA() {
        return this.maxPowerCurrentA;
    }

    public SolarPanelModel maxPowerCurrentA(BigDecimal maxPowerCurrentA) {
        this.setMaxPowerCurrentA(maxPowerCurrentA);
        return this;
    }

    public void setMaxPowerCurrentA(BigDecimal maxPowerCurrentA) {
        this.maxPowerCurrentA = maxPowerCurrentA;
    }

    public BigDecimal getPowerTemperatureCoefficientPctPerC() {
        return this.powerTemperatureCoefficientPctPerC;
    }

    public SolarPanelModel powerTemperatureCoefficientPctPerC(BigDecimal powerTemperatureCoefficientPctPerC) {
        this.setPowerTemperatureCoefficientPctPerC(powerTemperatureCoefficientPctPerC);
        return this;
    }

    public void setPowerTemperatureCoefficientPctPerC(BigDecimal powerTemperatureCoefficientPctPerC) {
        this.powerTemperatureCoefficientPctPerC = powerTemperatureCoefficientPctPerC;
    }

    public Integer getWarrantyYears() {
        return this.warrantyYears;
    }

    public SolarPanelModel warrantyYears(Integer warrantyYears) {
        this.setWarrantyYears(warrantyYears);
        return this;
    }

    public void setWarrantyYears(Integer warrantyYears) {
        this.warrantyYears = warrantyYears;
    }

    public String getCreatedBy() {
        return this.createdBy;
    }

    public SolarPanelModel createdBy(String createdBy) {
        this.setCreatedBy(createdBy);
        return this;
    }

    public void setCreatedBy(String createdBy) {
        this.createdBy = createdBy;
    }

    public Instant getCreatedDate() {
        return this.createdDate;
    }

    public SolarPanelModel createdDate(Instant createdDate) {
        this.setCreatedDate(createdDate);
        return this;
    }

    public void setCreatedDate(Instant createdDate) {
        this.createdDate = createdDate;
    }

    public String getLastModifiedBy() {
        return this.lastModifiedBy;
    }

    public SolarPanelModel lastModifiedBy(String lastModifiedBy) {
        this.setLastModifiedBy(lastModifiedBy);
        return this;
    }

    public void setLastModifiedBy(String lastModifiedBy) {
        this.lastModifiedBy = lastModifiedBy;
    }

    public Instant getLastModifiedDate() {
        return this.lastModifiedDate;
    }

    public SolarPanelModel lastModifiedDate(Instant lastModifiedDate) {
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

    public SolarPanelModel setIsPersisted() {
        this.isPersisted = true;
        return this;
    }

    // jhipster-needle-entity-add-getters-setters - JHipster will add getters and setters here

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof SolarPanelModel)) {
            return false;
        }
        return getId() != null && getId().equals(((SolarPanelModel) o).getId());
    }

    @Override
    public int hashCode() {
        // see https://vladmihalcea.com/how-to-implement-equals-and-hashcode-using-the-jpa-entity-identifier/
        return getClass().hashCode();
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "SolarPanelModel{" +
            "id=" + getId() +
            ", modelCode='" + getModelCode() + "'" +
            ", manufacturer='" + getManufacturer() + "'" +
            ", model='" + getModel() + "'" +
            ", ratedPowerW=" + getRatedPowerW() +
            ", moduleEfficiencyPct=" + getModuleEfficiencyPct() +
            ", openCircuitVoltageV=" + getOpenCircuitVoltageV() +
            ", shortCircuitCurrentA=" + getShortCircuitCurrentA() +
            ", maxPowerVoltageV=" + getMaxPowerVoltageV() +
            ", maxPowerCurrentA=" + getMaxPowerCurrentA() +
            ", powerTemperatureCoefficientPctPerC=" + getPowerTemperatureCoefficientPctPerC() +
            ", warrantyYears=" + getWarrantyYears() +
            ", createdBy='" + getCreatedBy() + "'" +
            ", createdDate='" + getCreatedDate() + "'" +
            ", lastModifiedBy='" + getLastModifiedBy() + "'" +
            ", lastModifiedDate='" + getLastModifiedDate() + "'" +
            "}";
    }
}
