package coursework.workout.api;

import coursework.workout.dto.WorkoutCreateRequest;
import coursework.workout.dto.WorkoutResponse;
import coursework.workout.dto.WorkoutUpdateRequest;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import coursework.member.model.Member;
import coursework.workout.dto.*;
import coursework.workout.service.WorkoutService;

import java.util.List;
import java.util.Set;

@Tag(name = "Тренування", description = "Управління тренуваннями")
@RestController
@RequestMapping("/workouts")
public class WorkoutController {

    private final WorkoutService workoutService;

    public WorkoutController(WorkoutService workoutService) {
        this.workoutService = workoutService;
    }

    @Operation(summary = "Створити тренування")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Тренування створено"),
            @ApiResponse(responseCode = "404", description = "Тренер не знайдений")
    })
    @PostMapping
    public ResponseEntity<WorkoutResponse> create(@Valid @RequestBody WorkoutCreateRequest request) {
        return ResponseEntity.ok(workoutService.create(request));
    }

    @Operation(summary = "Отримати всі тренування")
    @ApiResponse(responseCode = "200", description = "Список тренувань")
    @GetMapping
    public ResponseEntity<List<WorkoutResponse>> getAll() {
        return ResponseEntity.ok(workoutService.getAll());
    }

    @Operation(summary = "Отримати тренування за ID")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Знайдено"),
            @ApiResponse(responseCode = "404", description = "Не знайдено")
    })
    @GetMapping("/{id}")
    public ResponseEntity<WorkoutResponse> getById(@PathVariable Long id) {
        return ResponseEntity.ok(workoutService.getById(id));
    }

    @Operation(summary = "Оновити тренування")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Оновлено"),
            @ApiResponse(responseCode = "404", description = "Не знайдено")
    })
    @PutMapping("/{id}")
    public ResponseEntity<WorkoutResponse> update(
            @PathVariable Long id,
            @Valid @RequestBody WorkoutUpdateRequest request) {

        return ResponseEntity.ok(workoutService.update(id, request));
    }

    @Operation(summary = "Видалити тренування")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Видалено"),
            @ApiResponse(responseCode = "404", description = "Не знайдено")
    })
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        workoutService.delete(id);
        return ResponseEntity.ok().build();
    }

    @Operation(summary = "Отримати тренування по тренеру")
    @ApiResponse(responseCode = "200", description = "Список тренувань")
    @GetMapping("/trainer/{trainerId}")
    public ResponseEntity<List<WorkoutResponse>> getByTrainer(@PathVariable Long trainerId) {
        return ResponseEntity.ok(workoutService.getByTrainer(trainerId));
    }

    @Operation(summary = "Отримати учасників тренування")
    @ApiResponse(responseCode = "200", description = "Список учасників")
    @GetMapping("/{id}/members")
    public ResponseEntity<Set<Member>> getMembers(@PathVariable Long id) {
        return ResponseEntity.ok(workoutService.getMembers(id));
    }
}