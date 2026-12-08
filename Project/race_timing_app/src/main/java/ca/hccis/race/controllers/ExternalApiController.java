package ca.hccis.race.controllers;

import ca.hccis.race.entity.ExternalApiEntity;
import ca.hccis.race.jpa.entity.RaceEvent;
import ca.hccis.race.util.CisUtilityNetwork;
import org.json.JSONArray;
import org.json.JSONObject;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.RequestMapping;

import jakarta.servlet.http.HttpSession;
import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.List;
import java.util.ResourceBundle;

/**
 * Controller to administer call to api for external api call
 *
 * @author BJM
 * @since 20261120
 */
@Controller
@RequestMapping("/externalapi/racesessions")
public class ExternalApiController {

    private static final Logger logger = LoggerFactory.getLogger(ExternalApiController.class);

    /**
     * Send the user to the pirate view
     *
     * @param model
     * @param session
     * @return To the appropriate view
     * @author BJM
     * @since 20220624
     */
    @RequestMapping("")
    public String home(Model model, HttpSession session) {

        //BJM 20241104 Connect to the network to get some json
        //String result = CisUtilityNetwork.connectToApi("https://api.funtranslations.com/translate/pirate.json?text=My%20friend");
        //System.out.println("BJM Network:"+result);

        model.addAttribute("externalApiEntity", new ExternalApiEntity());

        return "/externalapi/racesessions";
    }

