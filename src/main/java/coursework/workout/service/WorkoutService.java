package coursework.workout.service;

import org.springframework.stereotype.Service;
import coursework.exception.ResourceNotFoundException;
import coursework.workout.dto.WorkoutCreateRequest;
import coursework.workout.dto.WorkoutResponse;
import coursework.workout.dto.WorkoutUpdateRequest;
import coursework.workout.model.Workout;
import coursework.workout.repository.WorkoutRepository;
import coursework.member.model.Member;

import java.util.List;
import java.util.Set;

@Service
public class WorkoutService {

    private final WorkoutRepository workoutRepository;

    public WorkoutService(WorkoutRepository workoutRepository) {
        this.workoutRepository = workoutRepository;
    }

    // CREATE
    public WorkoutResponse create(WorkoutCreateRequest request) {

        Workout workout = new Workout();
        workout.setTitle(request.getTitle());
        workout.setDescription(request.getDescription());
        workout.setDate(request.getDate());
        workout.setDurationMinutes(request.getDurationMinutes());

        Workout saved = workoutRepository.save(workout);

        return toResponse(saved);
    }

    // GET ALL
    public List<WorkoutResponse> getAll() {
        return workoutRepository.findAll()
                .stream()
                .map(this::toResponse)
                .toList();
    }

    // GET BY ID
    public WorkoutResponse getById(Long id) {

        Workout workout = workoutRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Workout not found"));

        return toResponse(workout);
    }

    // UPDATE
    public WorkoutResponse update(Long id, WorkoutUpdateRequest request) {

        Workout workout = workoutRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Workout not found"));

        workout.setTitle(request.getTitle());
        workout.setDescription(request.getDescription());
        workout.setDate(request.getDate());
        workout.setDurationMinutes(request.getDurationMinutes());

        Workout updated = workoutRepository.save(workout);

        return toResponse(updated);
    }

    // DELETE
    public void delete(Long id) {

        if (!workoutRepository.existsById(id)) {
            throw new ResourceNotFoundException("Workout not found");
        }

        workoutRepository.deleteById(id);
    }

    // BY TRAINER
    public List<WorkoutResponse> getByTrainer(Long trainerId) {

        return workoutRepository.findAll()
                .stream()
                .filter(w -> w.getTrainer() != null &&
                        w.getTrainer().getId().equals(trainerId))
                .map(this::toResponse)
                .toList();
    }

    // MEMBERS OF WORKOUT
    public Set<Member> getMembers(Long workoutId) {

        Workout workout = workoutRepository.findById(workoutId)
                .orElseThrow(() -> new ResourceNotFoundException("Workout not found"));

        return workout.getMembers();
    }

    // MAPPER
    private WorkoutResponse toResponse(Workout workout) {

        return new WorkoutResponse(
                workout.getId(),
                workout.getTitle(),
                workout.getDescription(),
                workout.getDate(),
                workout.getDurationMinutes()
        );
    }
}