package coursework.workouttype.service;

import coursework.workouttype.dto.WorkoutTypeCreateRequest;
import coursework.workouttype.dto.WorkoutTypeResponse;
import coursework.workouttype.dto.WorkoutTypeUpdateRequest;
import org.springframework.stereotype.Service;
import coursework.workouttype.dto.*;
import coursework.workouttype.model.WorkoutType;
import coursework.workouttype.repository.WorkoutTypeRepository;

import java.util.List;

@Service
public class WorkoutTypeService {

    private final WorkoutTypeRepository repository;

    public WorkoutTypeService(WorkoutTypeRepository repository) {
        this.repository = repository;
    }

    // CREATE
    public WorkoutTypeResponse create(WorkoutTypeCreateRequest request) {

        WorkoutType type = new WorkoutType();
        type.setName(request.getName());
        type.setDescription(request.getDescription());

        return map(repository.save(type));
    }

    // GET ALL
    public List<WorkoutTypeResponse> getAll() {
        return repository.findAll()
                .stream()
                .map(this::map)
                .toList();
    }

    // GET BY ID
    public WorkoutTypeResponse getById(Long id) {
        return repository.findById(id)
                .map(this::map)
                .orElse(null);
    }

    // UPDATE
    public WorkoutTypeResponse update(Long id, WorkoutTypeUpdateRequest request) {

        WorkoutType type = repository.findById(id)
                .orElseThrow();

        type.setName(request.getName());
        type.setDescription(request.getDescription());

        return map(repository.save(type));
    }

    // DELETE
    public void delete(Long id) {
        repository.deleteById(id);
    }

    private WorkoutTypeResponse map(WorkoutType t) {
        WorkoutTypeResponse dto = new WorkoutTypeResponse();

        dto.setId(t.getId());
        dto.setName(t.getName());
        dto.setDescription(t.getDescription());

        return dto;
    }
}