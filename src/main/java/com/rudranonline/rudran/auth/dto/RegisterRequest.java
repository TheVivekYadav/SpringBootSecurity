package com.rudranonline.rudran.auth.dto;

import com.rudranonline.rudran.user.Role;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import lombok.*;

@Getter
@Setter
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class RegisterRequest {

    @NotBlank(message = "Email is required")
    @Email(message = "Invalid email")
    private String email;

    @NotBlank(message = "District is required")
    private String district;

    @NotBlank(message = "Father Name is required")
    private String fatherName;

    @NotBlank(message = "Mobile number is required")
    private String mobile;

    @NotBlank(message = "Pin is required")
    private String pin;

    @NotBlank(message = "Post is required")
    private String post;

    @NotBlank(message = "Village name is required")
    private String villageName;
}
