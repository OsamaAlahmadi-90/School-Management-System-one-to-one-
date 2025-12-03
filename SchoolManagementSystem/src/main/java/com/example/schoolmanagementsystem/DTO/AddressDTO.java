package com.example.schoolmanagementsystem.DTO;

import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class AddressDTO {

    @NotNull
    private Integer teacher_id;

    @NotEmpty(message = "street cannot be empty")
    @Size(min = 5, max = 30,message = "street must be between 4 and 31")
    private String street;

    @NotNull(message = "Age cannot be null")
    private Integer buildingNumber;

}
