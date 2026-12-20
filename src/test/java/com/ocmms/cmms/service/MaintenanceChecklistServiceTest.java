package com.ocmms.cmms.service;

import static org.assertj.core.api.Assertions.*;
import static org.mockito.Mockito.*;

import com.ocmms.cmms.domain.MaintenanceChecklist;
import com.ocmms.cmms.domain.MaintenanceChecklistItem;
import com.ocmms.cmms.domain.MaintenanceChecklistItem.RestorationStatus;
import com.ocmms.cmms.repository.MaintenanceChecklistArchiveRepository;
import com.ocmms.cmms.repository.MaintenanceChecklistRepository;
import com.ocmms.cmms.service.MaintenanceChecklistService.Draft;
import com.ocmms.cmms.service.MaintenanceChecklistService.Item;
import jakarta.persistence.EntityManager;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.Test;
import org.springframework.mock.web.MockMultipartFile;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.test.util.ReflectionTestUtils;
import org.springframework.web.server.ResponseStatusException;

class MaintenanceChecklistServiceTest {

    private final MaintenanceChecklistRepository checklists = mock(MaintenanceChecklistRepository.class);
    private final MaintenanceChecklistArchiveRepository archives = mock(MaintenanceChecklistArchiveRepository.class);
    private final MaintenanceChecklistService service = new MaintenanceChecklistService(checklists, archives, mock(EntityManager.class));
    private final MaintenanceChecklist checklist = new MaintenanceChecklist();

    MaintenanceChecklistServiceTest() {
        ReflectionTestUtils.setField(checklist, "id", 1L);
        when(checklists.findLockedByExecutionId(7L)).thenReturn(Optional.of(checklist));
        when(archives.findByChecklistIdOrderById(1L)).thenReturn(List.of());
        SecurityContextHolder.getContext().setAuthentication(new UsernamePasswordAuthenticationToken("operator", "ignored"));
    }

    @AfterEach
    void clearAuthentication() {
        SecurityContextHolder.clearContext();
    }

    @Test
    void completionRequiresEveryItemToBeConfirmedAndAnArchive() {
        assertThatThrownBy(() -> service.complete(7L, 0)).isInstanceOf(ResponseStatusException.class);
        service.save(7L, new Draft(0, List.of(item(RestorationStatus.NOT_RESTORED))));
        assertThatThrownBy(() -> service.complete(7L, 1)).isInstanceOf(ResponseStatusException.class);
        service.save(7L, new Draft(1, List.of(item(RestorationStatus.RESTORED))));
        assertThatThrownBy(() -> service.complete(7L, 2)).isInstanceOf(ResponseStatusException.class);
        when(archives.existsByChecklistId(1L)).thenReturn(true);
        assertThat(service.complete(7L, 2).completedBy()).isEqualTo("operator");
        assertThatThrownBy(() -> service.save(7L, new Draft(3, List.of()))).isInstanceOf(ResponseStatusException.class);
    }

    @Test
    void incompleteConfirmationAndStaleDraftAreRejected() {
        service.save(
            7L,
            new Draft(0, List.of(new Item("V1", "open", "closed", "operator", RestorationStatus.RESTORED, "open", "", null, "")))
        );
        when(archives.existsByChecklistId(1L)).thenReturn(true);
        assertThatThrownBy(() -> service.complete(7L, 1)).isInstanceOf(ResponseStatusException.class);
        assertThatThrownBy(() -> service.save(7L, new Draft(0, List.of()))).isInstanceOf(ResponseStatusException.class);
    }

    @Test
    void archiveRejectsUnrecognizedOrEmptyContent() {
        MockMultipartFile file = new MockMultipartFile("file", "scan.pdf", "application/pdf", "not a pdf".getBytes());
        assertThatThrownBy(() -> service.upload(7L, file)).isInstanceOf(ResponseStatusException.class);
        verify(archives, never()).saveAndFlush(any());
    }

    private static Item item(RestorationStatus status) {
        return new Item("V1", "open", "closed", "operator", status, "open", "checker", LocalDateTime.of(2026, 12, 7, 12, 0), "");
    }
}
