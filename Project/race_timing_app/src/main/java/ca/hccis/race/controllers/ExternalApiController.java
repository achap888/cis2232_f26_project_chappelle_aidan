package ca.hccis.race.controllers;

import ca.hccis.race.entity.ExternalApiEntity;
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
import java.util.ResourceBundle;

/**
 * Controller to administer call to api for external api call
 *
 * @author BJM
 * @since 20261120
 */
@Controller
@RequestMapping("/racesessions")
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
    public String submitExternalApiCall(Model model, @ModelAttribute("translate") ExternalApiEntity externalApiEntity) {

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
        String result = CisUtilityNetwork.connectToApi(api, key);
        System.out.println("Network:"+result);

        JSONArray jsonArray = new JSONArray(result);
        for (int i = 0; i < jsonArray.length(); i++) {
            /*
            :\"Practice 1\",\"year\":2027,\"meeting_key\":1333,\"date_end\":\"2027-12-10T08:00:00+00:00\",\"country_code\":\"UAE\",\"date_start\":\"2027-12-10T07:00:00+00:00\",\"country_key\":21,\"circuit_short_name\":\"Yas Marina Circuit\",\"session_key\":92713331,\"country_name\":\"United Arab Emirates\",\"circuit_key\":70,\"location\":\"Yas Marina\",\"session_type\":\"Practice\",\"gmt_offset\":\"05:00:00\",\"is_cancelled\":false}"
             */
            JSONObject jsonObject = new JSONObject(jsonArray.get(i).toString());
            jsonObject.getString("circuit_short_name");
            JSONObject innerJsonObject = jsonObject;
            String textReturned = innerJsonObject.getString("circuit_short_name");

            System.out.println(textReturned);
            externalApiEntity.setOutput(""+textReturned);
        }

        assert externalApiEntity != null;
        System.out.println(externalApiEntity.getOutput());

        //Put object in model so it can be used on the view (html)
        model.addAttribute("externalApiEntity", externalApiEntity);
        return "raceSessions";
    }

}