package ca.hccis.race.controllers;

import ca.hccis.race.bo.RaceEventBO;
//import ca.hccis.race.bo.RaceEventValidationBO;
import ca.hccis.race.bo.RaceEventValidationBO;
import ca.hccis.race.entity.RaceEventDto;
import ca.hccis.race.jpa.entity.RaceEvent;
import ca.hccis.race.repositories.RaceEventRepository;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpSession;
import jakarta.validation.Valid;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.MessageSource;
import org.springframework.data.annotation.Id;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.validation.ObjectError;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.Optional;

/**
 * Controller to administer crud. Note that the code was taken from
 * Fred Campos' project from 2021 which also had modifications from Ferhad in
 * 2022.
 *
 * @author BJM
 * @since 20261023
 */
@Controller
@RequestMapping("/raceevent")
public class RaceEventController {

    private final RaceEventRepository _rer;

    @Autowired
    public RaceEventController(RaceEventRepository rer) {
        _rer = rer;
    }

    @Autowired
    private MessageSource messageSource;
    private static final Logger logger = LoggerFactory.getLogger(RaceEventController.class);

    @RequestMapping("")
    public String home(Model model, String trackName, Integer id, String driverName, String raceDate) {

        //***************************************
        //Show all the squash matches in May
        //S5 Note this is using a method from the repostiory other than findAllById which is one of
        //   the requirements for S5.
        //***************************************
        for(RaceEvent current: _rer.findByTrackNameContaining(trackName)) {
            model.addAttribute("raceEvent", current);
        }
        for(RaceEvent current: _rer.findByDriverNameContaining(driverName)) {
            model.addAttribute("raceEvent", current);
        }

        // 4 searches is probably not necessary for S5, but it is easy to implement
        if (id != null && id != 0) { // TODO 21 DONE - Fix id search
            // This is not Spring's CRUD id search, could not get it to work as it kept
            // throwing exception that 'id' was not found on object of type 'Optional'
            // so made Iterable that does this instead. It works as it is expected to.
            Iterable<RaceEvent> raceEvents = _rer.findAllById(id);
            model.addAttribute("raceEvents", raceEvents);
        } else if (trackName != null && !trackName.isEmpty()) {
            Iterable<RaceEvent> raceEvents = _rer.findByTrackNameContaining(trackName);
            model.addAttribute("raceEvents", raceEvents);
        } else if  (driverName != null && !driverName.isEmpty()) {
            Iterable<RaceEvent> raceEvents = _rer.findByDriverNameContaining(driverName);
            model.addAttribute("raceEvents", raceEvents);
        } else if (raceDate != null && !raceDate.isEmpty()) {
            Iterable<RaceEvent> raceEvents = _rer.findByRaceDateContaining(raceDate);
            model.addAttribute("raceEvents", raceEvents);
        } else {
            Iterable<RaceEvent> raceEvents = _rer.findAll();
            model.addAttribute("raceEvents", raceEvents);
        }
        return "raceevent/list";
    }

    @GetMapping("/raceevent")
    public String listRacesByTrackName(
            @RequestParam(required = false) String trackName,
            Model model) {

        if (trackName == null || trackName.isEmpty()) {
            model.addAttribute("trackName", _rer.findAll());
        } else {
            model.addAttribute("trackName",
                    _rer.findByTrackNameContaining(trackName));
        }

        model.addAttribute("trackName", trackName);
        return "raceevent";
    }

    /**
     * Page to edit
     *
     * @param model
     * @author BJM
     * @since 20251201
     */
    @RequestMapping("/edit/{id}")
    public String edit(@PathVariable int id, Model model, HttpSession session) {

        Optional raceEvent = _rer.findById(id);
        if (raceEvent.isPresent()) {
            model.addAttribute("raceEvent", raceEvent.get());
            return "raceevent/add";
        }

        //todo How can we best communcicate this to the view.
        model.addAttribute("messageError", "Could not load the races");
        Iterable<RaceEvent> raceEvents = _rer.findAll();
        model.addAttribute("raceEvents", raceEvents);
        model.addAttribute("raceEvent", new RaceEvent());
        return "raceevent/list";
    }

    /**
     * Page to edit
     *
     * @param model
     * @author BJM
     * @since 20251201
     */
    @RequestMapping("/add")
    public String add(Model model) {
        RaceEvent newRaceEvent = new RaceEvent();
//        newRaceEvent.setCreatedDateTime(CisUtility.getCurrentDate("yyyy-MM-dd hh:mm"));
//        newRaceEvent.setMatchDate(CisUtility.getCurrentDate("yyyy-MM-dd"));
        model.addAttribute("raceEvent", newRaceEvent);
        return "raceevent/add";
    }

