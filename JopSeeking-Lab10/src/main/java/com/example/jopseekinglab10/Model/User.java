package com.example.jopseekinglab10.Model;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Entity
public class User {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(columnDefinition = "varchar(50) not null")
    @NotEmpty(message = "Name must be filled")
    @Size(min = 5, message = "Name must be more than 4 characters")
    @Pattern(regexp = "^[A-Za-z ]+$", message = "Name must contain only characters")
    private String name;

    @Column(columnDefinition = "varchar(100) not null", unique = true)
    @NotEmpty(message = "Email must be filled")
    @Email(message = "Email must be valid")
    private String email;

    @Column(columnDefinition = "varchar(50) not null")
    @NotEmpty(message = "Password must be filled")
    private String password;

    @Column(columnDefinition = "int not null")
    @NotNull(message = "Age must be filled")
    @Min(value = 22, message = "Age must be more than 21")
    private Integer age;

    @Column(columnDefinition = "varchar(50) not null")
    @NotEmpty(message = "Role must be filled")
    private String role;
}

