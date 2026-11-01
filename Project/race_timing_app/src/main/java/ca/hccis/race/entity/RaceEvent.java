package ca.hccis.race.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import org.hibernate.annotations.ColumnDefault;

/**
 * Class to hold the values of the RaceEvent table for our report
 *
 * @author Aidan Chappelle
 * @since 2026-10-31
 */
@Entity
@Table(name = "raceevent")
public class RaceEvent {
    @Id
    @Column(name = "id", nullable = false)
    private Integer id;

    @Size(max = 10)
    @NotNull
    @Column(name = "raceDate", nullable = false, length = 10)
    private String raceDate;

    @Size(max = 10)
    @NotNull
    @Column(name = "createdDateTime", nullable = false, length = 10)
    private String createdDateTime;

    @Size(max = 100)
    @NotNull
    @Column(name = "trackName", nullable = false, length = 100)
    private String trackName;

    @NotNull
    @Column(name = "driverName", nullable = false, length = 100)
    private String driverName;

    @NotNull
    @ColumnDefault("0.0")
    @Column(name = "driverLapTime", nullable = false)
    private Double driverLapTime;

    @NotNull
    @ColumnDefault("0")
    @Column(name = "lapNumber", nullable = false)
    private Integer lapNumber;

    @NotNull
    @ColumnDefault("0")
    @Column(name = "raceTotalLaps", nullable = false)
    private Integer raceTotalLaps;

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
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

    public void setCreatedDateTime(String player1Name) {
        this.createdDateTime = player1Name;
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

    public Integer getRaceTotalLaps() {
        return raceTotalLaps;
    }

    public void setRaceTotalLaps(Integer raceTotalLaps) {
        this.raceTotalLaps = raceTotalLaps;
    }

    @Override
    public String toString() {
        return "RaceLapTimeAssessment\n" +
                "    raceDate           = '" + raceDate + "',\n" +
                "    createdDateTime    = '" + createdDateTime + "',\n" +
                "    trackName          = '" + trackName + "',\n" +
                "    driverName         = '" + driverName + "',\n" +
                "    driverLapTime      = " + driverLapTime + ",\n" +
                "    lapNumber          = " + lapNumber + ",\n" +
                "    raceTotalLaps      = " + raceTotalLaps + ",\n";
    }
}