package com.example.schoolmanagementsystem.Model;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import lombok.*;

@Entity
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
public class Teacher {

    @Id
    @GeneratedValue (strategy = GenerationType.IDENTITY)
    private Integer id;


    @NotEmpty(message = "name cannot be empty")
    @Size(min = 5, max = 30,message = "name must be between 4 and 31")
    @Column(columnDefinition = "varchar(30) not null")
    private String name;

    @NotNull(message = "Age cannot be null")
    @Min(value = 18, message = "age must be 18 or older")
    @Column(columnDefinition = "int not null")
    private Integer age;

    @NotEmpty(message = "Email cannot be empty")
    @Size(min = 5, max = 30,message = "Email must be between 4 and 31")
    @Email(message = "A valid email is required")
    @Column(columnDefinition = "varchar(30) not null")
    private String email;

    @NotNull(message = "Salary cannot be null")
    @Column(columnDefinition = "Double not null")
    private Double Salary;


    @OneToOne(cascade = CascadeType.ALL,mappedBy = "teacher")
    @PrimaryKeyJoinColumn
    private Address address;
}
