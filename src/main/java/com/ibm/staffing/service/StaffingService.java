package com.ibm.staffing.service;

import java.util.List;
import java.util.Map;

import org.springframework.web.multipart.MultipartFile;

import com.ibm.staffing.entity.Candidate;

public interface StaffingService {
    List<Candidate> findAllCandidates();

    Candidate createCandidate(Candidate candidate, MultipartFile resume);

    Candidate findCandidateByEmailId(String emailId);

    Map<String, Long> getStatusCount();

    Candidate updateCandidate(Candidate candidate, MultipartFile resume);

    void deleteCandidate(String emailId);
}