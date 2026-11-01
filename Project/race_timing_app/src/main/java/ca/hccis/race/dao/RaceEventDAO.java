package ca.hccis.race.dao;

import ca.hccis.race.entity.RaceEvent;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.sql.*;
import java.util.*;
// TODO 1 DONE - Complete the DAO class coding for the report

/**
 * DAO class for our report, using JDBC to work with our database
 *
 * @author Aidan Chappelle
 * @since 2026-10-31
 */
public class RaceEventDAO {
    private static ResultSet rs;
    private static Connection conn = null;
    private static final Logger logger = LoggerFactory.getLogger(RaceEventDAO.class);

    public RaceEventDAO() {

        String propFileName = "application";
        ResourceBundle rb = ResourceBundle.getBundle(propFileName);
        String connectionString = rb.getString("spring.datasource.url");
        String userName = rb.getString("spring.datasource.username");
        String password = rb.getString("spring.datasource.password");

        try {
            conn = DriverManager.getConnection(connectionString, userName, password);
        } catch (SQLException e) {
            logger.error(e.toString());
        }
    }

    /**
     * Select all player names sorted alphabetically
     *
     * @since 20261019
     * @author BJM
     */
    public ArrayList<String> selectAllTracks() {
        ArrayList<String> tracks = new ArrayList<>();
        HashSet<String> trackSet = new HashSet<>();

        Statement stmt = null;

        //******************************************************************
        //Use the DriverManager to get a connection to our MySql database.  Note
        //that in the dependencies, we added the Java connector to MySql which
        //will allow us to connect to a MySql database.
        //******************************************************************
        //******************************************************************
        //Create a statement object using our connection to the database.  This
        //statement object will allow us to run sql commands against the database.
        //******************************************************************
        try {

            stmt = conn.createStatement();
            String sqlStatement = "select * from RaceEvent ";
            rs = stmt.executeQuery(sqlStatement);

            //******************************************************************
            //Loop through the result set using the next method.
            //******************************************************************
            ArrayList<RaceEvent>  raceEvents = loadList(rs);

            for(RaceEvent current: raceEvents){
                trackSet.add(current.getTrackName());
            }

            tracks.addAll(trackSet);
            Collections.sort(tracks);

        } catch (SQLException e) {

            e.printStackTrace();

        } finally {

            try {
                stmt.close();
            } catch (SQLException ex) {
                System.out.println("There was an error closing");
            }
        }
        return tracks;
    }


    /**
     * Select all by name
     *
     * @since 20261009
     * @author BJM
     */
    public ArrayList<RaceEvent> selectAllByTrackName(String name) {
        ArrayList<RaceEvent> squashMatches = null;
        Statement stmt = null;

        //******************************************************************
        //Use the DriverManager to get a connection to our MySql database.  Note
        //that in the dependencies, we added the Java connector to MySql which
        //will allow us to connect to a MySql database.
        //******************************************************************
        //******************************************************************
        //Create a statement object using our connection to the database.  This
        //statement object will allow us to run sql commands against the database.
        //******************************************************************
        try {

            stmt = conn.createStatement();
            String sqlStatement = "select * from RaceEvent " +
                    "where trackName like '%"+name+"%'";
            rs = stmt.executeQuery(sqlStatement);

            //******************************************************************
            //Loop through the result set using the next method.
            //******************************************************************
            squashMatches = loadList(rs);

        } catch (SQLException e) {

            e.printStackTrace();

        } finally {

            try {
                stmt.close();
            } catch (SQLException ex) {
                System.out.println("There was an error closing");
            }
        }
        return squashMatches;
    }

    public ArrayList<RaceEvent> loadList(ResultSet rs) throws SQLException {
        ArrayList<RaceEvent> raceEvents = new  ArrayList();

        while (rs.next()) {

            RaceEvent raceEvent = new RaceEvent();
            raceEvent.setId(rs.getInt("id"));
            raceEvent.setRaceDate(rs.getString("raceDate"));
            raceEvent.setCreatedDateTime(rs.getString("createdDateTime"));
            raceEvent.setTrackName(rs.getString("trackName"));
            raceEvent.setDriverName(rs.getString("driverName"));
            raceEvent.setDriverLapTime(rs.getDouble("driverLapTime"));
            raceEvent.setLapNumber(rs.getInt("lapNumber"));
            raceEvent.setRaceTotalLaps(rs.getInt("raceTotalLaps"));

            raceEvents.add(raceEvent);
        }
        return raceEvents;
    }


}