package com.example.demo.dto.request;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class BookUpdateStockDTO {

    @NotNull(message = "Stock không được để trống")
    @Min(value = 0, message = "Stock must be a non-negative integer.")
    private Integer stock;
}