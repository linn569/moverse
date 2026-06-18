package moverse.controller;

import moverse.entity.Jadwal;
import moverse.repository.JadwalRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class PembayaranController {

    @Autowired
    private JadwalRepository jadwalRepository;

    @GetMapping("/pembayaran")
    public String pembayaran(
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

        return "pembayaran/index";
    }

    @GetMapping("/qris")
    public String qris() {
        return "pembayaran/qris";
    }
}