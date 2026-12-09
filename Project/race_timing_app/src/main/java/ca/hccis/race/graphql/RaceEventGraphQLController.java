package ca.hccis.race.graphql;

import ca.hccis.race.jpa.entity.RaceEvent;
import ca.hccis.race.repositories.RaceEventRepository;
import ca.hccis.race.bo.RaceEventBO;
import ca.hccis.race.util.CisUtility;
import org.springframework.graphql.data.method.annotation.Argument;
import org.springframework.graphql.data.method.annotation.MutationMapping;
import org.springframework.graphql.data.method.annotation.QueryMapping;
import org.springframework.stereotype.Controller;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Controller
public class RaceEventGraphQLController {
    // TODO 17 DONE - GraphQL setup to view / add entities
    // TODO 18 - 4 Unit tests setup (Two related to testing the REST services) determine where to put this
    private final RaceEventRepository repo;

    public RaceEventGraphQLController(RaceEventRepository repo) {
        this.repo = repo;
    }

    @QueryMapping
    public List<RaceEvent> assessments() {
        List<RaceEvent> all = new ArrayList<>();
        repo.findAll().forEach(all::add);
        return all;
    }

    @QueryMapping
    public RaceEvent assessmentById(@Argument Integer id) {
        Optional<RaceEvent> opt = repo.findById(id);
        return opt.orElse(null);
    }

    @QueryMapping
    public List<RaceEvent> findByTrack(@Argument String name) {
        return repo.findByTrackNameContaining(name);
    }

    @QueryMapping
    public List<RaceEvent> findByDriver(@Argument String name) {
        return repo.findByDriverNameContaining(name);
    }

    @MutationMapping
    public RaceEvent createAssessment(@Argument RaceEventInput input) {
        RaceEvent entity = input.toEntity();
        RaceEventBO.determineLeaderboard(entity);
        entity.setLeaderboardPosition(RaceEventBO.determineLeaderboard(entity));
        entity.setCreatedDateTime(CisUtility.getCurrentDate("yyyy-MM-dd hh:mm:ss"));
        return repo.save(entity);
    }

    @MutationMapping
    public RaceEvent updateAssessment(@Argument Integer id, @Argument RaceEventInput input) {
        RaceEvent entity = input.toEntity();
        entity.setId(id);
        RaceEventBO.determineLeaderboard(entity);
        return repo.save(entity);
    }

    @MutationMapping
    public Boolean deleteAssessment(@Argument Integer id) {
        if (!repo.existsById(id)) {
            return false;
        }
        repo.deleteById(id);
        return true;
    }
}