package coursework.workout.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import coursework.workout.model.Workout;

import java.util.List;

public interface WorkoutRepository extends JpaRepository<Workout, Long> {

    // 🔎 поиск (ЛР2 / search)
    List<Workout> findByTitleContainingIgnoreCaseOrDescriptionContainingIgnoreCase(
            String title,
            String description
    );
}