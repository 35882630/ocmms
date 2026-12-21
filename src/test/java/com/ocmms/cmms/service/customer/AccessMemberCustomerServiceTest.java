package com.ocmms.cmms.service.customer;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import com.ocmms.cmms.service.AccessMemberQueryService;
import com.ocmms.cmms.service.AccessMemberService;
import com.ocmms.cmms.service.criteria.AccessMemberCriteria;
import com.ocmms.cmms.service.dto.AccessMemberDTO;
import com.ocmms.cmms.service.dto.DoorAccessEventDTO;
import java.time.Instant;
import java.time.ZoneOffset;
import java.time.ZonedDateTime;
import java.util.List;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.ArgumentCaptor;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.Pageable;

@ExtendWith(MockitoExtension.class)
class AccessMemberCustomerServiceTest {

    @Mock
    private AccessMemberQueryService accessMemberQueryService;

    @Mock
    private AccessMemberService accessMemberService;

    private AccessMemberCustomerService customerService;

    @BeforeEach
    void setUp() {
        customerService = new AccessMemberCustomerService(accessMemberQueryService, accessMemberService);
    }

    @Test
    void updatesExistingMemberWithLatestEventDetails() {
        AccessMemberDTO existing = new AccessMemberDTO();
        existing.setId(1L);
        existing.setPersonId("person-1");

        DoorAccessEventDTO event = event();
        when(accessMemberQueryService.findByCriteria(any(AccessMemberCriteria.class), any(Pageable.class))).thenReturn(
            new PageImpl<>(List.of(existing))
        );
        when(accessMemberService.update(any(AccessMemberDTO.class))).thenAnswer(invocation -> invocation.getArgument(0));

        AccessMemberDTO updated = customerService.updateAccessMemberStatus(event);

        assertThat(updated.getLastEventTime()).isEqualTo(event.getEventTime());
        assertThat(updated.getPersonName()).isEqualTo("Alice");
        assertThat(updated.getOrgIndexCode()).isEqualTo("org-1");
        ArgumentCaptor<Pageable> pageable = ArgumentCaptor.forClass(Pageable.class);
        verify(accessMemberQueryService).findByCriteria(any(AccessMemberCriteria.class), pageable.capture());
        assertThat(pageable.getValue().getSort().getOrderFor("lastEventTime").getDirection()).isEqualTo(
            org.springframework.data.domain.Sort.Direction.DESC
        );
    }

    @Test
    void recordsEventTimeWhenCreatingMember() {
        DoorAccessEventDTO event = event();
        when(accessMemberQueryService.findByCriteria(any(AccessMemberCriteria.class), any(Pageable.class))).thenReturn(
            new PageImpl<>(List.of())
        );
        when(accessMemberService.save(any(AccessMemberDTO.class))).thenAnswer(invocation -> invocation.getArgument(0));

        AccessMemberDTO created = customerService.updateAccessMemberStatus(event);

        assertThat(created.getPersonId()).isEqualTo(event.getPersonId());
        assertThat(created.getPersonName()).isEqualTo(event.getPersonName());
        assertThat(created.getLastEventTime()).isEqualTo(event.getEventTime());
    }

    private DoorAccessEventDTO event() {
        DoorAccessEventDTO event = new DoorAccessEventDTO();
        event.setPersonId("person-1");
        event.setPersonName("Alice");
        event.setOrgIndexCode("org-1");
        event.setOrgName("Organization 1");
        event.setInAndOutType("1");
        event.setEventTime(ZonedDateTime.ofInstant(Instant.parse("2026-12-21T00:00:00Z"), ZoneOffset.UTC));
        return event;
    }
}
