package coursework.registration.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import coursework.registration.model.RegistrationStatus;

import java.time.LocalDateTime;

public class RegistrationResponse {

    @Schema(description = "ID реєстрації", example = "10")
    private Long id;

    @Schema(description = "Дата реєстрації", example = "2026-06-14T12:00:00")
    private LocalDateTime registrationDate;

    @Schema(description = "Статус", example = "ACTIVE")
    private RegistrationStatus status;

    @Schema(description = "ID учасника", example = "1")
    private Long memberId;

    @Schema(description = "ID тренування", example = "5")
    private Long workoutId;

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public LocalDateTime getRegistrationDate() { return registrationDate; }
    public void setRegistrationDate(LocalDateTime registrationDate) { this.registrationDate = registrationDate; }

    public RegistrationStatus getStatus() { return status; }
    public void setStatus(RegistrationStatus status) { this.status = status; }

    public Long getMemberId() { return memberId; }
    public void setMemberId(Long memberId) { this.memberId = memberId; }

    public Long getWorkoutId() { return workoutId; }
    public void setWorkoutId(Long workoutId) { this.workoutId = workoutId; }
}