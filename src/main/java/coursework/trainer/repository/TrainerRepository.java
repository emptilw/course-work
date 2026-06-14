package coursework.trainer.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import coursework.trainer.model.Trainer;

import java.util.List;
import java.util.Optional;

public interface TrainerRepository extends JpaRepository<Trainer, Long> {

    // 🔎 поиск (ЛР2 / search)
    List<Trainer> findByFirstNameContainingIgnoreCaseOrLastNameContainingIgnoreCase(
            String firstName,
            String lastName
    );

    // 🔥 ЛР3 бизнес-правило (email unique)
    Optional<Trainer> findByEmail(String email);
}
