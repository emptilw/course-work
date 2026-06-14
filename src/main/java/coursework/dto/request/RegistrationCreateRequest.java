package coursework.dto.request;

import java.time.LocalDateTime;

public class RegistrationCreateRequest {

    private LocalDateTime registrationDate;
    private String status;

    public RegistrationCreateRequest() {}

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
