package coursework.workout.dto;

import io.swagger.v3.oas.annotations.media.Schema;

import java.time.LocalDateTime;

public class WorkoutResponse {

    @Schema(description = "ID тренування", example = "1")
    private Long id;

    @Schema(description = "Назва тренування", example = "Кардіо тренування")
    private String title;

    @Schema(description = "Опис", example = "Інтенсивне кардіо")
    private String description;

    @Schema(description = "Дата", example = "2026-06-14T18:00:00")
    private LocalDateTime date;

    @Schema(description = "Тривалість (хв)", example = "60")
    private Integer durationMinutes;

    public WorkoutResponse() {}

    public WorkoutResponse(Long id,
                           String title,
                           String description,
                           LocalDateTime date,
                           Integer durationMinutes) {
        this.id = id;
        this.title = title;
        this.description = description;
        this.date = date;
        this.durationMinutes = durationMinutes;
    }

    public Long getId() { return id; }
    public String getTitle() { return title; }
    public String getDescription() { return description; }
    public LocalDateTime getDate() { return date; }
    public Integer getDurationMinutes() { return durationMinutes; }
}