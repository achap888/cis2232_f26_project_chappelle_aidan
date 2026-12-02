package ca.hccis.race.entity;

import ca.hccis.race.jpa.entity.RaceEvent;

import java.util.ArrayList;
import java.util.List;

public class RaceEventDto {
    private List<RaceEvent> raceEvents;

    // default and parameterized constructor


    public RaceEventDto() {
        raceEvents = new ArrayList<RaceEvent>();
    }

    public List<RaceEvent> getSquashMatches() {
        return raceEvents;
    }

    public void setRaceEvents(List<RaceEvent> raceEvents) {
        this.raceEvents = raceEvents;
    }
}
