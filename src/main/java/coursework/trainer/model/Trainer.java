package coursework.trainer.model;

import jakarta.persistence.*;
import coursework.workout.model.Workout;

import java.util.List;

@Entity
public class Trainer {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String firstName;
    private String lastName;
    private String specialization;
    private String email;

    @OneToMany(mappedBy = "trainer")
    private List<Workout> workouts;

    public Trainer() {
    }

    public Trainer(Long id, String firstName, String lastName, String specialization, String email) {
        this.id = id;
        this.firstName = firstName;
        this.lastName = lastName;
        this.specialization = specialization;
        this.email = email;
    }

    // ===== GETTERS =====

    public Long getId() {
        return id;
    }

    public String getFirstName() {
        return firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public String getSpecialization() {
        return specialization;
    }

    public String getEmail() {
        return email;
    }

    public List<Workout> getWorkouts() {
        return workouts;
    }

    // ===== SETTERS (ЭТОГО НЕ ХВАТАЛО) =====

    public void setId(Long id) {
        this.id = id;
    }

    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }

    public void setLastName(String lastName) {
        this.lastName = lastName;
    }

    public void setSpecialization(String specialization) {
        this.specialization = specialization;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public void setWorkouts(List<Workout> workouts) {
        this.workouts = workouts;
    }
}