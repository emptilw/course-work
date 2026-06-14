package coursework.trainer.dto;

import io.swagger.v3.oas.annotations.media.Schema;

public class TrainerResponse {

    @Schema(example = "1")
    public Long id;

    @Schema(example = "Олександр")
    public String firstName;

    @Schema(example = "Іваненко")
    public String lastName;

    @Schema(example = "Fitness")
    public String specialization;

    @Schema(example = "trainer@gmail.com")
    public String email;
}