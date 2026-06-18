package moverse.repository;

import moverse.entity.Jadwal;
import org.springframework.data.jpa.repository.JpaRepository;

public interface JadwalRepository extends JpaRepository<Jadwal, Long> {
    
}