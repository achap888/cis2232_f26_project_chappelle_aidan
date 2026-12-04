/**
 * BO class for validating information from our RaceEvent class
 *
 * @author Aidan Chappelle
 * @since 2026-12-03
 */

/*
package ca.hccis.race.bo;

import ca.hccis.race.dao.RaceEventDAO;
import ca.hccis.race.jpa.entity.RaceEvent;

import java.util.ArrayList;

public class RaceEventValidationBO {

    public boolean validateLapNumberLessThanOrEqualToRaceTotalLaps(RaceEvent raceEvent) {
        return raceEvent.getLapNumber() > raceEvent.getRaceTotalLaps();
    }
    public boolean validateLapNumberDoesNotExist(RaceEvent raceEvent) {
        RaceEventDAO raceEventDAO = new RaceEventDAO();
        ArrayList<RaceEvent> raceEvents = new ArrayList<>(raceEventDAO.selectAllByTrackName(raceEvent.getTrackName()));

        // For each row in raceEvents that matches the given information
        for (RaceEvent race : raceEvents) {
            if (raceEvent.getLapNumber().equals((race.getLapNumber())) &&
                raceEvent.getDriverName().equals(race.getDriverName()) &&
                raceEvent.getTrackName().equals(race.getTrackName()) &&
                raceEvent.getRaceDate().equals(race.getRaceDate())) {
                System.out.println(race.getLapNumber() + " existing: " + raceEvent.getLapNumber());
                return true;
            }
        }

        return false;
    }
    public boolean validateLapNumberGreaterThanPrevLaps(RaceEvent raceEvent) {
        RaceEventDAO raceEventDAO = new RaceEventDAO();
        ArrayList<RaceEvent> raceEvents = new ArrayList<>(raceEventDAO.selectAllByTrackName(raceEvent.getTrackName()));

        // For each row in raceEvents that matches the given information
        int existingLap = 0;
        for (RaceEvent race : raceEvents) {
            if (raceEvent.getLapNumber() > (existingLap+1) &&
                raceEvent.getDriverName().equals(race.getDriverName()) &&
                raceEvent.getTrackName().equals(race.getTrackName()) &&
                raceEvent.getRaceDate().equals(race.getRaceDate())) {
                existingLap = race.getLapNumber();
                System.out.println(raceEvent.getLapNumber() + " existing: " + existingLap);
            }
        }
        return raceEvent.getLapNumber() > (existingLap+1);
    }

    public boolean validateRaceDateLessThanOrEqualToCreatedDate(RaceEvent raceEvent) {
        return Integer.parseInt(raceEvent.getRaceDate().replace("-", "")) > Integer.parseInt(raceEvent.getCreatedDateTime().toString().substring(0, 10).replace("-", ""));
    }
}
*/