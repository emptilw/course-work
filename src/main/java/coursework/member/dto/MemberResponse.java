package coursework.member.dto;

import io.swagger.v3.oas.annotations.media.Schema;

public class MemberResponse {

    @Schema(description = "ID учасника", example = "1")
    private Long id;

    @Schema(description = "Ім'я учасника", example = "Анна")
    private String firstName;

    @Schema(description = "Прізвище учасника", example = "Коваль")
    private String lastName;

    @Schema(description = "Email учасника", example = "anna@gmail.com")
    private String email;

    @Schema(description = "Телефон", example = "+380501112233")
    private String phone;

    public MemberResponse() {}

    public MemberResponse(Long id,
                          String firstName,
                          String lastName,
                          String email,
                          String phone) {

        this.id = id;
        this.firstName = firstName;
        this.lastName = lastName;
        this.email = email;
        this.phone = phone;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getFirstName() {
        return firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public String getEmail() {
        return email;
    }

    public String getPhone() {
        return phone;
    }
}