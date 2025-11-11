package com.example.mondayweek5tracker.Controller;

import com.example.mondayweek5tracker.API.ApiResponse;
import com.example.mondayweek5tracker.Model.Tracker;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.Errors;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
@RestController
@RequestMapping("/api/v1/tracker")
public class TrackerController {

    ArrayList<Tracker> trackers = new ArrayList<>();

    @GetMapping("/get")
    public ResponseEntity<?> getTracker() {
        return ResponseEntity.status(200).body(trackers);
    }

    @PostMapping("/add")
    public ResponseEntity<?> addTracker(@RequestBody @Valid Tracker tracker, Errors errors) {
        if (errors.hasErrors()) {
            String message = errors.getFieldError().getDefaultMessage();
            return ResponseEntity.status(400).body(new ApiResponse(message));
        }
        trackers.add(tracker);
        return ResponseEntity.status(200).body(new ApiResponse("The Project System Is Added Successfully"));
    }

    @PutMapping("/update/{index}")
    public ResponseEntity<?> updateTracker(@PathVariable int index, @RequestBody @Valid Tracker tracker, Errors errors) {
        if (errors.hasErrors()) {
            String message = errors.getFieldError().getDefaultMessage();
            return ResponseEntity.status(400).body(new ApiResponse(message));
        }
        trackers.set(index, tracker);
        return ResponseEntity.status(200).body(new ApiResponse("The Project Is Updated Successfully"));
    }

    @DeleteMapping("/delete/{index}")
    public ResponseEntity<?> deleteTracker(@PathVariable int index) {
        trackers.remove(index);
        return ResponseEntity.status(200).body(new ApiResponse("The Project Is Deleted Successfully"));
    }

    @PutMapping("/update/status/{index}")
    public ResponseEntity<?> updateStatus(@PathVariable int index) {
        boolean currentStatus = trackers.get(index).isStatus();

        if (currentStatus) {
            trackers.get(index).setStatus(false);
        } else if (!currentStatus) {
            trackers.get(index).setStatus(true);
        }

        return ResponseEntity.status(200).body(new ApiResponse("The Status Is Updated Successfully"));
    }

    @GetMapping("/get/title/{title}")
    public ResponseEntity<?> getTitle(@PathVariable String title) {
        for (Tracker tr : trackers) {
            if (tr.getTitle().equalsIgnoreCase(title)) {
                return ResponseEntity.status(200).body(new ApiResponse("The Title: " + tr.getTitle() + " Is Found!"));
            }
        }
        return ResponseEntity.status(400).body(new ApiResponse("Title Not Found"));
    }

    @GetMapping("/get/company/{companyName}")
    public ResponseEntity<?> getCompanyName(@PathVariable String companyName) {
        for (Tracker t : trackers) {
            if (t.getCompanyName().equalsIgnoreCase(companyName)) {
                return ResponseEntity.status(200).body(new ApiResponse("The Company Name: " + t.getCompanyName() + " Is Found!"));
            }
        }
        return ResponseEntity.status(400).body(new ApiResponse("Company Name Not Found"));
    }
}