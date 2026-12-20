package com.ocmms.cmms.domain;

import jakarta.persistence.*;
import java.time.Instant;

@Entity
@Table(name = "maintenance_checklist_archive")
public class MaintenanceChecklistArchive {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "checklist_id", nullable = false)
    private MaintenanceChecklist checklist;

    @Column(name = "file_name", nullable = false, length = 255)
    private String fileName;

    @Column(name = "content_type", nullable = false, length = 50)
    private String contentType;

    @Lob
    @Basic(fetch = FetchType.LAZY)
    @Column(name = "content", nullable = false)
    private byte[] content;

    @Column(name = "uploaded_by", nullable = false, length = 50)
    private String uploadedBy;

    @Column(name = "uploaded_at", nullable = false)
    private Instant uploadedAt;

    public Long getId() {
        return id;
    }

    public MaintenanceChecklist getChecklist() {
        return checklist;
    }

    public void setChecklist(MaintenanceChecklist value) {
        checklist = value;
    }

    public String getFileName() {
        return fileName;
    }

    public void setFileName(String value) {
        fileName = value;
    }

    public String getContentType() {
        return contentType;
    }

    public void setContentType(String value) {
        contentType = value;
    }

    public byte[] getContent() {
        return content;
    }

    public void setContent(byte[] value) {
        content = value;
    }

    public String getUploadedBy() {
        return uploadedBy;
    }

    public void setUploadedBy(String value) {
        uploadedBy = value;
    }

    public Instant getUploadedAt() {
        return uploadedAt;
    }

    public void setUploadedAt(Instant value) {
        uploadedAt = value;
    }
}
