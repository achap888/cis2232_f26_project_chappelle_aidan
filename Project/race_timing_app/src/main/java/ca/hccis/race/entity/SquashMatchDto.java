package ca.hccis.race.entity;

import ca.hccis.race.entity.RaceEvent;

import java.util.ArrayList;
import java.util.List;

public class SquashMatchDto {
    private List<RaceEvent> raceEvents;

    // default and parameterized constructor


    public SquashMatchDto() {
        raceEvents = new ArrayList<RaceEvent>();
    }

    public SquashMatchDto(List<RaceEvent> raceEvents) {
        this.raceEvents = raceEvents;
    }

    public void addSquashMatch(RaceEvent raceEvent) {
        this.raceEvents.add(raceEvent);
    }

    public List<RaceEvent> getSquashMatches() {
        return raceEvents;
    }

    public void setRaceEvents(List<RaceEvent> raceEvents) {
        this.raceEvents = raceEvents;
    }
}
