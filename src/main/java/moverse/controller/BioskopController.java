package moverse.controller;

import moverse.entity.Bioskop;
import moverse.repository.BioskopRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/bioskop")
public class BioskopController {

    @Autowired
    private BioskopRepository bioskopRepository;

    @GetMapping
    public String listBioskop(Model model) {

        model.addAttribute(
                "bioskops",
                bioskopRepository.findAll()
        );

        return "bioskop/list";
    }

    @GetMapping("/tambah")
    public String tambahForm(Model model) {

        model.addAttribute(
                "bioskop",
                new Bioskop()
        );

        return "bioskop/form";
    }

    @PostMapping("/simpan")
    public String simpan(
            @ModelAttribute Bioskop bioskop) {

        bioskopRepository.save(bioskop);

        return "redirect:/bioskop";
    }

    @GetMapping("/edit/{id}")
    public String edit(
            @PathVariable Long id,
            Model model) {

        Bioskop bioskop =
                bioskopRepository.findById(id)
                        .orElse(null);

        model.addAttribute(
                "bioskop",
                bioskop
        );

        return "bioskop/form";
    }

    @GetMapping("/hapus/{id}")
    public String hapus(
            @PathVariable Long id) {

        bioskopRepository.deleteById(id);

        return "redirect:/bioskop";
    }
    @GetMapping("/pilih")
public String pilihBioskop(Model model) {

    model.addAttribute(
            "bioskops",
            bioskopRepository.findAll()
    );

    return "bioskop/pilih";
}
}