package com.example.jopseekinglab10.Model;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Entity
public class JobPost {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(columnDefinition = "varchar(100) not null")
    @NotEmpty(message = "Title must be filled")
    @Size(min = 5, message = "Title must be more than 4 characters")
    private String title;

    @Column(columnDefinition = "varchar(500) not null")
    @NotEmpty(message = "Description must be filled")
    private String description;

    @Column(columnDefinition = "varchar(100) not null")
    @NotEmpty(message = "Location must be filled")
    private String location;

    @Column(columnDefinition = "double not null")
    @NotNull(message = "Salary must be filled")
    @PositiveOrZero(message = "Salary must be a non-negative number")
    private Double salary;

    @Column(columnDefinition = "date not null")
    @NotNull(message = "Posting date must be filled")
    private LocalDate postingDate;
}

