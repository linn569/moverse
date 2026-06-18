package moverse.repository;

import moverse.entity.Kursi;
import org.springframework.data.jpa.repository.JpaRepository;

public interface KursiRepository
        extends JpaRepository<Kursi, Long> {
}