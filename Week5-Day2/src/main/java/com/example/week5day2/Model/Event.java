package com.example.week5day2.Model;

import com.fasterxml.jackson.annotation.JsonFormat;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Data;

import java.time.LocalDate;

@Data
@AllArgsConstructor
public class Event {

    @NotNull(message = "ID cannot be Empty !")
    @Size(min = 3, message = "ID length must be more than 2")
    private String id;

    @NotNull(message = "Description cannot be Empty")
    @Size(min = 16, message = "Description length must be more than 15")
    private String description;

    @NotNull(message = "Capacity cannot be Null")
    @Min(value = 26, message = "Capacity must be more than 25")
    private Integer capacity;

    @JsonFormat(pattern = "yyyy-MM-dd")
    private LocalDate startDate;

    @JsonFormat(pattern = "yyyy-MM-dd")
    private LocalDate endDate;
}
