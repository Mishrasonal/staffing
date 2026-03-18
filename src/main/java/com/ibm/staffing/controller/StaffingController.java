package com.ibm.staffing.controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import com.ibm.staffing.entity.Candidate;
import com.ibm.staffing.response.ApiResponse;
import com.ibm.staffing.service.StaffingService;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api")
public class StaffingController {

    private final StaffingService staffingService;

    public StaffingController(StaffingService staffingService) {
        this.staffingService = staffingService;
    }

    @GetMapping("/findAllCandidates")
    public ResponseEntity<ApiResponse<List<Candidate>>> findAllCandidates() {
        List<Candidate> candidates = staffingService.findAllCandidates();

        return ResponseEntity.ok(
                ApiResponse.<List<Candidate>>builder()
                        .data(candidates)
                        .timestamp(LocalDateTime.now())
                        .build()
        );
    }

    @GetMapping("/findCandidate")
    public ResponseEntity<ApiResponse<Candidate>> getCandidateByEmailId(@RequestParam String emailId) {
        Candidate candidate = staffingService.findCandidateByEmailId(emailId);

        return ResponseEntity.ok(
                ApiResponse.<Candidate>builder()
                        .message("Candidate fetched successfully")
                        .data(candidate)
                        .timestamp(LocalDateTime.now())
                        .build()
        );
    }

    @PostMapping(value = "/createCandidate", consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    public ResponseEntity<ApiResponse<Candidate>> createCandidate(
            @RequestPart("candidate") Candidate candidate,
            @RequestPart(value = "resume", required = false) MultipartFile resume) {

        staffingService.createCandidate(candidate, resume);

        return ResponseEntity.status(HttpStatus.CREATED)
                .body(
                        ApiResponse.<Candidate>builder()
                                .message("Candidate created successfully")
                                .timestamp(LocalDateTime.now())
                                .build()
                );
    }

    @PutMapping(value = "/updateCandidate", consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    public ResponseEntity<ApiResponse<Candidate>> updateCandidate(
            @RequestPart("candidate") Candidate candidate,
            @RequestPart(value = "resume", required = false) MultipartFile resume) {

        staffingService.updateCandidate(candidate, resume);

        return ResponseEntity.ok(
                ApiResponse.<Candidate>builder()
                        .message("Candidate updated successfully")
                        .timestamp(LocalDateTime.now())
                        .build()
        );
    }

    @DeleteMapping("/deleteCandidate")
    public ResponseEntity<ApiResponse<String>> delete(@RequestParam String emailId) {

        staffingService.deleteCandidate(emailId);

        return ResponseEntity.ok(
                ApiResponse.<String>builder()
                        .message("Candidate deleted successfully")
                        .timestamp(LocalDateTime.now())
                        .build()
        );
    }

    @GetMapping("/getStatusCount")
    public ResponseEntity<ApiResponse<Object>> getCandidateStatusCount() {

        Map<String, Long> statusCounts = staffingService.getStatusCount();
        return ResponseEntity.ok(
                ApiResponse.<Object>builder()
                        .data(statusCounts)
                        .timestamp(LocalDateTime.now())
                        .build()
        );
    }

}