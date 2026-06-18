package moverse.controller;

import moverse.repository.FilmRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class DashboardController {

    @Autowired
    private FilmRepository filmRepository;

    @GetMapping("/user/dashboard")
    public String userDashboard(Model model) {

        model.addAttribute("films", filmRepository.findAll());

        return "user-dashboard";
    }

    @GetMapping("/admin/dashboard")
    public String adminDashboard() {
        return "admin-dashboard";
    }
}