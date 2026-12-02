package ca.hccis.race.repositories;

import ca.hccis.race.jpa.entity.RaceEvent;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface RaceEventRepository extends CrudRepository<RaceEvent, Integer> {
}