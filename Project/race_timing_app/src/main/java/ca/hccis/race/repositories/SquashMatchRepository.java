package ca.hccis.race.repositories;

import ca.hccis.race.entity.RaceEvent;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface SquashMatchRepository extends CrudRepository<RaceEvent, Integer> {
}