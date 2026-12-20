package com.ocmms.cmms.service.dto;

import java.io.Serializable;
import java.time.Instant;
import java.util.Objects;

/**
 * A DTO for the {@link com.ocmms.cmms.domain.ProductLabelTemplate} entity.
 */
@SuppressWarnings("common-java:DuplicatedBlocks")
public class ProductLabelTemplateDTO implements Serializable {

    private Long id;

    private String labelTextFirstLine;

    private String labelTextSecondLine;

    private String labelBarcodeText;

    private String labelDesc;

    private String code;

    private String memo;

    private String createdBy;

    private Instant createdDate;

    private String lastModifiedBy;

    private Instant lastModifiedDate;

    private OrganizationMemberDTO developedBy;

    private OrganizationMemberDTO approvedBy;

    private OrganizationDTO organization;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getLabelTextFirstLine() {
        return labelTextFirstLine;
    }

    public void setLabelTextFirstLine(String labelTextFirstLine) {
        this.labelTextFirstLine = labelTextFirstLine;
    }

    public String getLabelTextSecondLine() {
        return labelTextSecondLine;
    }

    public void setLabelTextSecondLine(String labelTextSecondLine) {
        this.labelTextSecondLine = labelTextSecondLine;
    }

    public String getLabelBarcodeText() {
        return labelBarcodeText;
    }

    public void setLabelBarcodeText(String labelBarcodeText) {
        this.labelBarcodeText = labelBarcodeText;
    }

    public String getLabelDesc() {
        return labelDesc;
    }

    public void setLabelDesc(String labelDesc) {
        this.labelDesc = labelDesc;
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public String getMemo() {
        return memo;
    }

    public void setMemo(String memo) {
        this.memo = memo;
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

    public OrganizationMemberDTO getDevelopedBy() {
        return developedBy;
    }

    public void setDevelopedBy(OrganizationMemberDTO developedBy) {
        this.developedBy = developedBy;
    }

    public OrganizationMemberDTO getApprovedBy() {
        return approvedBy;
    }

    public void setApprovedBy(OrganizationMemberDTO approvedBy) {
        this.approvedBy = approvedBy;
    }

    public OrganizationDTO getOrganization() {
        return organization;
    }

    public void setOrganization(OrganizationDTO organization) {
        this.organization = organization;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof ProductLabelTemplateDTO)) {
            return false;
        }

        ProductLabelTemplateDTO productLabelTemplateDTO = (ProductLabelTemplateDTO) o;
        if (this.id == null) {
            return false;
        }
        return Objects.equals(this.id, productLabelTemplateDTO.id);
    }

    @Override
    public int hashCode() {
        return Objects.hash(this.id);
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "ProductLabelTemplateDTO{" +
            "id=" + getId() +
            ", labelTextFirstLine='" + getLabelTextFirstLine() + "'" +
            ", labelTextSecondLine='" + getLabelTextSecondLine() + "'" +
            ", labelBarcodeText='" + getLabelBarcodeText() + "'" +
            ", labelDesc='" + getLabelDesc() + "'" +
            ", code='" + getCode() + "'" +
            ", memo='" + getMemo() + "'" +
            ", createdBy='" + getCreatedBy() + "'" +
            ", createdDate='" + getCreatedDate() + "'" +
            ", lastModifiedBy='" + getLastModifiedBy() + "'" +
            ", lastModifiedDate='" + getLastModifiedDate() + "'" +
            ", developedBy=" + getDevelopedBy() +
            ", approvedBy=" + getApprovedBy() +
            ", organization=" + getOrganization() +
            "}";
    }
}
