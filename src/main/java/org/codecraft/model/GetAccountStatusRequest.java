package org.codecraft.model;

import jakarta.validation.constraints.AssertTrue;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.Pattern;
import org.jboss.resteasy.reactive.RestQuery;

public class GetAccountStatusRequest {

    @RestQuery
    @Email
    public String email;

    @RestQuery
    @Pattern(regexp = "^\\+[1-9]\\d{1,14}$")
    public String phoneNumber;

    @AssertTrue(message = "Query by email or phoneNumber required")
    public boolean hasEmailOrPhoneNumber() {
        return email != null || phoneNumber != null;
    }
}
