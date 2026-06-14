package coursework.dto.response;

import java.time.LocalDateTime;

public class RegistrationResponse {

    private Long id;
    private LocalDateTime registrationDate;
    private String status;

    public RegistrationResponse() {}

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public LocalDateTime getRegistrationDate() {
        return registrationDate;
    }

    public void setRegistrationDate(LocalDateTime registrationDate) {
        this.registrationDate = registrationDate;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }
}
