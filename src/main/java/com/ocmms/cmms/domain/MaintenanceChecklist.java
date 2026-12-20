package com.ocmms.cmms.domain;

import jakarta.persistence.*;
import java.io.Serial;
import java.time.Instant;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "maintenance_checklist")
public class MaintenanceChecklist extends AbstractAuditingEntity<Long> {

    @Serial
    private static final long serialVersionUID = 1L;

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @OneToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "execution_id", nullable = false, unique = true)
    private MaintenanceExecution execution;

    @Column(name = "completed_at")
    private Instant completedAt;

    @Column(name = "completed_by", length = 50)
    private String completedBy;

    @Column(name = "version", nullable = false)
    private long version;

    @OneToMany(mappedBy = "checklist", cascade = CascadeType.ALL, orphanRemoval = true)
    @OrderBy("itemOrder ASC")
    private List<MaintenanceChecklistItem> items = new ArrayList<>();

    public Long getId() {
        return id;
    }

    public MaintenanceExecution getExecution() {
        return execution;
    }

    public void setExecution(MaintenanceExecution execution) {
        this.execution = execution;
    }

    public Instant getCompletedAt() {
        return completedAt;
    }

    public void setCompletedAt(Instant completedAt) {
        this.completedAt = completedAt;
    }

    public String getCompletedBy() {
        return completedBy;
    }

    public void setCompletedBy(String completedBy) {
        this.completedBy = completedBy;
    }

    public long getVersion() {
        return version;
    }

    public void advanceVersion() {
        version++;
    }

    public List<MaintenanceChecklistItem> getItems() {
        return items;
    }
}
