package moverse.controller;

import moverse.entity.Jadwal;
import moverse.repository.JadwalRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/jadwal")
public class JadwalController {

    @Autowired
    private JadwalRepository jadwalRepository;

    @GetMapping
    public String listJadwal(Model model) {

        model.addAttribute(
                "jadwals",
                jadwalRepository.findAll()
        );

        return "jadwal/list";
    }

    @GetMapping("/tambah")
    public String tambahForm(Model model) {

        model.addAttribute(
                "jadwal",
                new Jadwal()
        );

        return "jadwal/form";
    }

    @PostMapping("/simpan")
    public String simpan(
            @ModelAttribute Jadwal jadwal) {

        jadwalRepository.save(jadwal);

        return "redirect:/jadwal";
    }

    @GetMapping("/edit/{id}")
    public String edit(
            @PathVariable Long id,
            Model model) {

        Jadwal jadwal =
                jadwalRepository.findById(id)
                        .orElse(null);

        model.addAttribute(
                "jadwal",
                jadwal
        );

        return "jadwal/form";
    }

    @GetMapping("/hapus/{id}")
    public String hapus(
            @PathVariable Long id) {

        jadwalRepository.deleteById(id);

        return "redirect:/jadwal";
    }
    @GetMapping("/pilih")
public String pilihJadwal(Model model) {

    model.addAttribute(
            "jadwals",
            jadwalRepository.findAll()
    );

    return "jadwal/pilih";
}
}