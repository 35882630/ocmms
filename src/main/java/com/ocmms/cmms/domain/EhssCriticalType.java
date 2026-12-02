package com.ocmms.cmms.domain;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import jakarta.persistence.*;
import java.io.Serial;
import java.io.Serializable;
import org.hibernate.annotations.Cache;
import org.hibernate.annotations.CacheConcurrencyStrategy;

/**
 * A EhssCriticalType.
 */
@Entity
@Table(name = "ehss_critical_type")
@Cache(usage = CacheConcurrencyStrategy.READ_WRITE)
@SuppressWarnings("common-java:DuplicatedBlocks")
public class EhssCriticalType implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Long id;

    @Column(name = "code")
    private String code;

    @Column(name = "root")
    private Boolean root;

    @Column(name = "description")
    private String description;

    @Column(name = "risk_matrix")
    private String riskMatrix;

    @Column(name = "memo")
    private String memo;

    @ManyToOne(fetch = FetchType.LAZY)
    @JsonIgnoreProperties(value = { "parentCriticalType" }, allowSetters = true)
    private EhssCriticalType parentCriticalType;

    // jhipster-needle-entity-add-field - JHipster will add fields here

    public Long getId() {
        return this.id;
    }

    public EhssCriticalType id(Long id) {
        this.setId(id);
        return this;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getCode() {
        return this.code;
    }

    public EhssCriticalType code(String code) {
        this.setCode(code);
        return this;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public Boolean getRoot() {
        return this.root;
    }

    public EhssCriticalType root(Boolean root) {
        this.setRoot(root);
        return this;
    }

    public void setRoot(Boolean root) {
        this.root = root;
    }

    public String getDescription() {
        return this.description;
    }

    public EhssCriticalType description(String description) {
        this.setDescription(description);
        return this;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getRiskMatrix() {
        return this.riskMatrix;
    }

    public EhssCriticalType riskMatrix(String riskMatrix) {
        this.setRiskMatrix(riskMatrix);
        return this;
    }

    public void setRiskMatrix(String riskMatrix) {
        this.riskMatrix = riskMatrix;
    }

    public String getMemo() {
        return this.memo;
    }

    public EhssCriticalType memo(String memo) {
        this.setMemo(memo);
        return this;
    }

    public void setMemo(String memo) {
        this.memo = memo;
    }

    public EhssCriticalType getParentCriticalType() {
        return this.parentCriticalType;
    }

    public void setParentCriticalType(EhssCriticalType ehssCriticalType) {
        this.parentCriticalType = ehssCriticalType;
    }

    public EhssCriticalType parentCriticalType(EhssCriticalType ehssCriticalType) {
        this.setParentCriticalType(ehssCriticalType);
        return this;
    }

    // jhipster-needle-entity-add-getters-setters - JHipster will add getters and setters here

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof EhssCriticalType)) {
            return false;
        }
        return getId() != null && getId().equals(((EhssCriticalType) o).getId());
    }

    @Override
    public int hashCode() {
        // see https://vladmihalcea.com/how-to-implement-equals-and-hashcode-using-the-jpa-entity-identifier/
        return getClass().hashCode();
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "EhssCriticalType{" +
            "id=" + getId() +
            ", code='" + getCode() + "'" +
            ", root='" + getRoot() + "'" +
            ", description='" + getDescription() + "'" +
            ", riskMatrix='" + getRiskMatrix() + "'" +
            ", memo='" + getMemo() + "'" +
            "}";
    }
}
