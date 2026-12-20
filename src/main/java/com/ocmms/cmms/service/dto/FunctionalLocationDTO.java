package com.ocmms.cmms.service.dto;

import java.io.Serializable;
import java.time.Instant;
import java.util.HashSet;
import java.util.Objects;
import java.util.Set;

/**
 * A DTO for the {@link com.ocmms.cmms.domain.FunctionalLocation} entity.
 */
@SuppressWarnings("common-java:DuplicatedBlocks")
public class FunctionalLocationDTO implements Serializable {

    private Long id;

    private Boolean root;

    private String tag;

    private String description;

    private String memo;

    private String createdBy;

    private Instant createdDate;

    private String lastModifiedBy;

    private Instant lastModifiedDate;

    private AbcIndicatorDTO abcIndicator;

    private OrganizationDTO organization;

    private PlantSectionDTO plantSection;

    private PlantLocationDTO plantLocation;

    private OrganizationMemberDTO owner;

    private FunctionalLocationDTO parentLocation;

    private Set<WorkTaskDTO> workTasks = new HashSet<>();

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Boolean getRoot() {
        return root;
    }

    public void setRoot(Boolean root) {
        this.root = root;
    }

    public String getTag() {
        return tag;
    }

    public void setTag(String tag) {
        this.tag = tag;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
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

    public AbcIndicatorDTO getAbcIndicator() {
        return abcIndicator;
    }

    public void setAbcIndicator(AbcIndicatorDTO abcIndicator) {
        this.abcIndicator = abcIndicator;
    }

    public OrganizationDTO getOrganization() {
        return organization;
    }

    public void setOrganization(OrganizationDTO organization) {
        this.organization = organization;
    }

    public PlantSectionDTO getPlantSection() {
        return plantSection;
    }

    public void setPlantSection(PlantSectionDTO plantSection) {
        this.plantSection = plantSection;
    }

    public PlantLocationDTO getPlantLocation() {
        return plantLocation;
    }

    public void setPlantLocation(PlantLocationDTO plantLocation) {
        this.plantLocation = plantLocation;
    }

    public OrganizationMemberDTO getOwner() {
        return owner;
    }

    public void setOwner(OrganizationMemberDTO owner) {
        this.owner = owner;
    }

    public FunctionalLocationDTO getParentLocation() {
        return parentLocation;
    }

    public void setParentLocation(FunctionalLocationDTO parentLocation) {
        this.parentLocation = parentLocation;
    }

    public Set<WorkTaskDTO> getWorkTasks() {
        return workTasks;
    }

    public void setWorkTasks(Set<WorkTaskDTO> workTasks) {
        this.workTasks = workTasks;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof FunctionalLocationDTO)) {
            return false;
        }

        FunctionalLocationDTO functionalLocationDTO = (FunctionalLocationDTO) o;
        if (this.id == null) {
            return false;
        }
        return Objects.equals(this.id, functionalLocationDTO.id);
    }

    @Override
    public int hashCode() {
        return Objects.hash(this.id);
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "FunctionalLocationDTO{" +
            "id=" + getId() +
            ", root='" + getRoot() + "'" +
            ", tag='" + getTag() + "'" +
            ", description='" + getDescription() + "'" +
            ", memo='" + getMemo() + "'" +
            ", createdBy='" + getCreatedBy() + "'" +
            ", createdDate='" + getCreatedDate() + "'" +
            ", lastModifiedBy='" + getLastModifiedBy() + "'" +
            ", lastModifiedDate='" + getLastModifiedDate() + "'" +
            ", abcIndicator=" + getAbcIndicator() +
            ", organization=" + getOrganization() +
            ", plantSection=" + getPlantSection() +
            ", plantLocation=" + getPlantLocation() +
            ", owner=" + getOwner() +
            ", parentLocation=" + getParentLocation() +
            ", workTasks=" + getWorkTasks() +
            "}";
    }
}
