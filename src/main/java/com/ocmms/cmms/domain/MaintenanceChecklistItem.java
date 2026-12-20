package com.ocmms.cmms.domain;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "maintenance_checklist_item")
public class MaintenanceChecklistItem {

    public enum RestorationStatus {
        PENDING,
        NOT_RESTORED,
        RESTORED,
    }

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "checklist_id", nullable = false)
    private MaintenanceChecklist checklist;

    @Column(name = "item_order", nullable = false)
    private int itemOrder;

    @Column(name = "control_point", length = 255)
    private String controlPoint;

    @Column(name = "original_state", length = 500)
    private String originalState;

    @Column(name = "action_taken", length = 500)
    private String actionTaken;

    @Column(name = "operator_name", length = 100)
    private String operatorName;

    @Enumerated(EnumType.STRING)
    @Column(name = "restoration_status", nullable = false, length = 20)
    private RestorationStatus restorationStatus = RestorationStatus.PENDING;

    @Column(name = "actual_state", length = 500)
    private String actualState;

    @Column(name = "checker_name", length = 100)
    private String checkerName;

    @Column(name = "checked_at")
    private LocalDateTime checkedAt;

    @Column(name = "remarks", length = 1000)
    private String remarks;

    public void setChecklist(MaintenanceChecklist checklist) {
        this.checklist = checklist;
    }

    public void setItemOrder(int itemOrder) {
        this.itemOrder = itemOrder;
    }

    public String getControlPoint() {
        return controlPoint;
    }

    public void setControlPoint(String value) {
        controlPoint = value;
    }

    public String getOriginalState() {
        return originalState;
    }

    public void setOriginalState(String value) {
        originalState = value;
    }

    public String getActionTaken() {
        return actionTaken;
    }

    public void setActionTaken(String value) {
        actionTaken = value;
    }

    public String getOperatorName() {
        return operatorName;
    }

    public void setOperatorName(String value) {
        operatorName = value;
    }

    public RestorationStatus getRestorationStatus() {
        return restorationStatus;
    }

    public void setRestorationStatus(RestorationStatus value) {
        restorationStatus = value;
    }

    public String getActualState() {
        return actualState;
    }

    public void setActualState(String value) {
        actualState = value;
    }

    public String getCheckerName() {
        return checkerName;
    }

    public void setCheckerName(String value) {
        checkerName = value;
    }

    public LocalDateTime getCheckedAt() {
        return checkedAt;
    }

    public void setCheckedAt(LocalDateTime value) {
        checkedAt = value;
    }

    public String getRemarks() {
        return remarks;
    }

    public void setRemarks(String value) {
        remarks = value;
    }
}
