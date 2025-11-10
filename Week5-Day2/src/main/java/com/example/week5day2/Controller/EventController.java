package com.example.week5day2.Controller;

import com.example.week5day2.API.ApiResponse;
import jakarta.validation.Valid;
import com.example.week5day2.Model.Event;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.Errors;
import org.springframework.web.bind.annotation.*;
import java.util.ArrayList;

@RestController
@RequestMapping("/api/v1/event")
public class EventController {

    ArrayList<Event> events = new ArrayList<>();

    @GetMapping("/get")
    public ArrayList<Event> getEvents() {
        return events;
    }

    @PostMapping("/add")
    public ResponseEntity<?> addEvent(@RequestBody @Valid Event event, Errors errors) {
        if (errors.hasErrors()) {
            String message = errors.getFieldError().getDefaultMessage();
            return ResponseEntity.status(400).body(new ApiResponse(message));
        }
        events.add(event);
        return ResponseEntity.status(200).body(new ApiResponse("The Event Is Added Successfully"));
    }

    @PutMapping("/update/{index}")
    public ResponseEntity<?> updateEvent(@PathVariable int index, @RequestBody @Valid Event event, Errors errors) {
        if (errors.hasErrors()) {
            String message = errors.getFieldError().getDefaultMessage();
            return ResponseEntity.status(400).body(new ApiResponse(message));
        }
        events.set(index, event);
        return ResponseEntity.status(200).body(new ApiResponse("The Event Is Updated Successfully"));
    }

    @DeleteMapping("/delete/{index}")
    public ResponseEntity<?> deleteEvent(@PathVariable int index) {
        events.remove(index);
        return ResponseEntity.status(200).body(new ApiResponse("The Event Is Deleted Successfully"));
    }

    @PutMapping("/update/capacity/{index}/{capacity}")
    public ResponseEntity<?> updateCapacity(@PathVariable int index, @PathVariable int capacity) {
        events.get(index).setCapacity(capacity);
        return ResponseEntity.status(200).body(new ApiResponse("The Event Capacity Is Updated Successfully"));
    }

    @GetMapping("/get/{id}")
    public ResponseEntity<?> getEventById(@PathVariable String id) {
        ArrayList<Event> found = new ArrayList<>();
        for (Event event : events) {
            if (event.getId().equalsIgnoreCase(id)) {
                found.add(event);
            }
            if (found.isEmpty()) {
                return ResponseEntity.status(400).body(new ApiResponse("There Is No Event With ID: " + id));
            }
        }
        return ResponseEntity.status(200).body(new ApiResponse("The Event With ID " + id + " is " + found));
    }
}
