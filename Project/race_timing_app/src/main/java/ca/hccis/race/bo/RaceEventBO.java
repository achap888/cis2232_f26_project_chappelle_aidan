package ca.hccis.race.bo;

import ca.hccis.race.jpa.entity.RaceEvent;
import ca.hccis.race.dao.RaceEventDAO;
import ca.hccis.race.util.CisUtilityFile;

import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;

/**
 * BO class for processing information based on the selected track names from our RaceEvent class, and write to file in C:\cis2232
 *
 * @author Aidan Chappelle
 * @since 2026-10-31
 */
public class RaceEventBO {
    
    /// @return our RaceEvents attribute for use by ReportController
    public ArrayList<RaceEvent> processSelectAllByName(String name) {

        //**********************************************************************
        // This could be done using the repository but there will be times when
        // jdbc will be useful.  For the reports, the requirements state that you
        // are to use jdbc to obtain the data for the report.
        //**********************************************************************

        RaceEventDAO raceEventDAO = new RaceEventDAO();
        ArrayList<RaceEvent> raceEvents = raceEventDAO.selectAllByTrackName(name);

        // TODO 5 DONE - See report requirement – Write the report results to be written to a file
//        //Also write the report to a file
        CisUtilityFile.writeReportToFile("raceTimesReport", raceEvents);

        return raceEvents;
    }

    public ArrayList<String> getAllPlayerNames(){
        RaceEventDAO raceEventDAO = new RaceEventDAO();
        return raceEventDAO.selectAllTracks();
    }

    // TODO 15 - Maybe add logic for handling unfinished races / without the full number of laps

    // TODO 14 DONE - Assessment calculation
    public static int determineLeaderboard(RaceEvent raceEvent) {
        RaceEventDAO raceEventDAO = new RaceEventDAO();

        // For each row in the table that matches the given track name
        ArrayList<RaceEvent> getByTrack = new ArrayList<>(raceEventDAO.selectAllByTrackName(raceEvent.getTrackName()));

        // For each row in the above list that further matches the given race date
        ArrayList<RaceEvent> getByDate = new ArrayList<>();
        for (RaceEvent race : getByTrack) {
            if (race.getRaceDate().equals(raceEvent.getRaceDate())) {
                getByDate.add(race);
            }
        }

        // For each row in the above list that further iterates through driver names
        ArrayList<RaceEvent> driverTotalTime = new ArrayList<>();
        double totalTime = 0;
        ArrayList<String> driverName = new ArrayList<>();
        for (RaceEvent race : getByDate) {
            if (!driverName.contains(race.getDriverName())) {
                driverName.add(race.getDriverName());
            }
        }
        for (String name : driverName) {
            for (RaceEvent race : getByDate) {
                if (race.getDriverName().equals(name)) {
                    totalTime += race.getDriverLapTime();
                    race.setDriverLapTime(totalTime);
                    if (race.getLapNumber().equals(race.getRaceTotalLaps())) {
                        driverTotalTime.add(race);
                    }
                    if (!driverTotalTime.contains(race)) {
                    } else {
                        driverTotalTime.get(driverTotalTime.indexOf(race)).setDriverLapTime(totalTime);
                    }
                } else {
                    totalTime = 0;
                }
            }
        }

        // Sort list of drivers' summed lap times from min to max
        driverTotalTime.sort(Comparator.comparing(RaceEvent::getDriverLapTime));

        // Set leaderboard positions accordingly
        int position = 0;
        for (RaceEvent race : driverTotalTime) {
            if (driverName.contains(race.getDriverName())) {
                race.setLeaderboardPosition(driverTotalTime.indexOf(race)+1);
                //For testing
//                System.out.println(driverTotalTime.indexOf(race)+1 + " " + race.getDriverName());
            }
            if (driverName.contains(raceEvent.getDriverName())) {
                position = driverTotalTime.indexOf(race)+1;
            }
        }

// used for testing
/*
        for (RaceEvent race : driverTotalTime) {
            System.out.println(
                    race.getTrackName() + "; "  +
                    race.getDriverName() + "; "  +
                    race.getDriverLapTime() + "; " +
                    race.getRaceDate()
            );
        }
        System.out.println("\n"+
                raceEvent.getTrackName() + "; "  +
                raceEvent.getDriverName() + "; "  +
                raceEvent.getDriverLapTime() + "; " +
                raceEvent.getRaceDate()
        );
 */
        return position;
    }
}