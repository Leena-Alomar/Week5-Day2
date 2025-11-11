package com.example.mondayweek5tracker.Model;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class Tracker {
    @NotNull(message = "ID cannot be Empty !")
    @Size(min = 3, message = "ID length must be more than 2")
    private String id;
    @NotNull(message = "Title cannot be Empty !")
    @Size(min = 8, message = "Title length must be more than 8")
    private String title;
    @NotNull(message = "Description cannot be Empty")
    @Size(min = 16, message = "Description length must be more than 15")
    private String description;
    private boolean status;
    @NotNull(message = "Company Name cannot be Empty")
    @Size(min = 7, message = "Company Name length must be more than 6")
    private String companyName;
}
