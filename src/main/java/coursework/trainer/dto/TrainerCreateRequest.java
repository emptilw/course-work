package coursework.trainer.dto;

import jakarta.validation.constraints.*;
import io.swagger.v3.oas.annotations.media.Schema;

public class TrainerCreateRequest {

    @Schema(
            description = "Ім'я тренера",
            example = "Олександр",
            requiredMode = Schema.RequiredMode.REQUIRED
    )
    @NotBlank
    @Size(min = 2, max = 50)
    public String firstName;

    @Schema(
            description = "Прізвище тренера",
            example = "Іваненко",
            requiredMode = Schema.RequiredMode.REQUIRED
    )
    @NotBlank
    @Size(min = 2, max = 50)
    public String lastName;

    @Schema(
            description = "Спеціалізація тренера",
            example = "Fitness / Yoga",
            requiredMode = Schema.RequiredMode.REQUIRED
    )
    @NotBlank
    @Size(min = 2, max = 150)
    public String specialization;

    @Schema(
            description = "Email тренера (унікальний)",
            example = "alex@gmail.com",
            requiredMode = Schema.RequiredMode.REQUIRED
    )
    @NotBlank
    @Email
    @Size(max = 100)
    public String email;
}
