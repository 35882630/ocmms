package com.ocmms.cmms.service.criteria;

import java.io.Serial;
import java.io.Serializable;
import java.util.Objects;
import java.util.Optional;
import org.springdoc.core.annotations.ParameterObject;
import tech.jhipster.service.Criteria;
import tech.jhipster.service.filter.*;

/**
 * Criteria class for the {@link com.ocmms.cmms.domain.MailTemplate} entity. This class is used
 * in {@link com.ocmms.cmms.web.rest.MailTemplateResource} to receive all the possible filtering options from
 * the Http GET request parameters.
 * For example the following could be a valid request:
 * {@code /mail-templates?id.greaterThan=5&attr1.contains=something&attr2.specified=false}
 * As Spring is unable to properly convert the types, unless specific {@link Filter} class are used, we need to use
 * fix type specific filters.
 */
@ParameterObject
@SuppressWarnings("common-java:DuplicatedBlocks")
public class MailTemplateCriteria implements Serializable, Criteria {

    @Serial
    private static final long serialVersionUID = 1L;

    private LongFilter id;

    private StringFilter content;

    private StringFilter title;

    private StringFilter template;

    private StringFilter name;

    private StringFilter recepientAddress;

    private StringFilter copyAddress;

    private LongFilter reportTemplateId;

    private Boolean distinct;

    public MailTemplateCriteria() {}

    public MailTemplateCriteria(MailTemplateCriteria other) {
        this.id = other.optionalId().map(LongFilter::copy).orElse(null);
        this.content = other.optionalContent().map(StringFilter::copy).orElse(null);
        this.title = other.optionalTitle().map(StringFilter::copy).orElse(null);
        this.template = other.optionalTemplate().map(StringFilter::copy).orElse(null);
        this.name = other.optionalName().map(StringFilter::copy).orElse(null);
        this.recepientAddress = other.optionalRecepientAddress().map(StringFilter::copy).orElse(null);
        this.copyAddress = other.optionalCopyAddress().map(StringFilter::copy).orElse(null);
        this.reportTemplateId = other.optionalReportTemplateId().map(LongFilter::copy).orElse(null);
        this.distinct = other.distinct;
    }

    @Override
    public MailTemplateCriteria copy() {
        return new MailTemplateCriteria(this);
    }

    public LongFilter getId() {
        return id;
    }

    public Optional<LongFilter> optionalId() {
        return Optional.ofNullable(id);
    }

    public LongFilter id() {
        if (id == null) {
            setId(new LongFilter());
        }
        return id;
    }

    public void setId(LongFilter id) {
        this.id = id;
    }

    public StringFilter getContent() {
        return content;
    }

    public Optional<StringFilter> optionalContent() {
        return Optional.ofNullable(content);
    }

    public StringFilter content() {
        if (content == null) {
            setContent(new StringFilter());
        }
        return content;
    }

    public void setContent(StringFilter content) {
        this.content = content;
    }

    public StringFilter getTitle() {
        return title;
    }

    public Optional<StringFilter> optionalTitle() {
        return Optional.ofNullable(title);
    }

    public StringFilter title() {
        if (title == null) {
            setTitle(new StringFilter());
        }
        return title;
    }

    public void setTitle(StringFilter title) {
        this.title = title;
    }

    public StringFilter getTemplate() {
        return template;
    }

    public Optional<StringFilter> optionalTemplate() {
        return Optional.ofNullable(template);
    }

    public StringFilter template() {
        if (template == null) {
            setTemplate(new StringFilter());
        }
        return template;
    }

    public void setTemplate(StringFilter template) {
        this.template = template;
    }

    public StringFilter getName() {
        return name;
    }

    public Optional<StringFilter> optionalName() {
        return Optional.ofNullable(name);
    }

    public StringFilter name() {
        if (name == null) {
            setName(new StringFilter());
        }
        return name;
    }

    public void setName(StringFilter name) {
        this.name = name;
    }

    public StringFilter getRecepientAddress() {
        return recepientAddress;
    }

    public Optional<StringFilter> optionalRecepientAddress() {
        return Optional.ofNullable(recepientAddress);
    }

    public StringFilter recepientAddress() {
        if (recepientAddress == null) {
            setRecepientAddress(new StringFilter());
        }
        return recepientAddress;
    }

    public void setRecepientAddress(StringFilter recepientAddress) {
        this.recepientAddress = recepientAddress;
    }

    public StringFilter getCopyAddress() {
        return copyAddress;
    }

    public Optional<StringFilter> optionalCopyAddress() {
        return Optional.ofNullable(copyAddress);
    }

    public StringFilter copyAddress() {
        if (copyAddress == null) {
            setCopyAddress(new StringFilter());
        }
        return copyAddress;
    }

    public void setCopyAddress(StringFilter copyAddress) {
        this.copyAddress = copyAddress;
    }

    public LongFilter getReportTemplateId() {
        return reportTemplateId;
    }

    public Optional<LongFilter> optionalReportTemplateId() {
        return Optional.ofNullable(reportTemplateId);
    }

    public LongFilter reportTemplateId() {
        if (reportTemplateId == null) {
            setReportTemplateId(new LongFilter());
        }
        return reportTemplateId;
    }

    public void setReportTemplateId(LongFilter reportTemplateId) {
        this.reportTemplateId = reportTemplateId;
    }

    public Boolean getDistinct() {
        return distinct;
    }

    public Optional<Boolean> optionalDistinct() {
        return Optional.ofNullable(distinct);
    }

    public Boolean distinct() {
        if (distinct == null) {
            setDistinct(true);
        }
        return distinct;
    }

    public void setDistinct(Boolean distinct) {
        this.distinct = distinct;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || getClass() != o.getClass()) {
            return false;
        }
        final MailTemplateCriteria that = (MailTemplateCriteria) o;
        return (
            Objects.equals(id, that.id) &&
            Objects.equals(content, that.content) &&
            Objects.equals(title, that.title) &&
            Objects.equals(template, that.template) &&
            Objects.equals(name, that.name) &&
            Objects.equals(recepientAddress, that.recepientAddress) &&
            Objects.equals(copyAddress, that.copyAddress) &&
            Objects.equals(reportTemplateId, that.reportTemplateId) &&
            Objects.equals(distinct, that.distinct)
        );
    }

    @Override
    public int hashCode() {
        return Objects.hash(id, content, title, template, name, recepientAddress, copyAddress, reportTemplateId, distinct);
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "MailTemplateCriteria{" +
            optionalId().map(f -> "id=" + f + ", ").orElse("") +
            optionalContent().map(f -> "content=" + f + ", ").orElse("") +
            optionalTitle().map(f -> "title=" + f + ", ").orElse("") +
            optionalTemplate().map(f -> "template=" + f + ", ").orElse("") +
            optionalName().map(f -> "name=" + f + ", ").orElse("") +
            optionalRecepientAddress().map(f -> "recepientAddress=" + f + ", ").orElse("") +
            optionalCopyAddress().map(f -> "copyAddress=" + f + ", ").orElse("") +
            optionalReportTemplateId().map(f -> "reportTemplateId=" + f + ", ").orElse("") +
            optionalDistinct().map(f -> "distinct=" + f + ", ").orElse("") +
        "}";
    }
}
