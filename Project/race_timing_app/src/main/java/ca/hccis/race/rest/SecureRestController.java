package ca.hccis.race.rest;

import ca.hccis.race.jpa.entity.RaceEvent;
import ca.hccis.race.repositories.RaceEventRepository;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.oauth2.jwt.Jwt;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/apisecure/raceEventService/v1/raceEvents")
public class SecureRestController {
    private final RaceEventRepository repo;

    @Autowired
    public SecureRestController(RaceEventRepository repo) {
        this.repo = repo;
    }

    // @Operation gives a description of the service when using Swagger
    @Operation(summary = "Service to get all the race events")
    @ApiResponse(responseCode = "401")
    // Get - list all
    @GetMapping
    @PreAuthorize("@securityHelper.hasAllowedEmail(authentication.principal)")
    public ResponseEntity<List<RaceEvent>> getAll(@AuthenticationPrincipal Jwt jwt) {

        Iterable<RaceEvent> raceEventsIterable = repo.findAll();
        List<RaceEvent> raceEvents = new ArrayList<>();
        raceEventsIterable.forEach(raceEvents::add);

        if (raceEvents == null || raceEvents.isEmpty()) {
            return ResponseEntity.noContent().build();
        }

        return ResponseEntity.ok(raceEvents);
    }
}
