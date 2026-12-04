package ca.hccis.race.rest;

import ca.hccis.race.bo.RaceEventBO;
import ca.hccis.race.jpa.entity.RaceEvent;
import ca.hccis.race.repositories.RaceEventRepository;
import com.google.gson.Gson;
import io.swagger.v3.oas.annotations.OpenAPIDefinition;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.info.Info;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

//import jakarta.ws.rs.*;
//import jakarta.ws.rs.core.MediaType;
//import jakarta.ws.rs.core.Response;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

/**
 * Service class for accessing using REST.
 *
 * @author BJM
 * @since 20261110
 */
@RestController
@OpenAPIDefinition(info =
@Info(title = "Race Event Service", version = "1", description = "Services to work with race event data"))
@RequestMapping("/api/RaceEventService/v1/raceEvents")
public class RaceEventService {
    // TODO 16 DONE - Swagger setup and functional to test REST api in project
    private final RaceEventRepository repo;

    @Autowired
    public RaceEventService(RaceEventRepository repo) {
        this.repo = repo;
    }

    @Operation(summary = "Service to get all the race events")
    @GetMapping
    public ResponseEntity<List<RaceEvent>> getAll() {

        Iterable<RaceEvent> raceEventsIterable = repo.findAll();
        List<RaceEvent> raceEvents = new ArrayList<>();
        raceEventsIterable.forEach(raceEvents::add);

        if (raceEvents == null || raceEvents.isEmpty()) {
            return ResponseEntity.noContent().build();
        }

        return ResponseEntity.ok(raceEvents);
    }

    @GetMapping("/{id}")
    public ResponseEntity<RaceEvent> getById(@PathVariable Integer id) {

        Optional<RaceEvent> theRace = repo.findById(id);
        Gson gson = new Gson();
        String raceJson = gson.toJson(theRace.get());
        System.out.println();
        System.out.println(raceJson);
        System.out.println();

        return repo.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.noContent().build());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Integer id) {

        return repo.findById(id)
                .map(entity -> {
                    repo.delete(entity);
                    return ResponseEntity.ok().<Void>build();
                })
                .orElse(ResponseEntity.noContent().build());
    }

    @PostMapping
    public ResponseEntity<RaceEvent> create(
            @RequestBody RaceEvent obj) {

        obj.setLeaderboardPosition(RaceEventBO.determineLeaderboard(obj));

        if(obj.getId() != null && obj.getId().equals(0)){
            obj.setId(null);
        }

        RaceEvent saved = repo.save(obj);

        return ResponseEntity.ok(saved);
    }

    @PutMapping("/{id}")
    public ResponseEntity<RaceEvent> update(
            @PathVariable Integer id,
            @RequestBody RaceEvent obj) {

        obj.setId(id);
        obj.setLeaderboardPosition(RaceEventBO.determineLeaderboard(obj));
        return ResponseEntity.ok(repo.save(obj));
    }
}