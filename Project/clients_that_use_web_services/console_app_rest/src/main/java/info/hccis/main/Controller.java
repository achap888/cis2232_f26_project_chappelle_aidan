package info.hccis.main;

import com.google.gson.Gson;
import info.hccis.model.jpa.RaceEvent;
import info.hccis.student.util.CisUtility;
import info.hccis.student.util.UtilityRest;
import org.json.JSONArray;

import java.util.HashMap;
import java.util.Scanner;

public class Controller {

    final public static String MENU = "\nMain Menu \nA) Add\n"
            + "U) Update\n"
            + "V) View\n"
            + "D) Delete\n"
            + "X) eXit";
    final static Scanner input = new Scanner(System.in);
    private static final String URL_STRING = "http://localhost:8080/api/RaceEventService/v1/raceEvents";

    public static void main(String[] args) {
        boolean endProgram = false;
        do {
            System.out.println(MENU);
            String choice = input.nextLine();
            RaceEvent raceEvent;
            String url;
            switch (choice.toUpperCase()) {
                case "A":
                    raceEvent = create();
                    url = URL_STRING;
                    System.out.println("Url=" + url);
                    RaceEvent raceEventTemp = (RaceEvent) UtilityRest.addUsingRest(url, raceEvent);
                    if (raceEventTemp != null) {
                        System.out.println("Added new entity:" + raceEventTemp.toString());
                    }
                    break;
                case "U":
                    raceEvent = update();
                    url = URL_STRING;
                    System.out.println("Url="+url);
                    raceEvent = UtilityRest.updateUsingRest(url+"/"+ raceEvent.getId(), raceEvent);
                    raceEvent.display();
                    break;
                case "D":
                    System.out.println("Enter id to delete");
                    Scanner input = new Scanner(System.in);
                    int id = input.nextInt();
                    input.nextLine();  //burn
                    UtilityRest.deleteUsingRest(URL_STRING, id);
                    break;
                case "V":
                    view(false);
                    break;
                case "X":
                    endProgram = true;
                    break;
                default:
                    System.out.println("INVALID OPTION");
            }
        } while (!endProgram);
    }

    /**
     * Create an object by passing asking user for input.
     *
     * @return object
     * @author BJM
     * @since 20261112
     */
    public static RaceEvent create() {
        RaceEvent raceEvent = new RaceEvent();
        raceEvent.getInformation();
        return raceEvent;
    }

    /**
     * Update an object by passing asking user for input.
     *
     * @return object
     * @author BJM
     * @since 20261116
     */
    public static RaceEvent update() {
        System.out.println("Here are the matches");
        HashMap<Integer, RaceEvent> map = view(true);
        int idToUpdate = CisUtility.getInputInt("Which id?");

        RaceEvent raceEvent = map.get(idToUpdate);
        raceEvent.getInformation();
        return raceEvent;
    }

    public static HashMap<Integer, RaceEvent> view(boolean condensed) {
        String jsonReturned = UtilityRest.getJsonFromRest(URL_STRING);
        //**************************************************************
        //Based on the json string passed back, loop through each json
        //object which is a json string in an array of json strings.
        //*************************************************************
        HashMap<Integer, RaceEvent> matchesMap = new HashMap<>();
        if (jsonReturned != null && !jsonReturned.isEmpty()) {
            JSONArray jsonArray = new JSONArray(jsonReturned);
            //**************************************************************
            //For each json object in the array, show the first and last names
            //**************************************************************
            System.out.println("SUMMARY OF RACE EVENTS:");
            Gson gson = new Gson();
            for (int currentIndex = 0; currentIndex < jsonArray.length(); currentIndex++) {
                //System.out.println(jsonArray.getJSONObject(currentIndex).toString());
                RaceEvent current = gson.fromJson(jsonArray.getJSONObject(currentIndex).toString(), RaceEvent.class);
                matchesMap.put(current.getId(),current);
                if (condensed) {
                    System.out.println(current.getId() + " " + current.getDriverName() + "at " + current.getTrackName() + " on " + current.getRaceDate());
                } else {
                    System.out.println(current.toString());
                }
            }
        }
        return matchesMap;
    }
}