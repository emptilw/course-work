package coursework.workouttype.api;

import coursework.workouttype.dto.WorkoutTypeCreateRequest;
import coursework.workouttype.dto.WorkoutTypeResponse;
import coursework.workouttype.dto.WorkoutTypeUpdateRequest;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import coursework.workouttype.dto.*;
import coursework.workouttype.service.WorkoutTypeService;

import java.util.List;

@RestController
@RequestMapping("/workout-types")
public class WorkoutTypeController {

    private final WorkoutTypeService service;

    public WorkoutTypeController(WorkoutTypeService service) {
        this.service = service;
    }

    // CREATE
    @PostMapping
    public ResponseEntity<WorkoutTypeResponse> create(
            @Valid @RequestBody WorkoutTypeCreateRequest request) {
        return ResponseEntity.ok(service.create(request));
    }

    // GET ALL
    @GetMapping
    public ResponseEntity<List<WorkoutTypeResponse>> getAll() {
        return ResponseEntity.ok(service.getAll());
    }

    // GET BY ID
    @GetMapping("/{id}")
    public ResponseEntity<WorkoutTypeResponse> getById(@PathVariable Long id) {
        WorkoutTypeResponse res = service.getById(id);
        return res != null
                ? ResponseEntity.ok(res)
                : ResponseEntity.notFound().build();
    }

    // UPDATE
    @PutMapping("/{id}")
    public ResponseEntity<WorkoutTypeResponse> update(
            @PathVariable Long id,
            @Valid @RequestBody WorkoutTypeUpdateRequest request) {
        return ResponseEntity.ok(service.update(id, request));
    }

    // DELETE
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        service.delete(id);
        return ResponseEntity.ok().build();
    }
}