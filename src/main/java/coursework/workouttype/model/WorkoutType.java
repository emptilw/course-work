package coursework.workouttype.model;

import jakarta.persistence.*;
import coursework.workout.model.Workout;

import java.util.HashSet;
import java.util.Set;

@Entity
public class WorkoutType {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;

    @Column(length = 2000)
    private String description;

    @ManyToMany(mappedBy = "types")
    private Set<Workout> workouts = new HashSet<>();

    public WorkoutType() {}

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }

    public Set<Workout> getWorkouts() { return workouts; }
}