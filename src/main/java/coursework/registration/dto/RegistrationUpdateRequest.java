package coursework.registration.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotNull;
import coursework.registration.model.RegistrationStatus;

import java.time.LocalDateTime;

public class RegistrationUpdateRequest {

    @Schema(description = "Дата реєстрації", example = "2026-06-14T12:00:00")
    @NotNull
    private LocalDateTime registrationDate;

    @Schema(description = "Статус реєстрації", example = "CANCELLED")
    @NotNull
    private RegistrationStatus status;

    public LocalDateTime getRegistrationDate() { return registrationDate; }
    public void setRegistrationDate(LocalDateTime registrationDate) { this.registrationDate = registrationDate; }

    public RegistrationStatus getStatus() { return status; }
    public void setStatus(RegistrationStatus status) { this.status = status; }
}