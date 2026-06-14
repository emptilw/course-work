package coursework.workouttype.dto;

import io.swagger.v3.oas.annotations.media.Schema;

public class WorkoutTypeResponse {

    @Schema(description = "ID типу тренування", example = "1")
    private Long id;

    @Schema(description = "Назва", example = "Кардіо")
    private String name;

    @Schema(description = "Опис", example = "Аеробні тренування")
    private String description;

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }
}