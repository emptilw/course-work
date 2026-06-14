package coursework.workout.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.*;

import java.time.LocalDateTime;

public class WorkoutCreateRequest {

    @Schema(description = "Назва тренування", example = "Кардіо тренування")
    @NotBlank
    @Size(min = 2, max = 150)
    private String title;

    @Schema(description = "Опис тренування", example = "Інтенсивне кардіо на витривалість")
    @NotBlank
    @Size(min = 10, max = 2000)
    private String description;

    @Schema(description = "Дата тренування", example = "2026-06-14T18:00:00")
    @NotNull
    private LocalDateTime date;

    @Schema(description = "Тривалість у хвилинах", example = "60")
    @NotNull
    @Min(1)
    private Integer durationMinutes;

    public WorkoutCreateRequest() {}

    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }

    public LocalDateTime getDate() { return date; }
    public void setDate(LocalDateTime date) { this.date = date; }

    public Integer getDurationMinutes() { return durationMinutes; }
    public void setDurationMinutes(Integer durationMinutes) { this.durationMinutes = durationMinutes; }
}