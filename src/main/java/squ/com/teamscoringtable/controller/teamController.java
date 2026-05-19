package squ.com.teamscoringtable.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import squ.com.teamscoringtable.model.DataBaseAccess;
import squ.com.teamscoringtable.model.team;

import java.util.Comparator;
import java.util.List;
@Controller
public class teamController {

    @Autowired
    private DataBaseAccess da;

    @RequestMapping("/")
    public String home() {
        return "index";
    }

    @GetMapping("/addTeam")
    public String addTeam(Model model) {
        model.addAttribute("team", new team());
        return "addTeam";
    }

    @PostMapping("/addTeam")
    public String submitAddTeam(@ModelAttribute team team, Model model) {
        da.save(team);
        model.addAttribute("team", team);
        return "teamResult";
    }

    @GetMapping("/editTeam")
    public String showEditPage(@RequestParam(value = "keyword", required = false) String keyword, Model model) {
        List<team> teams = (keyword != null && !keyword.isEmpty()) ? da.searchTeams(keyword) : da.getAllTeams();
        model.addAttribute("teams", teams);
        model.addAttribute("keyword", keyword);
        return "editTeam";
    }

    @GetMapping("/editTeam/{id}")
    public String showEditForm(@PathVariable("id") int id, Model model) {
        team existing = da.getTeamById(id);
        model.addAttribute("team", existing);
        return "editTeamForm";
    }

    @PostMapping("/editTeam/{id}")
    public String updateTeam(@ModelAttribute team team) {
        da.update(team);
        return "redirect:/editTeam";
    }

    @GetMapping("/displayResults")
    public String displayResults(@RequestParam(required = false) String sortBy, Model model) {
        List<team> teams = da.getAllTeams();

        System.out.println(">>> Total teams fetched: " + teams.size());
        for (team t : teams) {
            System.out.println(t.getTeamName() + " - " + t.getContinent());
        }

        if ("continent".equalsIgnoreCase(sortBy)) {
            teams.sort(Comparator.comparing(team::getContinent, String.CASE_INSENSITIVE_ORDER));
        } else if ("points".equalsIgnoreCase(sortBy)) {
            teams.sort((a, b) -> Integer.compare(
                    (b.getWon() * 3 + b.getDrawn()),
                    (a.getWon() * 3 + a.getDrawn())));
        } else {
            teams.sort(Comparator.comparing(team::getTeamName, String.CASE_INSENSITIVE_ORDER));
        }


        model.addAttribute("teams", teams);


        return "teamDisplay";
    }

    @GetMapping("/deleteTeam")
    public String showDeletePage(@RequestParam(value = "keyword", required = false) String keyword, Model model) {
        List<team> teams = (keyword != null && !keyword.isEmpty())
                ? da.searchTeams(keyword)
                : da.getAllTeams();
        model.addAttribute("teams", teams);
        model.addAttribute("keyword", keyword);
        System.out.println(">>> Total teams fetched: " + teams.size());
        for (team t : teams) {
            System.out.println(t.getTeamName() + " - " + t.getContinent());
        }
        return "deleteTeam";
    }

    @PostMapping("/deleteTeam/{id}")
    public String deleteTeam(@PathVariable("id") int id) {
        da.delete(id);
        return "deleteResult";
    }
}