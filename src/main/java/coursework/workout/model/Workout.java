package coursework.workout.model;

import jakarta.persistence.*;
import coursework.trainer.model.Trainer;
import coursework.member.model.Member;
import coursework.workouttype.model.WorkoutType;
import coursework.registration.model.Registration;

import java.time.LocalDateTime;
import java.util.HashSet;
import java.util.Set;

@Entity
public class Workout {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String title;

    @Column(length = 2000)
    private String description;

    private LocalDateTime date;

    private Integer durationMinutes;

    // Trainer 1:N
    @ManyToOne
    @JoinColumn(name = "trainer_id")
    private Trainer trainer;

    // Member M:N
    @ManyToMany
    @JoinTable(
            name = "workout_members",
            joinColumns = @JoinColumn(name = "workout_id"),
            inverseJoinColumns = @JoinColumn(name = "member_id")
    )
    private Set<Member> members = new HashSet<>();

    // WorkoutType M:N
    @ManyToMany
    @JoinTable(
            name = "workout_types",
            joinColumns = @JoinColumn(name = "workout_id"),
            inverseJoinColumns = @JoinColumn(name = "type_id")
    )
    private Set<WorkoutType> types = new HashSet<>();

    // Registration 1:N
    @OneToMany(mappedBy = "workout")
    private Set<Registration> registrations = new HashSet<>();

    public Workout() {}

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }

    public LocalDateTime getDate() { return date; }
    public void setDate(LocalDateTime date) { this.date = date; }

    public Integer getDurationMinutes() { return durationMinutes; }
    public void setDurationMinutes(Integer durationMinutes) { this.durationMinutes = durationMinutes; }

    public Trainer getTrainer() { return trainer; }
    public void setTrainer(Trainer trainer) { this.trainer = trainer; }

    public Set<Member> getMembers() { return members; }

    public Set<WorkoutType> getTypes() { return types; }

    public Set<Registration> getRegistrations() { return registrations; }
}