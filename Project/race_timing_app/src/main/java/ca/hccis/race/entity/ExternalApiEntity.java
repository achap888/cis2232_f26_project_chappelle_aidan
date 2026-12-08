package ca.hccis.race.entity;

import java.util.List;

/**
 * Entity class to hold the attributes of the external api call.
 * @author bjmaclean
 * @since 20261120
 */
public class ExternalApiEntity {

    // Our main attributes
    private String input;
    private String sessionType;
    private String dateStart;
    private String dateEnd;
    private String circuitShortName;
    private String countryName;
    private String location;
    private String year;

    // Output
    private List<ExternalApiEntity> output;

    public String getInput() {
        return input;
    }

    public void setInput(String input) {
        this.input = input;
    }

    public String getSessionType() {
        return sessionType;
    }

    public void setSessionType(String sessionType) {
        this.sessionType = sessionType;
    }

    public String getDateStart() {
        return dateStart;
    }

    public void setDateStart(String dateStart) {
        this.dateStart = dateStart;
    }

    public String getDateEnd() {
        return dateEnd;
    }

    public void setDateEnd(String dateEnd) {
        this.dateEnd = dateEnd;
    }

    public String getCircuitShortName() {
        return circuitShortName;
    }

    public void setCircuitShortName(String circuitShortName) {
        this.circuitShortName = circuitShortName;
    }

    public String getCountryName() {
        return countryName;
    }

    public void setCountryName(String countryName) {
        this.countryName = countryName;
    }

    public String getLocation() {
        return location;
    }

    public void setLocation(String location) {
        this.location = location;
    }

    public String getYear() {
        return year;
    }

    public void setYear(String year) {
        this.year = year;
    }

    public List<ExternalApiEntity> getOutput() {
        return output;
    }

    public void setOutput(List<ExternalApiEntity> output) {
        this.output = output;
    }
}
