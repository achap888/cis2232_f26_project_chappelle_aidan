package ca.hccis.race.rest;

import ca.hccis.race.jpa.entity.RaceEvent;
import ca.hccis.race.repositories.RaceEventRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.ArgumentCaptor;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ResponseStatus;

import java.util.Optional;
import java.util.OptionalInt;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.*;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class RaceEventServiceTest {

    @Mock
    private RaceEventRepository repo;

    @InjectMocks
    private RaceEventService service;

    @Test
    void create_calculatesLeaderboardPositionAndReturnsSavedAssessment() {
        RaceEvent input = new RaceEvent();
        input.setRaceDate("2026-12-12");
        input.setCreatedDateTime("2025-06-17 12:00:00");
        input.setTrackName("Brands Hatch");
        input.setRaceDate("2025-12-12");
        input.setLeaderboardPosition(1);
        input.setRaceTotalLaps(5);
        input.setLapNumber(3);
        input.setDriverLapTime(120.5);
        input.setDriverName("John Smith");

        when(repo.save(any(RaceEvent.class))).thenAnswer(invocation -> {
            RaceEvent saved = invocation.getArgument(0);
            saved.setId(1);
            saved.setRaceDate("2026-12-12");
            saved.setCreatedDateTime("2025-06-17 12:00:00");
            saved.setTrackName("Brands Hatch");
            saved.setRaceDate("2025-12-12");
            saved.setLeaderboardPosition(1);
            saved.setRaceTotalLaps(5);
            saved.setLapNumber(3);
            saved.setDriverLapTime(120.5);
            saved.setDriverName("John Smith");
            return saved;
        });

        ResponseEntity<RaceEvent> response = service.create(input);

        assertEquals(HttpStatus.OK, response.getStatusCode());
        assertNotNull(response.getBody());
        assertEquals(1, response.getBody().getId());
        assertEquals(1, response.getBody().getLeaderboardPosition());
        assertEquals("John Smith", response.getBody().getDriverName());
        ArgumentCaptor<RaceEvent> captor =
                ArgumentCaptor.forClass(RaceEvent.class);
        verify(repo).save(captor.capture());
        assertEquals(1, captor.getValue().getLeaderboardPosition());
    }

    @Test
    void delete() {
        RaceEvent input = new RaceEvent();
        input.setId(1);

        when(repo.findById(any())
                .map(entity -> {
                    repo.delete(entity);
                    return ResponseEntity.ok().<Void>build();
                })
                .orElse(ResponseEntity.noContent().build())).thenAnswer(invocation -> {
            return invocation.<RaceEvent>getArgument(0);
        });

        ResponseEntity<Void> response = repo.findById(any())
                .map(entity -> {
                    repo.delete(entity);
                    return ResponseEntity.ok().<Void>build();
                })
                .orElse(ResponseEntity.noContent().build());

        assertEquals(HttpStatus.OK, response.getStatusCode());
        assertNull(response.getBody());
        ArgumentCaptor<RaceEvent> captor =
                ArgumentCaptor.forClass(RaceEvent.class);
        verify(repo).delete(captor.capture());
        assertNull(captor.getValue().getId());
    }
}