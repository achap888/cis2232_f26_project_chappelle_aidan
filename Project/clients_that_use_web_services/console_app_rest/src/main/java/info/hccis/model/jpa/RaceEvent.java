package info.hccis.model.jpa;


import info.hccis.student.util.CisUtility;

public class RaceEvent {

    public RaceEvent() {
        this.setRaceDate(CisUtility.getCurrentDate("yyyy-MM-dd"));
        this.setCreatedDateTime(CisUtility.getCurrentDate("yyyy-MM-dd hh:mm"));
        this.trackName = "";
        this.driverName = "";
        this.driverLapTime = 0.0;
        this.lapNumber = 0;
        this.leaderboardPosition = 0;

    }

    private Integer id;
    private String raceDate;
    private String createdDateTime;
    private String trackName;
    private String driverName;
    private Double driverLapTime;
    private int lapNumber;
    private int raceTotalLaps;

    private int leaderboardPosition;

    public void getInformation() {
        trackName = CisUtility.getInputString("Enter track name: ");
        driverName = CisUtility.getInputString("Enter driver name: ");
        driverLapTime = CisUtility.getInputDouble("Enter lap time: ");
        lapNumber = CisUtility.getInputInt("Enter lap number: ");
        raceTotalLaps = CisUtility.getInputInt("Enter total number of laps in the race: ");
        leaderboardPosition = CisUtility.getInputInt("Enter leaderboard position: ");
    }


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

    public void display() {
        System.out.println(this.toString());
    }

    @Override
    public String toString() {
        return "\n============ DRIVER LAP SUMMARY " + id + " ============\n" +
                "Race Date:            " + raceDate + "\n" +
                "Created:              " + createdDateTime + "\n" +
                "-----------------------------------------------\n" +
                "Track Name:           " + trackName + "\n" +
                "Driver Name:          " + driverName + "\n" +
                "Lap Time:             " + driverLapTime + "\n" +
                "Lap Number:           " + lapNumber + "\n" +
                "Race Total Laps:      " + raceTotalLaps + "\n" +
                "Leaderboard Position: " + leaderboardPosition + "\n" +
                "===============================================";
    }

}