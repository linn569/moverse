package moverse.controller;

import moverse.entity.Jadwal;
import moverse.repository.JadwalRepository;
import moverse.repository.KursiRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class KursiController {

    @Autowired
    private KursiRepository kursiRepository;

    @Autowired
    private JadwalRepository jadwalRepository;

    @GetMapping("/kursi")
    public String kursi(
            @RequestParam Long jadwalId,
            Model model) {

        Jadwal jadwal =
                jadwalRepository
                        .findById(jadwalId)
                        .orElse(null);

        model.addAttribute(
                "jadwal",
                jadwal
        );

        model.addAttribute(
                "kursis",
                kursiRepository.findAll()
        );

        return "kursi/index";
    }
}