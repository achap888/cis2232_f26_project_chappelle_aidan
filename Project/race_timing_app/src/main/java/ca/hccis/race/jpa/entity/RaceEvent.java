package ca.hccis.race.jpa.entity;

import ca.hccis.race.util.CisUtility;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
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

    public RaceEvent() {
        this.setRaceDate(CisUtility.getCurrentDate("yyyy-MM-dd"));
        this.setCreatedDateTime(CisUtility.getCurrentDate("yyyy-MM-dd hh:mm:ss"));
        this.setTrackName("");
        this.setDriverName("");
        this.setDriverLapTime(0.0);
        this.setLapNumber(0);
        this.setRaceTotalLaps(0);

    }

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id", nullable = false)
    private Integer id;

    @Size(min = 10, max = 10)
    @NotNull
    @Column(name = "raceDate", nullable = false, length = 10)
    @NotBlank(message = "Race date is required.")
    private String raceDate;

    @Size(max = 19)
    @NotNull
    @Column(name = "createdDateTime", nullable = false, length = 19)
    private String createdDateTime;

    @NotNull
    @Column(name = "trackName", nullable = false, length = 100)
    @Size(max = 30, message = "Track name must not exceed 100 characters.")
    @NotBlank(message = "Track name is required.")
    private String trackName;

    @NotNull
    @Column(name = "driverName", nullable = false, length = 100)
    @Size(max = 30, message = "Driver name must not exceed 100 characters.")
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

    @Column(name = "leaderboardPosition")
    private Integer leaderboardPosition;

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

    public Integer getLeaderboardPosition() {
        return leaderboardPosition;
    }

    public void setLeaderboardPosition(Integer leaderboardPosition) {
        this.leaderboardPosition = leaderboardPosition;
    }
}