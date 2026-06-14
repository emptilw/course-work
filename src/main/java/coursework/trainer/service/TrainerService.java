package coursework.trainer.service;

import coursework.trainer.dto.TrainerCreateRequest;
import coursework.trainer.dto.TrainerResponse;
import coursework.trainer.dto.TrainerUpdateRequest;
import org.springframework.stereotype.Service;
import coursework.trainer.dto.*;
import coursework.trainer.model.Trainer;
import coursework.trainer.repository.TrainerRepository;
import coursework.workout.model.Workout;
import coursework.exception.ResourceNotFoundException;

import java.util.List;

@Service
public class TrainerService {

    private final TrainerRepository repository;

    public TrainerService(TrainerRepository repository) {
        this.repository = repository;
    }

    // =========================
    // CREATE
    // =========================
    public TrainerResponse create(TrainerCreateRequest request) {

        Trainer trainer = new Trainer();
        trainer.setFirstName(request.firstName);
        trainer.setLastName(request.lastName);
        trainer.setSpecialization(request.specialization);
        trainer.setEmail(request.email);

        Trainer saved = repository.save(trainer);

        return mapToResponse(saved);
    }

    // =========================
    // GET ALL
    // =========================
    public List<TrainerResponse> findAll() {
        return repository.findAll()
                .stream()
                .map(this::mapToResponse)
                .toList();
    }

    // =========================
    // GET BY ID
    // =========================
    public TrainerResponse findById(Long id) {
        Trainer trainer = repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Trainer not found with id: " + id));

        return mapToResponse(trainer);
    }

    // =========================
    // UPDATE
    // =========================
    public TrainerResponse update(Long id, TrainerUpdateRequest request) {

        Trainer trainer = repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Trainer not found with id: " + id));

        trainer.setFirstName(request.firstName);
        trainer.setLastName(request.lastName);
        trainer.setSpecialization(request.specialization);
        trainer.setEmail(request.email);

        Trainer updated = repository.save(trainer);

        return mapToResponse(updated);
    }

    // =========================
    // DELETE
    // =========================
    public void delete(Long id) {
        if (!repository.existsById(id)) {
            throw new ResourceNotFoundException("Trainer not found with id: " + id);
        }
        repository.deleteById(id);
    }

    // =========================
    // GET WORKOUTS
    // =========================
    public List<Workout> getWorkouts(Long id) {

        Trainer trainer = repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Trainer not found with id: " + id));

        return trainer.getWorkouts();
    }

    // =========================
    // MAPPER (Entity -> DTO)
    // =========================
    private TrainerResponse mapToResponse(Trainer trainer) {
        TrainerResponse response = new TrainerResponse();

        response.id = trainer.getId();
        response.firstName = trainer.getFirstName();
        response.lastName = trainer.getLastName();
        response.specialization = trainer.getSpecialization();
        response.email = trainer.getEmail();

        return response;
    }
}