package org.codecraft.model;

import jakarta.validation.constraints.*;

import java.time.LocalDate;


public class RegisterUserAccountRequest {

    @NotBlank
    public String firstName;

    public String middleName;

    @NotBlank
    public String paternalLastName;

    public String maternalLastName;

    @Pattern(regexp = "^\\+[1-9]\\d{1,14}$")
    public String phoneNumber;

    @NotNull
    public LocalDate dateOfBirth;

    @Email
    public String email;

    @AssertTrue
    public boolean hasEmailOrPhoneNumber() {
        return email != null || phoneNumber != null;
    }
}
