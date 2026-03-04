package com.example.uniclub10.request;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class SignUpRequest {
    private String fullName;

    @NotNull(message = "Password can't be null")
    @NotEmpty(message = "Password can't be empty")
    @Pattern(regexp = "")
    private String password;

    @NotNull(message = "Email can't be null")
    @NotEmpty(message = "Email can't be empty")
    @Email(message = "Wrong email format")
    private String email;
}
