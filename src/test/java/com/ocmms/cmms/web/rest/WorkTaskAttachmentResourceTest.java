package com.ocmms.cmms.web.rest;

import static org.mockito.ArgumentMatchers.*;
import static org.mockito.Mockito.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

import com.ocmms.cmms.service.WorkTaskAttachmentService;
import com.ocmms.cmms.service.WorkTaskAttachmentService.Attachment;
import com.ocmms.cmms.service.WorkTaskAttachmentService.AttachmentContent;
import java.time.Instant;
import org.junit.jupiter.api.Test;
import org.springframework.mock.web.MockMultipartFile;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;

class WorkTaskAttachmentResourceTest {

    @Test
    void acceptsMultipartDescriptionAndDownloadsAsAnAttachment() throws Exception {
        var service = mock(WorkTaskAttachmentService.class);
        var mvc = MockMvcBuilders.standaloneSetup(new WorkTaskAttachmentResource(service)).build();
        var file = new MockMultipartFile("file", "scan.pdf", "application/pdf", "%PDF-1.4".getBytes());
        when(service.upload(eq(7L), eq("Inspection"), any())).thenReturn(
            new Attachment(12L, "scan.pdf", "Inspection", "application/pdf", "operator", Instant.parse("2026-12-10T12:00:00Z"))
        );
        mvc.perform(multipart("/api/work-tasks/7/attachments").file(file).param("description", "Inspection"))
            .andExpect(status().isOk())
            .andExpect(jsonPath("$.uploadedBy").value("operator"))
            .andExpect(jsonPath("$.description").value("Inspection"));
        verify(service).upload(eq(7L), eq("Inspection"), any());

        when(service.download(7L, 12L)).thenReturn(new AttachmentContent("scan.pdf", "application/pdf", "%PDF-1.4".getBytes()));
        mvc.perform(get("/api/work-tasks/7/attachments/12"))
            .andExpect(status().isOk())
            .andExpect(content().contentType("application/pdf"))
            .andExpect(header().string("X-Content-Type-Options", "nosniff"))
            .andExpect(header().string("Content-Disposition", org.hamcrest.Matchers.startsWith("attachment;")))
            .andExpect(content().bytes("%PDF-1.4".getBytes()));
    }
}
