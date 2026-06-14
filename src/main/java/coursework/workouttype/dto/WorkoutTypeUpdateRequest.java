package coursework.workouttype.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.*;

public class WorkoutTypeUpdateRequest {

    @Schema(description = "Назва типу тренування", example = "Силове")
    @NotBlank
    @Size(min = 2, max = 150)
    private String name;

    @Schema(description = "Опис типу тренування", example = "Тренування з вагами")
    @NotBlank
    @Size(min = 10, max = 2000)
    private String description;

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }
}