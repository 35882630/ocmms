package com.ocmms.cmms.domain;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import jakarta.persistence.*;
import java.io.Serial;
import java.io.Serializable;
import org.hibernate.annotations.Cache;
import org.hibernate.annotations.CacheConcurrencyStrategy;

/**
 * A FunctionalLocation.
 */
@Entity
@Table(name = "functional_location")
@Cache(usage = CacheConcurrencyStrategy.READ_WRITE)
@SuppressWarnings("common-java:DuplicatedBlocks")
public class FunctionalLocation implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Long id;

    @Column(name = "root")
    private Boolean root;

    @Column(name = "tag")
    private String tag;

    @Column(name = "description")
    private String description;

    @Column(name = "memo")
    private String memo;

    @ManyToOne(fetch = FetchType.LAZY)
    private AbcIndicator abcIndicator;

    @ManyToOne(fetch = FetchType.LAZY)
    private Organization organization;

    @ManyToOne(fetch = FetchType.LAZY)
    @JsonIgnoreProperties(value = { "organization" }, allowSetters = true)
    private PlantSection plantSection;

    @ManyToOne(fetch = FetchType.LAZY)
    @JsonIgnoreProperties(value = { "organization" }, allowSetters = true)
    private PlantLocation plantLocation;

    @ManyToOne(fetch = FetchType.LAZY)
    @JsonIgnoreProperties(value = { "user", "organization" }, allowSetters = true)
    private OrganizationMember owner;

    @ManyToOne(fetch = FetchType.LAZY)
    @JsonIgnoreProperties(
        value = { "abcIndicator", "organization", "plantSection", "plantLocation", "owner", "parentLocation" },
        allowSetters = true
    )
    private FunctionalLocation parentLocation;

    // jhipster-needle-entity-add-field - JHipster will add fields here

    public Long getId() {
        return this.id;
    }

    public FunctionalLocation id(Long id) {
        this.setId(id);
        return this;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Boolean getRoot() {
        return this.root;
    }

    public FunctionalLocation root(Boolean root) {
        this.setRoot(root);
        return this;
    }

    public void setRoot(Boolean root) {
        this.root = root;
    }

    public String getTag() {
        return this.tag;
    }

    public FunctionalLocation tag(String tag) {
        this.setTag(tag);
        return this;
    }

    public void setTag(String tag) {
        this.tag = tag;
    }

    public String getDescription() {
        return this.description;
    }

    public FunctionalLocation description(String description) {
        this.setDescription(description);
        return this;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getMemo() {
        return this.memo;
    }

    public FunctionalLocation memo(String memo) {
        this.setMemo(memo);
        return this;
    }

    public void setMemo(String memo) {
        this.memo = memo;
    }

    public AbcIndicator getAbcIndicator() {
        return this.abcIndicator;
    }

    public void setAbcIndicator(AbcIndicator abcIndicator) {
        this.abcIndicator = abcIndicator;
    }

    public FunctionalLocation abcIndicator(AbcIndicator abcIndicator) {
        this.setAbcIndicator(abcIndicator);
        return this;
    }

    public Organization getOrganization() {
        return this.organization;
    }

    public void setOrganization(Organization organization) {
        this.organization = organization;
    }

    public FunctionalLocation organization(Organization organization) {
        this.setOrganization(organization);
        return this;
    }

    public PlantSection getPlantSection() {
        return this.plantSection;
    }

    public void setPlantSection(PlantSection plantSection) {
        this.plantSection = plantSection;
    }

    public FunctionalLocation plantSection(PlantSection plantSection) {
        this.setPlantSection(plantSection);
        return this;
    }

    public PlantLocation getPlantLocation() {
        return this.plantLocation;
    }

    public void setPlantLocation(PlantLocation plantLocation) {
        this.plantLocation = plantLocation;
    }

    public FunctionalLocation plantLocation(PlantLocation plantLocation) {
        this.setPlantLocation(plantLocation);
        return this;
    }

    public OrganizationMember getOwner() {
        return this.owner;
    }

    public void setOwner(OrganizationMember organizationMember) {
        this.owner = organizationMember;
    }

    public FunctionalLocation owner(OrganizationMember organizationMember) {
        this.setOwner(organizationMember);
        return this;
    }

    public FunctionalLocation getParentLocation() {
        return this.parentLocation;
    }

    public void setParentLocation(FunctionalLocation functionalLocation) {
        this.parentLocation = functionalLocation;
    }

    public FunctionalLocation parentLocation(FunctionalLocation functionalLocation) {
        this.setParentLocation(functionalLocation);
        return this;
    }

    // jhipster-needle-entity-add-getters-setters - JHipster will add getters and setters here

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof FunctionalLocation)) {
            return false;
        }
        return getId() != null && getId().equals(((FunctionalLocation) o).getId());
    }

    @Override
    public int hashCode() {
        // see https://vladmihalcea.com/how-to-implement-equals-and-hashcode-using-the-jpa-entity-identifier/
        return getClass().hashCode();
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "FunctionalLocation{" +
            "id=" + getId() +
            ", root='" + getRoot() + "'" +
            ", tag='" + getTag() + "'" +
            ", description='" + getDescription() + "'" +
            ", memo='" + getMemo() + "'" +
            "}";
    }
}