    /**
     * Process the call
     *
     * @param model
     * @param externalApiEntity Object containing inputs for the translation
     * @return view to show result
     * @author BJM
     * @since 20261120
     */
    @RequestMapping("/submit")
    public String submitExternalApiCall(Model model, @ModelAttribute("racesessions") ExternalApiEntity externalApiEntity) {

        //BJM 20241104 Connect to the network to get some json

        //TODO Assignment 4 - url encode the string (check for non depracted method)
        String textToSend = "";
        try {

            // Check through external api entity to see which values aren't null
            if (externalApiEntity != null) {
                // Session type
                if (externalApiEntity.getSessionType() != null && !externalApiEntity.getSessionType().isEmpty()) {
                    textToSend += "session_type="+URLEncoder.encode(
                            externalApiEntity.getSessionType(),
                            StandardCharsets.UTF_8.toString()
                    )+"&";
                }
                // Circuit short name
                if (externalApiEntity.getCircuitShortName() != null && !externalApiEntity.getCircuitShortName().isEmpty()) {
                    textToSend += "circuit_short_name="+URLEncoder.encode(
                            externalApiEntity.getCircuitShortName(),
                            StandardCharsets.UTF_8.toString()
                    )+"&";
                }
                // Country name
                if (externalApiEntity.getCountryName() != null && !externalApiEntity.getCountryName().isEmpty()) {
                    textToSend += "country_name="+URLEncoder.encode(
                            externalApiEntity.getCountryName(),
                            StandardCharsets.UTF_8.toString()
                    )+"&";
                }
                // Location
                if (externalApiEntity.getLocation() != null && !externalApiEntity.getLocation().isEmpty()) {
                    textToSend += "location="+URLEncoder.encode(
                            externalApiEntity.getLocation(),
                            StandardCharsets.UTF_8.toString()
                    )+"&";
                }
                // Year
                if (externalApiEntity.getYear() != null && !externalApiEntity.getYear().isEmpty()) {
                    textToSend += "year="+URLEncoder.encode(
                            externalApiEntity.getYear(),
                            StandardCharsets.UTF_8.toString()
                    )+"&";
                }
                // Date start
                if (externalApiEntity.getDateStart() != null  && !externalApiEntity.getDateStart().isEmpty()) {
                    textToSend += "date_start="+URLEncoder.encode(
                            externalApiEntity.getDateStart(),
                            StandardCharsets.UTF_8.toString()
                    )+"&";
                }
                // Date end
                if (externalApiEntity.getDateEnd() != null && !externalApiEntity.getDateEnd().isEmpty()) {
                    textToSend += "date_end="+URLEncoder.encode(
                            externalApiEntity.getDateEnd(),
                            StandardCharsets.UTF_8.toString()
                    )+"&";
                }
            }

            // Strip leading ampersand
            if (textToSend.endsWith("&")) {
                textToSend = textToSend.substring(0, textToSend.length()-1);
            }

        } catch (UnsupportedEncodingException e) {
            logger.error("Error encoding"+e.getMessage());
        }
        //Assignment 4 - use JSON object to get the translated (contents / translated)

        String propFileName = "secret";
        ResourceBundle rb = ResourceBundle.getBundle(propFileName);
        String key = rb.getString("key_racesessions_api");
        System.out.println("BJTEST key="+key);


        //todo store in properties
        final String api = "https://api.openf1.org/v1/sessions?"+textToSend;
        // String that stores the data that the API sent us
        String result = CisUtilityNetwork.connectToApi(api, key);
        // Array created from the json in that result string
        JSONArray jsonArray = new JSONArray(result);
        // List for storing each row of our results
        List<ExternalApiEntity> externalApiEntities = new ArrayList<>();

        // Part of some processing to make sure we don't check historic
        // weather for a future date and try to use resulting null data

        // For each item in our results array
        for (int i = 0; i < jsonArray.length(); i++) {

            // Create a new JSONObject of the current item in the array
            JSONObject jsonObject = new JSONObject(jsonArray.get(i).toString());

            jsonObject.getString("date_start").substring(0,10);

            // Print the current item in our arrays, for session and for weather
            System.out.println(jsonObject);

            // New instance of our entity class for holding retrieved values
            ExternalApiEntity e = new ExternalApiEntity();

            // Main attributes
            e.setSessionType(jsonObject.getString("session_type"));
            e.setDateStart((jsonObject.getString("date_start")));
            e.setDateEnd((jsonObject.getString("date_end")));
            e.setCircuitShortName((jsonObject.getString("circuit_short_name")));
            e.setCountryName((jsonObject.getString("country_name")));
            e.setLocation((jsonObject.getString("location")));
            e.setYear((String.valueOf(jsonObject.getInt("year"))));

            // TODO - implement this in a way that doesn't need to send api for every race
            // causes HTML error 429 (too many requests) and reading the
            // entire weather endpoint at once is rather slow
            /*
            // Additional API processing to fetch and display session weather at
            // starting time using the current item's session_key and date_start
            e.setSessionKey(String.valueOf(jsonObject.getInt("session_key")));
            try {
                final String apiExtra = "https://api.openf1.org/v1/weather?session_key="+
                                        String.valueOf(jsonObject.getInt("session_key"))+"&date="+
                                        jsonObject.getString("date_start").substring(0,10);
                // String that stores the data that the API sent us
                String resultExtra = CisUtilityNetwork.connectToApi(apiExtra, key);
                // Array created from the json in that result string
                JSONArray jsonArrayExtra = new JSONArray(resultExtra);
                // Create a new JSONObject of the current item in the JSONArray
                JSONObject jsonObjectExtra = new JSONObject(jsonArrayExtra.get(i).toString());
                // Set our weather values
                e.setTrackTemperature(String.valueOf(jsonObjectExtra.getInt("track_temperature")));
                e.setRainfall(String.valueOf(jsonObjectExtra.getInt("rainfall")));

            } catch (Exception oops) {
                i = jsonArray.length();
                model.addAttribute("message", "Too many requests. Try narrowing the results.");
            }
            */

            // Add current object to list of sessions
            externalApiEntities.add(e);
        }

        assert externalApiEntity != null;
        // Set entity class to the values of our sessions list
        externalApiEntity.setOutput(externalApiEntities);

        System.out.println(externalApiEntity.getOutput());

        //Put object in model so it can be used on the view (html)
        model.addAttribute("externalApiEntity", externalApiEntity);
        return "externalapi/raceSessionsList";
    }
}