package ca.hccis.race.bo;

import ca.hccis.race.jpa.entity.RaceEvent;
import ca.hccis.race.dao.RaceEventDAO;
import ca.hccis.race.util.CisUtilityFile;

import java.util.ArrayList;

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

        ArrayList<RaceEvent> assessments = raceEventDAO.selectAllByTrackName(name);
        // TODO 5 DONE - See report requirement – Write the report results to be written to a file
//        //Also write the report to a file
        CisUtilityFile.writeReportToFile("raceTimesReport", assessments);

        return raceEvents;
    }

    public ArrayList<String> getAllPlayerNames(){
        RaceEventDAO raceEventDAO = new RaceEventDAO();
        return raceEventDAO.selectAllTracks();
    }

}