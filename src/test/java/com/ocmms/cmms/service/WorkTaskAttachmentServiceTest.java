package com.ocmms.cmms.service;

import static org.assertj.core.api.Assertions.*;
import static org.mockito.Mockito.*;

import com.ocmms.cmms.domain.WorkTask;
import com.ocmms.cmms.domain.WorkTaskAttachment;
import com.ocmms.cmms.repository.WorkTaskAttachmentRepository;
import com.ocmms.cmms.repository.WorkTaskRepository;
import java.nio.charset.StandardCharsets;
import java.util.Optional;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.Test;
import org.mockito.ArgumentCaptor;
import org.springframework.mock.web.MockMultipartFile;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.test.util.ReflectionTestUtils;
import org.springframework.web.server.ResponseStatusException;

class WorkTaskAttachmentServiceTest {

    private final WorkTaskAttachmentRepository attachments = mock(WorkTaskAttachmentRepository.class);
    private final WorkTaskRepository workTasks = mock(WorkTaskRepository.class);
    private final WorkTaskAttachmentService service = new WorkTaskAttachmentService(attachments, workTasks);

    WorkTaskAttachmentServiceTest() {
        when(workTasks.findById(7L)).thenReturn(Optional.of(new WorkTask().id(7L)));
        SecurityContextHolder.getContext().setAuthentication(new UsernamePasswordAuthenticationToken("operator", "ignored"));
    }

    @AfterEach
    void clearAuthentication() {
        SecurityContextHolder.clearContext();
    }

    @Test
    void storesDescriptionFileAndAuthenticatedUploader() throws Exception {
        MockMultipartFile file = new MockMultipartFile("file", "C:\\fakepath\\scan.pdf", "text/plain", "%PDF-1.4".getBytes());
        when(attachments.saveAndFlush(any())).thenAnswer(invocation -> {
            WorkTaskAttachment value = invocation.getArgument(0);
            ReflectionTestUtils.setField(value, "id", 12L);
            return value;
        });

        var result = service.upload(7L, "  pump inspection  ", file);
        assertThat(result.id()).isEqualTo(12);
        assertThat(result.fileName()).isEqualTo("scan.pdf");
        assertThat(result.contentType()).isEqualTo("application/pdf");
        assertThat(result.description()).isEqualTo("pump inspection");
        assertThat(result.uploadedBy()).isEqualTo("operator");
        assertThat(result.uploadedAt()).isNotNull();
        ArgumentCaptor<WorkTaskAttachment> saved = ArgumentCaptor.forClass(WorkTaskAttachment.class);
        verify(attachments).saveAndFlush(saved.capture());
        assertThat(saved.getValue().getContent()).isEqualTo("%PDF-1.4".getBytes(StandardCharsets.UTF_8));
        assertThat(saved.getValue().getWorkTask().getId()).isEqualTo(7L);
    }

    @Test
    void rejectsInvalidDescriptionFileAndMissingTask() {
        MockMultipartFile pdf = new MockMultipartFile("file", "scan.pdf", "application/pdf", "%PDF-1.4".getBytes());
        assertThatThrownBy(() -> service.upload(7L, "  ", pdf)).isInstanceOf(ResponseStatusException.class);
        assertThatThrownBy(() -> service.upload(7L, "a".repeat(501), pdf)).isInstanceOf(ResponseStatusException.class);
        assertThatThrownBy(() -> service.upload(8L, "valid", pdf)).isInstanceOf(ResponseStatusException.class);
        assertThatThrownBy(() ->
            service.upload(7L, "valid", new MockMultipartFile("file", "fake.pdf", "application/pdf", "invalid".getBytes()))
        ).isInstanceOf(ResponseStatusException.class);
        assertThatThrownBy(() ->
            service.upload(7L, "valid", new MockMultipartFile("file", "big.pdf", "application/pdf", new byte[5 * 1024 * 1024 + 1]))
        ).isInstanceOf(ResponseStatusException.class);
        verify(attachments, never()).saveAndFlush(any());
    }

    @Test
    void acceptsSupportedTypesAndTheFiveMiBLimit() throws Exception {
        byte[] pdf = new byte[5 * 1024 * 1024];
        System.arraycopy("%PDF-".getBytes(StandardCharsets.UTF_8), 0, pdf, 0, 5);
        assertThat(ValidatedUpload.from(new MockMultipartFile("file", "scan.pdf", "application/pdf", pdf)).content()).hasSize(pdf.length);
        assertThat(
            ValidatedUpload.from(
                new MockMultipartFile("file", "photo.jpg", "image/jpeg", new byte[] { (byte) 0xff, (byte) 0xd8, (byte) 0xff })
            ).contentType()
        ).isEqualTo("image/jpeg");
        assertThat(
            ValidatedUpload.from(
                new MockMultipartFile("file", "image.png", "image/png", new byte[] {
                    (byte) 0x89,
                    0x50,
                    0x4e,
                    0x47,
                    0x0d,
                    0x0a,
                    0x1a,
                    0x0a,
                })
            ).contentType()
        ).isEqualTo("image/png");
        assertThatThrownBy(() ->
            ValidatedUpload.from(new MockMultipartFile("file", "empty.pdf", "application/pdf", new byte[0]))
        ).isInstanceOf(ResponseStatusException.class);
    }

    @Test
    void downloadMustBelongToRequestedWorkTask() {
        WorkTaskAttachment attachment = new WorkTaskAttachment();
        attachment.setFileName("scan.pdf");
        attachment.setContentType("application/pdf");
        attachment.setContent(new byte[] { 1, 2, 3 });
        when(attachments.findByIdAndWorkTaskId(12L, 7L)).thenReturn(Optional.of(attachment));
        assertThat(service.download(7L, 12L).content()).containsExactly(1, 2, 3);
        assertThatThrownBy(() -> service.download(8L, 12L)).isInstanceOf(ResponseStatusException.class);
    }
}
