package com.ocmms.cmms.service.dto;

import java.io.Serializable;
import java.time.Instant;
import java.util.HashSet;
import java.util.Objects;
import java.util.Set;

/**
 * A DTO for the {@link com.ocmms.cmms.domain.MailTemplate} entity.
 */
@SuppressWarnings("common-java:DuplicatedBlocks")
public class MailTemplateDTO implements Serializable {

    private Long id;

    private String content;

    private String title;

    private String template;

    private String name;

    private String recepientAddress;

    private String copyAddress;

    private String createdBy;

    private Instant createdDate;

    private String lastModifiedBy;

    private Instant lastModifiedDate;

    private Set<ReportTemplateDTO> reportTemplates = new HashSet<>();

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getContent() {
        return content;
    }

    public void setContent(String content) {
        this.content = content;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getTemplate() {
        return template;
    }

    public void setTemplate(String template) {
        this.template = template;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getRecepientAddress() {
        return recepientAddress;
    }

    public void setRecepientAddress(String recepientAddress) {
        this.recepientAddress = recepientAddress;
    }

    public String getCopyAddress() {
        return copyAddress;
    }

    public void setCopyAddress(String copyAddress) {
        this.copyAddress = copyAddress;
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

    public Set<ReportTemplateDTO> getReportTemplates() {
        return reportTemplates;
    }

    public void setReportTemplates(Set<ReportTemplateDTO> reportTemplates) {
        this.reportTemplates = reportTemplates;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof MailTemplateDTO)) {
            return false;
        }

        MailTemplateDTO mailTemplateDTO = (MailTemplateDTO) o;
        if (this.id == null) {
            return false;
        }
        return Objects.equals(this.id, mailTemplateDTO.id);
    }

    @Override
    public int hashCode() {
        return Objects.hash(this.id);
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "MailTemplateDTO{" +
            "id=" + getId() +
            ", content='" + getContent() + "'" +
            ", title='" + getTitle() + "'" +
            ", template='" + getTemplate() + "'" +
            ", name='" + getName() + "'" +
            ", recepientAddress='" + getRecepientAddress() + "'" +
            ", copyAddress='" + getCopyAddress() + "'" +
            ", createdBy='" + getCreatedBy() + "'" +
            ", createdDate='" + getCreatedDate() + "'" +
            ", lastModifiedBy='" + getLastModifiedBy() + "'" +
            ", lastModifiedDate='" + getLastModifiedDate() + "'" +
            ", reportTemplates=" + getReportTemplates() +
            "}";
    }
}
