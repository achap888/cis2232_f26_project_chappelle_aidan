package ca.hccis.race.graphql;

import ca.hccis.race.jpa.entity.RaceEvent;

public class RaceEventInput {
    public String raceDate;
    public String createdDateTime;
    public String trackName;
    public String driverName;
    public Double driverLapTime;
    public Integer lapNumber;
    public Integer raceTotalLaps;

    public RaceEvent toEntity() {
        RaceEvent e = new RaceEvent();
        e.setRaceDate(this.raceDate);
        e.setCreatedDateTime(this.createdDateTime);
        e.setTrackName(this.trackName);
        e.setDriverName(this.driverName);
        e.setDriverLapTime(this.driverLapTime);
        e.setLapNumber(this.lapNumber);
        e.setRaceTotalLaps(this.raceTotalLaps);
        // technicalScore will be computed in BO before save
        return e;
    }

    public String getRaceDate() {
        return raceDate;
    }

    public void setRaceDate(String raceDate) {
        this.raceDate = raceDate;
    }

    public String getCreatedDateTime() {
        return createdDateTime;
    }

    public void setCreatedDateTime(String createdDateTime) {
        this.createdDateTime = createdDateTime;
    }

    public String getTrackName() {
        return trackName;
    }

    public void setTrackName(String trackName) {
            this.trackName = trackName;
    }

    public String getDriverName() {
        return driverName;
    }

    public void setDriverName(String driverName) {
        this.driverName = driverName;
    }

    public Double getDriverLapTime() {
        return driverLapTime;
    }

    public void setDriverLapTime(Double driverLapTime) {
        this.driverLapTime = driverLapTime;
    }

    public Integer getLapNumber() {
        return lapNumber;
    }

    public void setLapNumber(Integer lapNumber) {
        this.lapNumber = lapNumber;
    }

    public void setRaceTotalLaps(Integer raceTotalLaps) {
        this.raceTotalLaps = raceTotalLaps;
    }

    public Integer getRaceTotalLaps() {
        return raceTotalLaps;
    }

}