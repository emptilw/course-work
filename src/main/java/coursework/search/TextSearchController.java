package coursework.search;

import org.springframework.web.bind.annotation.*;
import coursework.member.model.Member;
import coursework.member.repository.MemberRepository;
import coursework.trainer.model.Trainer;
import coursework.trainer.repository.TrainerRepository;
import coursework.workout.model.Workout;
import coursework.workout.repository.WorkoutRepository;

import java.util.List;

@RestController
@RequestMapping("/search")
public class TextSearchController {

    private final WorkoutRepository workoutRepository;
    private final TrainerRepository trainerRepository;
    private final MemberRepository memberRepository;

    public TextSearchController(WorkoutRepository workoutRepository,
                                TrainerRepository trainerRepository,
                                MemberRepository memberRepository) {
        this.workoutRepository = workoutRepository;
        this.trainerRepository = trainerRepository;
        this.memberRepository = memberRepository;
    }

    // /search/workouts?query=
    @GetMapping("/workouts")
    public List<Workout> searchWorkouts(@RequestParam String query) {
        return workoutRepository
                .findByTitleContainingIgnoreCaseOrDescriptionContainingIgnoreCase(query, query);
    }

    // /search/trainers?query=
    @GetMapping("/trainers")
    public List<Trainer> searchTrainers(@RequestParam String query) {
        return trainerRepository
                .findByFirstNameContainingIgnoreCaseOrLastNameContainingIgnoreCase(query, query);
    }

    // /search/members?query=
    @GetMapping("/members")
    public List<Member> searchMembers(@RequestParam String query) {
        return memberRepository
                .findByFirstNameContainingIgnoreCaseOrLastNameContainingIgnoreCase(query, query);
    }
}
