package ca.hccis.race.repositories;

import ca.hccis.race.jpa.entity.RaceEvent;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface RaceEventRepository extends CrudRepository<RaceEvent, Integer> {
    /**
     * Use Spring Data JPA functionality to find a list  containing the
     * string passed in as a paramter.
     *
     * @param name The name to find
     * @return The list of items
     * @since 20251030
     * @author BJM
     */
    //https://www.baeldung.com/spring-jpa-like-queries
    List<RaceEvent> findByTrackNameContaining(String name);
    List<RaceEvent> findByDriverNameContaining(String name);
    Iterable<RaceEvent> findByRaceDateContaining(String raceDate);
    Iterable<RaceEvent> findAllById(Integer id);
}