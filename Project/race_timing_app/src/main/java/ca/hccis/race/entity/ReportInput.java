package ca.hccis.race.entity;

import ca.hccis.race.jpa.entity.RaceEvent;

import java.util.ArrayList;
// TODO 2 DONE - Create the input view allowing the user to provide the required data for the report
// TODO 4 DONE - Create the view to display the report results to the user. Can use the input view to also show the output results
/**
 * Entity class to hold the attributes of the reports.
 * @author bjmaclean
 * @since 20261008
 */
public class ReportInput {
    private String name;
    private String startDate;

    private ArrayList<RaceEventTimesSummary> squashMatchScoreSummaries;
    private ArrayList<RaceEvent> squashMatches;

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getStartDate() {
        return startDate;
    }

    public void setStartDate(String startDate) {
        this.startDate = startDate;
    }

    public ArrayList<RaceEventTimesSummary> getRaceEventTimesSummaries() {
        return squashMatchScoreSummaries;
    }

    public void setRaceEventTimesSummaries(ArrayList<RaceEventTimesSummary> squashMatchScoreSummaries) {
        this.squashMatchScoreSummaries = squashMatchScoreSummaries;
    }

    public ArrayList<RaceEvent> getRaceEvents() {
        return squashMatches;
    }

    public void setRaceEvents(ArrayList<RaceEvent> squashMatches) {
        this.squashMatches = squashMatches;
    }
}