package coursework.trainer.dto;

import jakarta.validation.constraints.*;
import io.swagger.v3.oas.annotations.media.Schema;

public class TrainerUpdateRequest {

    @Schema(
            description = "Ім'я тренера",
            example = "Олександр"
    )
    @NotBlank
    @Size(min = 2, max = 50)
    public String firstName;

    @Schema(
            description = "Прізвище тренера",
            example = "Іваненко"
    )
    @NotBlank
    @Size(min = 2, max = 50)
    public String lastName;

    @Schema(
            description = "Спеціалізація тренера",
            example = "Fitness / Yoga"
    )
    @NotBlank
    @Size(min = 2, max = 150)
    public String specialization;

    @Schema(
            description = "Email тренера",
            example = "alex@gmail.com"
    )
    @NotBlank
    @Email
    @Size(max = 100)
    public String email;
}
