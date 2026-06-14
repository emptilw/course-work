package coursework.registration.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import coursework.registration.model.Registration;

import java.util.Optional;

public interface RegistrationRepository extends JpaRepository<Registration, Long> {

    // ЛР3: проверка на дубликат записи (member + workout)
    Optional<Registration> findByMemberIdAndWorkoutId(Long memberId, Long workoutId);
}