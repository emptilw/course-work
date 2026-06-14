package coursework.workouttype.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import coursework.workouttype.model.WorkoutType;

import java.util.Optional;

public interface WorkoutTypeRepository extends JpaRepository<WorkoutType, Long> {

    // (опционально, но полезно для ЛР3)
    Optional<WorkoutType> findByName(String name);
}