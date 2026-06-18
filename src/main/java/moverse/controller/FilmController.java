package moverse.controller;

import moverse.entity.Film;
import moverse.repository.FilmRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/film")
public class FilmController {

    @Autowired
    private FilmRepository filmRepository;

    // Tampilkan semua film
    @GetMapping
    public String listFilm(Model model) {
        model.addAttribute("films", filmRepository.findAll());
        return "film/list";
    }

    // Form tambah film
    @GetMapping("/tambah")
    public String tambahFilmForm(Model model) {
        model.addAttribute("film", new Film());
        return "film/form";
    }

    // Simpan film (Tambah & Edit)
    @PostMapping("/simpan")
    public String simpanFilm(@ModelAttribute Film film) {
        filmRepository.save(film);
        return "redirect:/film";
    }

    // Form edit film
    @GetMapping("/edit/{id}")
    public String editFilm(
            @PathVariable Long id,
            Model model) {

        Film film = filmRepository.findById(id).orElse(null);

        model.addAttribute("film", film);

        return "film/form";
    }

    // Hapus film
    @GetMapping("/hapus/{id}")
    public String hapusFilm(@PathVariable Long id) {

        filmRepository.deleteById(id);

        return "redirect:/film";
    }
    @GetMapping("/detail/{id}")
public String detailFilm(
        @PathVariable Long id,
        Model model) {

    Film film = filmRepository.findById(id).orElse(null);

    model.addAttribute("film", film);

    return "film/detail";
}
}