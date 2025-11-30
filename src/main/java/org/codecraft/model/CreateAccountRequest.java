package org.codecraft.model;

import jakarta.validation.constraints.AssertTrue;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;

public class CreateAccountRequest {

    @Email
    public String email;

    @Pattern(regexp = "^\\+[1-9]\\d{1,14}$")
    public String phoneNumber;

    @NotBlank
    public String firstName;

    @NotBlank
    public String lastName;

    @AssertTrue(message = "Must provide either a valid email or a valid phone number to sign up.")
    public boolean hasEmailOrPhoneNumber() {
        return email != null || phoneNumber != null;
    }
}
