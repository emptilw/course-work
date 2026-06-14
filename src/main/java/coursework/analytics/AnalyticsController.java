package coursework.analytics;

import org.springframework.web.bind.annotation.*;
import coursework.member.repository.MemberRepository;
import coursework.trainer.repository.TrainerRepository;
import coursework.workout.repository.WorkoutRepository;

@RestController
@RequestMapping("/analytics")
public class AnalyticsController {

    private final WorkoutRepository workoutRepository;
    private final MemberRepository memberRepository;
    private final TrainerRepository trainerRepository;

    public AnalyticsController(WorkoutRepository workoutRepository,
                               MemberRepository memberRepository,
                               TrainerRepository trainerRepository) {
        this.workoutRepository = workoutRepository;
        this.memberRepository = memberRepository;
        this.trainerRepository = trainerRepository;
    }

    // /analytics/workouts/count
    @GetMapping("/workouts/count")
    public long workoutsCount() {
        return workoutRepository.count();
    }

    // /analytics/members/count
    @GetMapping("/members/count")
    public long membersCount() {
        return memberRepository.count();
    }

    // /analytics/workouts/active
    @GetMapping("/workouts/active")
    public long activeWorkouts() {
        return workoutRepository.count(); // заглушка = все активные
    }

    // /analytics/workouts/by-type
    @GetMapping("/workouts/by-type")
    public String workoutsByType() {
        return "Workouts grouped by type (stub)";
    }

    // /analytics/trainers/popular
    @GetMapping("/trainers/popular")
    public String popularTrainers() {
        return "Most popular trainers (stub)";
    }
}
