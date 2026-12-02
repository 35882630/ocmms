package com.ocmms.cmms.domain;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import jakarta.persistence.*;
import java.io.Serial;
import java.io.Serializable;
import org.hibernate.annotations.Cache;
import org.hibernate.annotations.CacheConcurrencyStrategy;

/**
 * A ProductLabelTemplate.
 */
@Entity
@Table(name = "product_label_template")
@Cache(usage = CacheConcurrencyStrategy.READ_WRITE)
@SuppressWarnings("common-java:DuplicatedBlocks")
public class ProductLabelTemplate implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Long id;

    @Column(name = "label_text_first_line")
    private String labelTextFirstLine;

    @Column(name = "label_text_second_line")
    private String labelTextSecondLine;

    @Column(name = "label_barcode_text")
    private String labelBarcodeText;

    @Column(name = "label_desc")
    private String labelDesc;

    @Column(name = "code")
    private String code;

    @Column(name = "memo")
    private String memo;

    @ManyToOne(fetch = FetchType.LAZY)
    @JsonIgnoreProperties(value = { "user", "organization" }, allowSetters = true)
    private OrganizationMember developedBy;

    @ManyToOne(fetch = FetchType.LAZY)
    @JsonIgnoreProperties(value = { "user", "organization" }, allowSetters = true)
    private OrganizationMember approvedBy;

    @ManyToOne(fetch = FetchType.LAZY)
    private Organization organization;

    // jhipster-needle-entity-add-field - JHipster will add fields here

    public Long getId() {
        return this.id;
    }

    public ProductLabelTemplate id(Long id) {
        this.setId(id);
        return this;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getLabelTextFirstLine() {
        return this.labelTextFirstLine;
    }

    public ProductLabelTemplate labelTextFirstLine(String labelTextFirstLine) {
        this.setLabelTextFirstLine(labelTextFirstLine);
        return this;
    }

    public void setLabelTextFirstLine(String labelTextFirstLine) {
        this.labelTextFirstLine = labelTextFirstLine;
    }

    public String getLabelTextSecondLine() {
        return this.labelTextSecondLine;
    }

    public ProductLabelTemplate labelTextSecondLine(String labelTextSecondLine) {
        this.setLabelTextSecondLine(labelTextSecondLine);
        return this;
    }

    public void setLabelTextSecondLine(String labelTextSecondLine) {
        this.labelTextSecondLine = labelTextSecondLine;
    }

    public String getLabelBarcodeText() {
        return this.labelBarcodeText;
    }

    public ProductLabelTemplate labelBarcodeText(String labelBarcodeText) {
        this.setLabelBarcodeText(labelBarcodeText);
        return this;
    }

    public void setLabelBarcodeText(String labelBarcodeText) {
        this.labelBarcodeText = labelBarcodeText;
    }

    public String getLabelDesc() {
        return this.labelDesc;
    }

    public ProductLabelTemplate labelDesc(String labelDesc) {
        this.setLabelDesc(labelDesc);
        return this;
    }

    public void setLabelDesc(String labelDesc) {
        this.labelDesc = labelDesc;
    }

    public String getCode() {
        return this.code;
    }

    public ProductLabelTemplate code(String code) {
        this.setCode(code);
        return this;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public String getMemo() {
        return this.memo;
    }

    public ProductLabelTemplate memo(String memo) {
        this.setMemo(memo);
        return this;
    }

    public void setMemo(String memo) {
        this.memo = memo;
    }

    public OrganizationMember getDevelopedBy() {
        return this.developedBy;
    }

    public void setDevelopedBy(OrganizationMember organizationMember) {
        this.developedBy = organizationMember;
    }

    public ProductLabelTemplate developedBy(OrganizationMember organizationMember) {
        this.setDevelopedBy(organizationMember);
        return this;
    }

    public OrganizationMember getApprovedBy() {
        return this.approvedBy;
    }

    public void setApprovedBy(OrganizationMember organizationMember) {
        this.approvedBy = organizationMember;
    }

    public ProductLabelTemplate approvedBy(OrganizationMember organizationMember) {
        this.setApprovedBy(organizationMember);
        return this;
    }

    public Organization getOrganization() {
        return this.organization;
    }

    public void setOrganization(Organization organization) {
        this.organization = organization;
    }

    public ProductLabelTemplate organization(Organization organization) {
        this.setOrganization(organization);
        return this;
    }

    // jhipster-needle-entity-add-getters-setters - JHipster will add getters and setters here

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof ProductLabelTemplate)) {
            return false;
        }
        return getId() != null && getId().equals(((ProductLabelTemplate) o).getId());
    }

    @Override
    public int hashCode() {
        // see https://vladmihalcea.com/how-to-implement-equals-and-hashcode-using-the-jpa-entity-identifier/
        return getClass().hashCode();
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "ProductLabelTemplate{" +
            "id=" + getId() +
            ", labelTextFirstLine='" + getLabelTextFirstLine() + "'" +
            ", labelTextSecondLine='" + getLabelTextSecondLine() + "'" +
            ", labelBarcodeText='" + getLabelBarcodeText() + "'" +
            ", labelDesc='" + getLabelDesc() + "'" +
            ", code='" + getCode() + "'" +
            ", memo='" + getMemo() + "'" +
            "}";
    }
}
