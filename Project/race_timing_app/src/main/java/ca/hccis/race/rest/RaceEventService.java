package ca.hccis.race.rest;

import ca.hccis.race.bo.RaceEventBO;
import ca.hccis.race.jpa.entity.RaceEvent;
import ca.hccis.race.repositories.RaceEventRepository;
import com.google.gson.Gson;
import io.swagger.v3.oas.annotations.OpenAPIDefinition;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.info.Info;
import io.swagger.v3.oas.annotations.media.ExampleObject;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import jakarta.validation.ConstraintViolation;
import jakarta.validation.ConstraintViolationException;
import org.hibernate.validator.internal.engine.ConstraintViolationImpl;
import org.json.JSONObject;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.transaction.TransactionSystemException;
import org.springframework.web.bind.annotation.*;

//import jakarta.ws.rs.*;
//import jakarta.ws.rs.core.MediaType;
//import jakarta.ws.rs.core.Response;
import java.lang.module.ResolutionException;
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

    // @Operation gives a description of the service when using Swagger
    @Operation(summary = "Service to get all the race events")
    // Get - list all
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

    // @Operation gives a description of the service when using Swagger
    @Operation(summary = "Service to get race events by id")
    @ApiResponse(responseCode = "200")
    @ApiResponse(responseCode = "204")
    // Get - data from the table by id via the url path
    @GetMapping("/{id}")
    public ResponseEntity<RaceEvent> getById(@PathVariable Integer id) {

        Optional<RaceEvent> theRace = repo.findById(id);
        Gson gson = new Gson();
        if (theRace.isPresent()) {
            String raceJson = gson.toJson(theRace.get());
            System.out.println();
            System.out.println(raceJson);
            System.out.println();

            return repo.findById(id)
                    .map(ResponseEntity::ok)
                    .orElse(ResponseEntity.noContent().build());
        }
        return ResponseEntity.noContent().build();
    }

    // @Operation gives a description of the service when using Swagger
    @Operation(summary = "Service to delete race events by id")
    // Post - delete data from the table via the url path
    @ApiResponse(responseCode = "200")
    @ApiResponse(responseCode = "204")
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Integer id) {

        return repo.findById(id)
                .map(entity -> {
                    repo.delete(entity);
                    return ResponseEntity.ok().<Void>build();
                })
                .orElse(ResponseEntity.noContent().build());
    }

    // @Operation gives a description of the service when using Swagger
    @Operation(summary = "Service to add a race event")
    @ApiResponse(responseCode = "200")
    @ApiResponse(responseCode = "400")
    @ApiResponse(responseCode = "422")
    // Post - add data to the table via the request body
    @PostMapping
    public ResponseEntity<RaceEvent> create(
            @RequestBody RaceEvent obj) {

        obj.setLeaderboardPosition(RaceEventBO.determineLeaderboard(obj));

        if(obj.getId() != null && obj.getId().equals(0)){
            obj.setId(null);
        }

        try {
            repo.save(obj);
        } catch (Exception e) {

            // Get to the ConstraintViolationsException since that's
            // the root cause and is where the message template is
            if (e instanceof ConstraintViolationException cve) {
                // For each; only need first one for error message
                ArrayList<String> error = new ArrayList<>();
                cve.getConstraintViolations().forEach(cv -> {error.add(cv.getMessage());});

                // If invalid constraints, return error 422 - unprocessable content
                return ResponseEntity.unprocessableContent().build();
            }
            // If the error wasn't a constraint violation, just send a bad request
            return ResponseEntity.badRequest().build();
        }

        return ResponseEntity.ok(repo.save(obj));
    }

    // @Operation gives a description of the service when using Swagger
    @Operation(summary = "Service to update race events by id")
    @ApiResponse(responseCode = "200")
    @ApiResponse(responseCode = "400")
    @ApiResponse(responseCode = "422")
    // Put - update row in table via the request body, given by id via the url path
    @PutMapping("/{id}")
    public ResponseEntity<RaceEvent> update(
            @PathVariable Integer id,
            @RequestBody RaceEvent obj) {
        obj.setId(id);
        obj.setLeaderboardPosition(RaceEventBO.determineLeaderboard(obj));

        try {
            repo.save(obj);
        } catch (Exception e) {

            // Get to the ConstraintViolationsException since that's
            // the root cause and is where the message template is
            if (e.getCause().getCause() instanceof ConstraintViolationException cve) {
                // For each; only need first one for error message
                ArrayList<String> error = new ArrayList<>();
                cve.getConstraintViolations().forEach(cv -> {error.add(cv.getMessage());});

                // If invalid constraints, return error 422 - unprocessable content
                return ResponseEntity.unprocessableContent().build();
            }
            // If the error wasn't a constraint violation, just send a bad request
            return ResponseEntity.badRequest().build();
        }
        // If no errors, return ok
        return ResponseEntity.ok(repo.save(obj));
    }
}