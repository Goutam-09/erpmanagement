package com.sarvika.erpmanagement.dto.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Setter
@Getter
@AllArgsConstructor
@NoArgsConstructor
public class ProductRequest {

    private Long id;
    
    @NotBlank(message = "Product name is required !")
    @Size(max = 50, message = "Product name cannot exceed 50 characters")
    private String name;

    @NotBlank(message = "Description is required !")
    @Size(max = 100, message = "Description cannot exceed 100 characters")
    private String description;

    @NotNull(message = "Price is required!")
    @Positive(message = "Price must be greater than 0")
    private Double price;
}
