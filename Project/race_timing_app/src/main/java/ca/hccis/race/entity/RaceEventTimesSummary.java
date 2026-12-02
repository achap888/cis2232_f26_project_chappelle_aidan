package ca.hccis.race.entity;

import ca.hccis.race.jpa.entity.RaceEvent;

/**
 * Class that holds the values for calculation of the data in our report
 *
 * @author Aidan Chappelle
 * @since 2026-11-01
 */
public class RaceEventTimesSummary {
    private int id;
    private String playerName;
    private String opponentPlayerName;
    private double averageLapTime;
    private double totalRaceTime;
    private RaceEvent raceEvent;

    public RaceEventTimesSummary(RaceEvent raceEvent) {
        this.raceEvent = raceEvent;
    }


    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getPlayerName() {
        return playerName;
    }

    public void setDriverName(String playerName) {
        this.playerName = playerName;
    }

    public String getOpponentPlayerName() {
        return opponentPlayerName;
    }

    public void setOpponentPlayerName(String opponentPlayerName) {
        this.opponentPlayerName = opponentPlayerName;
    }

    public double getAverageLapTime() {
        return averageLapTime;
    }

    public void setAverageLapTime(double averageLapTime) {
        this.averageLapTime = averageLapTime;
    }

    public double getTotalRaceTime() {
        return totalRaceTime;
    }

    public void setTotalRaceTime(double totalRaceTime) {
        this.totalRaceTime = totalRaceTime;
    }

    public RaceEvent getRaceEvent() {
        return raceEvent;
    }

    public void setRaceEvent(RaceEvent raceEvent) {
        this.raceEvent = raceEvent;
    }

}