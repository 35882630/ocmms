package com.ocmms.cmms.domain;

import com.ocmms.cmms.domain.enumeration.MemberType;
import jakarta.persistence.*;
import java.io.Serial;
import java.io.Serializable;
import java.time.ZonedDateTime;
import org.hibernate.annotations.Cache;
import org.hibernate.annotations.CacheConcurrencyStrategy;

/**
 * A OrganizationMember.
 */
@Entity
@Table(name = "organization_member")
@Cache(usage = CacheConcurrencyStrategy.READ_WRITE)
@SuppressWarnings("common-java:DuplicatedBlocks")
public class OrganizationMember implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Long id;

    @Column(name = "department")
    private String department;

    @Column(name = "personnel_id")
    private String personnelId;

    @Column(name = "full_name")
    private String fullName;

    @Column(name = "phone")
    private String phone;

    @Column(name = "enrollment_date")
    private ZonedDateTime enrollmentDate;

    @Column(name = "resignation_date")
    private ZonedDateTime resignationDate;

    @Column(name = "memo")
    private String memo;

    @Enumerated(EnumType.STRING)
    @Column(name = "member_type")
    private MemberType memberType;

    @OneToOne(fetch = FetchType.LAZY)
    @JoinColumn(unique = true)
    private User user;

    @ManyToOne(fetch = FetchType.LAZY)
    private Organization organization;

    // jhipster-needle-entity-add-field - JHipster will add fields here

    public Long getId() {
        return this.id;
    }

    public OrganizationMember id(Long id) {
        this.setId(id);
        return this;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getDepartment() {
        return this.department;
    }

    public OrganizationMember department(String department) {
        this.setDepartment(department);
        return this;
    }

    public void setDepartment(String department) {
        this.department = department;
    }

    public String getPersonnelId() {
        return this.personnelId;
    }

    public OrganizationMember personnelId(String personnelId) {
        this.setPersonnelId(personnelId);
        return this;
    }

    public void setPersonnelId(String personnelId) {
        this.personnelId = personnelId;
    }

    public String getFullName() {
        return this.fullName;
    }

    public OrganizationMember fullName(String fullName) {
        this.setFullName(fullName);
        return this;
    }

    public void setFullName(String fullName) {
        this.fullName = fullName;
    }

    public String getPhone() {
        return this.phone;
    }

    public OrganizationMember phone(String phone) {
        this.setPhone(phone);
        return this;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public ZonedDateTime getEnrollmentDate() {
        return this.enrollmentDate;
    }

    public OrganizationMember enrollmentDate(ZonedDateTime enrollmentDate) {
        this.setEnrollmentDate(enrollmentDate);
        return this;
    }

    public void setEnrollmentDate(ZonedDateTime enrollmentDate) {
        this.enrollmentDate = enrollmentDate;
    }

    public ZonedDateTime getResignationDate() {
        return this.resignationDate;
    }

    public OrganizationMember resignationDate(ZonedDateTime resignationDate) {
        this.setResignationDate(resignationDate);
        return this;
    }

    public void setResignationDate(ZonedDateTime resignationDate) {
        this.resignationDate = resignationDate;
    }

    public String getMemo() {
        return this.memo;
    }

    public OrganizationMember memo(String memo) {
        this.setMemo(memo);
        return this;
    }

    public void setMemo(String memo) {
        this.memo = memo;
    }

    public MemberType getMemberType() {
        return this.memberType;
    }

    public OrganizationMember memberType(MemberType memberType) {
        this.setMemberType(memberType);
        return this;
    }

    public void setMemberType(MemberType memberType) {
        this.memberType = memberType;
    }

    public User getUser() {
        return this.user;
    }

    public void setUser(User user) {
        this.user = user;
    }

    public OrganizationMember user(User user) {
        this.setUser(user);
        return this;
    }

    public Organization getOrganization() {
        return this.organization;
    }

    public void setOrganization(Organization organization) {
        this.organization = organization;
    }

    public OrganizationMember organization(Organization organization) {
        this.setOrganization(organization);
        return this;
    }

    // jhipster-needle-entity-add-getters-setters - JHipster will add getters and setters here

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof OrganizationMember)) {
            return false;
        }
        return getId() != null && getId().equals(((OrganizationMember) o).getId());
    }

    @Override
    public int hashCode() {
        // see https://vladmihalcea.com/how-to-implement-equals-and-hashcode-using-the-jpa-entity-identifier/
        return getClass().hashCode();
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "OrganizationMember{" +
            "id=" + getId() +
            ", department='" + getDepartment() + "'" +
            ", personnelId='" + getPersonnelId() + "'" +
            ", fullName='" + getFullName() + "'" +
            ", phone='" + getPhone() + "'" +
            ", enrollmentDate='" + getEnrollmentDate() + "'" +
            ", resignationDate='" + getResignationDate() + "'" +
            ", memo='" + getMemo() + "'" +
            ", memberType='" + getMemberType() + "'" +
            "}";
    }
}
