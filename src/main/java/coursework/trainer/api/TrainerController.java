package coursework.trainer.api;

import coursework.trainer.dto.TrainerCreateRequest;
import coursework.trainer.dto.TrainerResponse;
import coursework.trainer.dto.TrainerUpdateRequest;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import coursework.trainer.dto.*;
import coursework.trainer.service.TrainerService;
import coursework.workout.model.Workout;

import java.util.List;

@Tag(name = "Тренери", description = "Управління тренерами у фітнес-системі")
@RestController
@RequestMapping("/trainers")
public class TrainerController {

    private final TrainerService service;

    public TrainerController(TrainerService service) {
        this.service = service;
    }

    @Operation(summary = "Створити тренера")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Тренера створено"),
            @ApiResponse(responseCode = "409", description = "Email вже існує")
    })
    @PostMapping
    public ResponseEntity<TrainerResponse> create(@Valid @RequestBody TrainerCreateRequest request) {
        return ResponseEntity.ok(service.create(request));
    }

    @Operation(summary = "Отримати всіх тренерів")
    @ApiResponse(responseCode = "200", description = "Список тренерів отримано")
    @GetMapping
    public ResponseEntity<List<TrainerResponse>> getAll() {
        return ResponseEntity.ok(service.findAll());
    }

    @Operation(summary = "Отримати тренера за ID")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Тренера знайдено"),
            @ApiResponse(responseCode = "404", description = "Тренера не знайдено")
    })
    @GetMapping("/{id}")
    public ResponseEntity<TrainerResponse> getById(@PathVariable Long id) {
        return ResponseEntity.ok(service.findById(id));
    }

    @Operation(summary = "Оновити тренера")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Тренера оновлено"),
            @ApiResponse(responseCode = "404", description = "Тренера не знайдено")
    })
    @PutMapping("/{id}")
    public ResponseEntity<TrainerResponse> update(
            @PathVariable Long id,
            @Valid @RequestBody TrainerUpdateRequest request) {

        return ResponseEntity.ok(service.update(id, request));
    }

    @Operation(summary = "Видалити тренера")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Тренера видалено"),
            @ApiResponse(responseCode = "404", description = "Тренера не знайдено")
    })
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        service.delete(id);
        return ResponseEntity.ok().build();
    }

    @Operation(summary = "Отримати тренування тренера")
    @ApiResponse(responseCode = "200", description = "Тренування отримано")
    @GetMapping("/{id}/workouts")
    public ResponseEntity<List<Workout>> getWorkouts(@PathVariable Long id) {
        return ResponseEntity.ok(service.getWorkouts(id));
    }
}