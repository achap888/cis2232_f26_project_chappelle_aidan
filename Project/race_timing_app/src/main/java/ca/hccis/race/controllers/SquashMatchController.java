package ca.hccis.race.controllers;

import ca.hccis.race.bo.SkillsAssessmentSquashTechnicalBO;
import ca.hccis.race.bo.SkillsAssessmentSquashTechnicalValidationBO;
import ca.hccis.race.bo.RaceEventBO;
import ca.hccis.race.entity.SkillsAssessmentSquashTechnicalDto;
import ca.hccis.race.entity.SquashMatchDto;
import ca.hccis.race.jpa.entity.SkillsAssessmentSquashTechnical;
import ca.hccis.race.entity.RaceEvent;
import ca.hccis.race.repositories.SquashMatchRepository;
import ca.hccis.race.util.CisUtility;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpSession;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotNull;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.MessageSource;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.validation.ObjectError;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;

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
public class SquashMatchController {

    private final SquashMatchRepository _smr;

    @Autowired
    public SquashMatchController(SquashMatchRepository smr) {
        _smr = smr;
    }

    @Autowired
    private MessageSource messageSource;
    private static final Logger logger = LoggerFactory.getLogger(SquashMatchController.class);

    @RequestMapping("")
    public String home(Model model) {
        Iterable<RaceEvent> raceEvents = _smr.findAll();
        model.addAttribute("raceEvents",raceEvents);
        return "raceevent/list";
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

        Optional raceEvent = _smr.findById(id);
        if (raceEvent.isPresent()) {
            model.addAttribute("raceEvent", raceEvent.get());
            return "raceevent/add";
        }

        //todo How can we best communcicate this to the view.
        model.addAttribute("messageError", "Could not load the matches");
        Iterable<RaceEvent> raceEvents = _smr.findAll();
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
    public String submit(Model model, HttpServletRequest request, @Valid @ModelAttribute("raceEvent") RaceEvent raceEvent, BindingResult bindingResult) {
        boolean valid = true;

        //Sprint 5 business validation
//        ArrayList<String> validationErrors = SkillsAssessmentSquashTechnicalValidationBO.validateAssessmentDate(skillsAssessmentSquashTechnical);
//        if (validationErrors.size() > 0) {
//            valid = false;
//        }

        // Sprint 3 validation requiring driver and track names to not be null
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

        //BJM 20261105 detemine the winner
//        raceEvent.setWinnerName(RaceEventBO.determineWinner(raceEvent));

        _smr.save(raceEvent);
        return "redirect:/raceevent";
    }

    @RequestMapping("/list/edit")
    public String showCreateForm(Model model) {
        SquashMatchDto raceEventForm = new SquashMatchDto();

        Iterable<RaceEvent> raceEvents = _smr.findAll();
        ArrayList<RaceEvent> tempList = new ArrayList<>();
        for (RaceEvent current : raceEvents) {
            tempList.add(current);
        }
        raceEventForm.setRaceEvents(tempList);
        model.addAttribute("form", raceEventForm);
        return "raceevent/listedit";
    }

    @RequestMapping("/list/edit/submit")
    public String listEditSubmit(@ModelAttribute SquashMatchDto form, Model model) {

        //TODO calculate winners before saving

        for(RaceEvent current: form.getSquashMatches()){
//            current.setWinnerName(RaceEventBO.determineWinner(current));
        }

        _smr.saveAll(form.getSquashMatches());

        SquashMatchDto raceEventForm = new SquashMatchDto();

        Iterable<RaceEvent> raceEvents = _smr.findAll();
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

        _smr.deleteById(id);

        //todo How can we best communcicate this to the view.
        model.addAttribute("messageSuccess", "Deleted squash match");

        //reload the list
        Iterable<RaceEvent> raceEvents = _smr.findAll();
        model.addAttribute("raceEvents", raceEvents);
        model.addAttribute("raceEvent", new RaceEvent());
        return "raceevent/list";
    }

}
