package com.example.demo.Dto;

import java.math.BigDecimal;
import java.time.LocalDateTime;

import jakarta.validation.constraints.*;
import lombok.Data;

@Data
public class PrevisionMeteoDto {

    private Long id;

    @NotNull
    private LocalDateTime date;

    @NotNull
    @Digits(integer = 3, fraction = 2)
    @DecimalMin("-100.0")
    @DecimalMax("70.0")
    private BigDecimal temperatureMax;

    @NotNull
    @Digits(integer = 3, fraction = 2)
    @DecimalMin("-100.0")
    @DecimalMax("70.0")
    private BigDecimal temperatureMin;

    @NotNull
    @PositiveOrZero
    @Digits(integer = 6, fraction = 2)
    private BigDecimal pluiePrevue;

    @NotNull
    @PositiveOrZero
    @Digits(integer = 6, fraction = 2)
    private BigDecimal vent;

    private Long stationId;
}