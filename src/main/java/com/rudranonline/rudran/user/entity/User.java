package com.rudranonline.rudran.user.entity;

import com.rudranonline.rudran.user.AccountStatus;
import com.rudranonline.rudran.user.Role;
import jakarta.persistence.*;
import jakarta.validation.constraints.Email;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "users")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class User {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Email
    private String email;
    private String password;

    private String fatherName;

//    Address Details
    private String villageName;
    private String post;
    private String pin;
    private String district;

//    contact detail
    private String mobile;

//    Role
    @Enumerated(EnumType.STRING)
    private Role role;

    private AccountStatus AccountStatus;


}