    /**
     * Submit method that processes add and edit and any form submission
     *
     * @param model
     * @param request
     * @param raceEvent what is being added or modified
     * @param bindingResult                   Result of SQL
     * @return add with errors or busPass
     * @author CIS2232
     * @since 20251201
     */
    @RequestMapping("/submit")
    public String submit(Model model, HttpServletRequest request, @Valid @ModelAttribute("raceEvent") RaceEvent raceEvent, RaceEventBO raceEventBO, BindingResult bindingResult) {
        boolean valid = true;

        //Sprint 5 business validation
//        ArrayList<String> validationErrors = SkillsAssessmentSquashTechnicalValidationBO.validateAssessmentDate(skillsAssessmentSquashTechnical);
//        if (validationErrors.size() > 0) {
//            valid = false;
//        }

        // Sprint 3 validation requiring fields to not be null
        if (raceEvent.getDriverName() == null || raceEvent.getDriverName().isEmpty()) {
            valid = false;
            bindingResult.addError(new ObjectError("raceEvent", "Driver name is required."));
        }
        if (raceEvent.getTrackName() == null || raceEvent.getTrackName().isEmpty()) {
            valid = false;
            bindingResult.addError(new ObjectError("raceEvent", "Track name is required."));
        }
        if (raceEvent.getRaceDate() == null || raceEvent.getRaceDate().isEmpty()) {
            valid = false;
            bindingResult.addError(new ObjectError("raceEvent", "Race date is required."));
        }
        if (raceEvent.getLapNumber() == null || raceEvent.getLapNumber() < 1) {
            valid = false;
            bindingResult.addError(new ObjectError("raceEvent", "Lap number must be greater than zero."));
        }
        if (raceEvent.getRaceTotalLaps() == null || raceEvent.getRaceTotalLaps() < 1) {
            valid = false;
            bindingResult.addError(new ObjectError("raceEvent", "Race must have at least one lap."));
        }

        // Sprint 5 business validation
        // TODO 12 DONE - Move S5 validation to a new validation BO

        RaceEventValidationBO raceEventValidationBO = new RaceEventValidationBO();
        // If there are more laps than the race accounts for
        if (raceEventValidationBO.validateLapNumberLessThanOrEqualToRaceTotalLaps(raceEvent)) {
            valid = false;
            bindingResult.addError(new ObjectError("raceEvent", "Current lap number must not be more than total given number of laps."));
        }
        // Parse created date/time as integer, substring to date only, strip hyphens.
        // Parse race date as integer, strip hyphens.
        // If existing race "took place" in the future
        if (raceEventValidationBO.validateRaceDateLessThanOrEqualToCreatedDate(raceEvent)) {
            valid = false;
            bindingResult.addError(new ObjectError("raceEvent", "Existing race cannot have a date that occurs in the future."));
        }
        // If, for example, entered "lap 2" when lap 1 does not exist
        if (raceEventValidationBO.validateLapNumberGreaterThanPrevLaps(raceEvent)) {
            valid = false;
            bindingResult.addError(new ObjectError("raceEvent", "Current lap number must not be higher than existing lap numbers."));
        }
        if (raceEventValidationBO.validateLapNumberDoesNotExist(raceEvent)) {
            valid = false;
            bindingResult.addError(new ObjectError("raceEvent", "Current lap number must not already exist."));
        }

        if (!valid || bindingResult.hasErrors()) {
            System.out.println("--------------------------------------------");
            System.out.println("Validation error - BJM");
            for (ObjectError error : bindingResult.getAllErrors()) {
                System.out.println(error.getObjectName() + "-" + error.toString() + "-" + error.getDefaultMessage());
            }
            System.out.println("--------------------------------------------");
//            skillsAssessmentSquashTechnical.setTechnicalScore(0);
            model.addAttribute("raceEvent", raceEvent);
            //model.addAttribute("businessValidationErrorsAssessmentDate", validationErrors);
            return "raceevent/add";
        }

        // TODO 13 DONE - Figure out assessment calculation
        //BJM 20261105 detemine the winner
        raceEvent.setLeaderboardPosition(raceEventBO.determineLeaderboard(raceEvent));

        _rer.save(raceEvent);
        return "redirect:/raceevent";
    }

    @RequestMapping("/list/edit")
    public String showCreateForm(Model model) {
        RaceEventDto raceEventForm = new RaceEventDto();

        Iterable<RaceEvent> raceEvents = _rer.findAll();
        ArrayList<RaceEvent> tempList = new ArrayList<>();
        for (RaceEvent current : raceEvents) {
            tempList.add(current);
        }
        raceEventForm.setRaceEvents(tempList);
        model.addAttribute("form", raceEventForm);
        return "raceevent/listedit";
    }

    @RequestMapping("/list/edit/submit")
    public String listEditSubmit(@ModelAttribute RaceEventDto form, Model model) {

        //TODO calculate winners before saving

        for(RaceEvent current: form.getRaceEvents()){
//            current.setWinnerName(RaceEventBO.determineWinner(current));
        }

        _rer.saveAll(form.getRaceEvents());

        RaceEventDto raceEventForm = new RaceEventDto();

        Iterable<RaceEvent> raceEvents = _rer.findAll();
        ArrayList<RaceEvent> tempList = new ArrayList<>();
        for (RaceEvent current : raceEvents) {
            tempList.add(current);
        }
        raceEventForm.setRaceEvents(tempList);
        model.addAttribute("form", raceEventForm);
        return "raceevent/listedit";

    }


    /**
     * Page to edit
     *
     * @param id    ID
     * @param model
     * @author BJM
     * @since 20251201
     */
    @RequestMapping("/delete/{id}")
    public String delete(@PathVariable int id, Model model) {

        _rer.deleteById(id);

        //todo How can we best communcicate this to the view.
        model.addAttribute("messageSuccess", "Deleted race");

        //reload the list
        Iterable<RaceEvent> raceEvents = _rer.findAll();
        model.addAttribute("raceEvents", raceEvents);
        model.addAttribute("raceEvent", new RaceEvent());
        return "raceevent/list";
    }

}
