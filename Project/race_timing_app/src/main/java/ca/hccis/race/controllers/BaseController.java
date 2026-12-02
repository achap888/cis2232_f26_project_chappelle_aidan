package ca.hccis.race.controllers;

import ca.hccis.race.jpa.entity.RaceEvent;
import ca.hccis.race.repositories.RaceEventRepository;
import org.springframework.ui.Model;
import ca.hccis.race.repositories.CodeValueRepository;
import ca.hccis.race.util.CisUtility;

import jakarta.servlet.http.HttpSession;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;

import java.util.ArrayList;

/**
 * Base controller which control general functionality in the app.
 *
 * @since 20220624
 * @author BJM
 */
@Controller
public class BaseController {

    private final CodeValueRepository _cvr;
    private final RaceEventRepository _rer;

    @Autowired
    public BaseController(CodeValueRepository cvr, RaceEventRepository rer) {
        _cvr = cvr;
        _rer = rer;
    }

    /**
     * Send the user to the welcome view
     *
     * @since 20220624
     * @author BJM
     */
    @RequestMapping("/")
    public String home(HttpSession session, Model model) {


        //BJM 20200602 Issue#1 Set the current date in the session
        String currentDate = CisUtility.getCurrentDate("yyyy-MM-dd");
        session.setAttribute("currentDate", currentDate);

        //BusPassBO.setBusPassTypes(_cvr, session);
        ArrayList<RaceEvent> assessments = new ArrayList();
        _rer.findAll().forEach(assessments::add);
        assessments.sort((a, b) -> a.getRaceTotalLaps().compareTo(b.getRaceTotalLaps()));
        model.addAttribute("assessments", assessments);

        return "index";
    }

    /**
     * Send the user to the about view.
     *
     * @since 20220624
     * @author BJM
     */
    @RequestMapping("/about")
    public String about() {
        return "other/about";
    }
}
