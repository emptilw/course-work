package coursework.registration.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotNull;
import coursework.registration.model.RegistrationStatus;

import java.time.LocalDateTime;

public class RegistrationCreateRequest {

    @Schema(description = "Дата реєстрації", example = "2026-06-14T12:00:00")
    @NotNull
    private LocalDateTime registrationDate;

    @Schema(description = "Статус реєстрації", example = "ACTIVE")
    @NotNull
    private RegistrationStatus status;

    @Schema(description = "ID учасника", example = "1")
    @NotNull
    private Long memberId;

    @Schema(description = "ID тренування", example = "5")
    @NotNull
    private Long workoutId;

    public LocalDateTime getRegistrationDate() { return registrationDate; }
    public void setRegistrationDate(LocalDateTime registrationDate) { this.registrationDate = registrationDate; }

    public RegistrationStatus getStatus() { return status; }
    public void setStatus(RegistrationStatus status) { this.status = status; }

    public Long getMemberId() { return memberId; }
    public void setMemberId(Long memberId) { this.memberId = memberId; }

    public Long getWorkoutId() { return workoutId; }
    public void setWorkoutId(Long workoutId) { this.workoutId = workoutId; }
}