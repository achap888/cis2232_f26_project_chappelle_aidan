package ca.hccis.race.bo;

import ca.hccis.race.entity.ReportInput;
import ca.hccis.race.entity.RaceEventTimesSummary;
import ca.hccis.race.jpa.entity.RaceEvent;

import java.util.ArrayList;

/**
 * Class to hold business logic needed for the report.
 *
 * @author BJM
 * @since 20261020
 */
public class ReportBO {
    public static void processPlayerScoreReport(ReportInput reportInput) {

        //Get all of the matches
        RaceEventBO raceEventBO = new RaceEventBO();
        ArrayList<RaceEvent> theList = raceEventBO.processSelectAllByName(reportInput.getName());

        //Process through the matches and get score summaries.
        ArrayList<RaceEventTimesSummary> raceEventTimesSummaries = new ArrayList<>();
        for (RaceEvent current : theList) {

            //filter out if match is before the start date
            if (reportInput.getStartDate() != null && !reportInput.getStartDate().isEmpty()) {
                if (current.getRaceDate().compareTo(reportInput.getStartDate()) < 0) {
                    System.out.println("Skipping race " + current.getRaceDate() + " because it is before the start date");
                    continue;
                }
            }

            //filter out if match is after the date
            if (reportInput.getStartDate() != null && !reportInput.getStartDate().isEmpty()) {
                if (current.getRaceDate().compareTo(reportInput.getStartDate()) > 0) {
                    System.out.println("Skipping match " + current.getRaceDate() + " because it is after the end date");
                    continue;
                }
            }

            RaceEventTimesSummary raceEventTimesSummary = new RaceEventTimesSummary(current);

            // Add up drivers' lap times and get average lap time
            double driverRaceTime = 0.0;
            double averageLapTime = 0.0;
            for (RaceEvent laps : theList) {
                if (!laps.getDriverName().equals(current.getDriverName())) {
                    continue;
                }
                if (!laps.getTrackName().equals(current.getTrackName())) {
                    continue;
                }
                driverRaceTime += laps.getDriverLapTime();
            }
            averageLapTime = (driverRaceTime / current.getRaceTotalLaps());

            // We are only viewing drivers' names once, not for each lap they raced
            if (current.getLapNumber() <= 1) {
                raceEventTimesSummary.setOpponentPlayerName(current.getDriverName());

                // Set our values to be viewed
                raceEventTimesSummary.setId(current.getId());
                raceEventTimesSummary.setDriverName(reportInput.getName());
                raceEventTimesSummary.setAverageLapTime(averageLapTime);
                raceEventTimesSummary.setTotalRaceTime(driverRaceTime);
                raceEventTimesSummaries.add(raceEventTimesSummary);
            }
        }
        reportInput.setRaceEventTimesSummaries(raceEventTimesSummaries);
    }
}