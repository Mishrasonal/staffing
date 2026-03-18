package com.ibm.staffing.service;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.web.server.ResponseStatusException;

import com.ibm.staffing.entity.Candidate;
import com.ibm.staffing.repository.StaffingRepository;

import java.io.IOException;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
@Transactional
public class StaffingServiceImpl implements StaffingService {

    private final StaffingRepository staffingRepository;

    public StaffingServiceImpl(StaffingRepository staffingRepository) {
        this.staffingRepository = staffingRepository;
    }

    @Transactional(readOnly = true)
    @Override
    public List<Candidate> findAllCandidates() {
        return staffingRepository.findAllByOrderByIdAsc();
    }

    @Override
    public Candidate createCandidate(Candidate user, MultipartFile resume) {
        user.setId(null);
        if (resume != null && !resume.isEmpty()) {
            try {
                user.setCandidateResume(resume.getBytes());
            } catch (IOException e) {
                throw new RuntimeException("Error reading resume file", e);
            }
        }
        return staffingRepository.save(user);
    }

    @Transactional(readOnly = true)
    @Override
    public Candidate findCandidateByEmailId(String emailId) {
            return staffingRepository.findByEmailId(emailId)
                .orElseThrow(() ->
                        new ResponseStatusException(HttpStatus.NOT_FOUND,
                                "Candidate not found with email ID: " + emailId));
    }

    @Override
    public Candidate updateCandidate(Candidate candidate, MultipartFile resume) {

        Candidate existing = staffingRepository.findByEmailId(candidate.getEmailId())
                .orElseThrow(() ->
                        new ResponseStatusException(HttpStatus.NOT_FOUND,
                                "Candidate not found with email ID: " + candidate.getEmailId()));

        existing.setCaptive(candidate.getCaptive());
        existing.setCandidateName(candidate.getCandidateName());
        existing.setJrssPrimary(candidate.getJrssPrimary());
        existing.setEmailId(candidate.getEmailId());
        existing.setPanelistName(candidate.getPanelistName());
        existing.setProfileReceivedDate(candidate.getProfileReceivedDate());
        existing.setTechnicalEvaluationDate(candidate.getTechnicalEvaluationDate());
        existing.setProgress(candidate.getProgress());
        existing.setStatus(candidate.getStatus());
        existing.setLocation(candidate.getLocation());
        existing.setComments(candidate.getComments());

        if (resume != null && !resume.isEmpty()) {
            try {
                existing.setCandidateResume(resume.getBytes());
            } catch (IOException e) {
                throw new ResponseStatusException(
                        HttpStatus.BAD_REQUEST,
                        "Error reading resume file", e
                );
            }
        }

        return staffingRepository.save(existing);
    }

    @Override
    public void deleteCandidate(String emailId) {

        if (staffingRepository.findByEmailId(emailId) == null) {
            throw new ResponseStatusException(
                    HttpStatus.NOT_FOUND,
                    "Candidate not found with email ID: " + emailId
            );
        }

        staffingRepository.deleteByEmailId(emailId);
    }

    @Override
    public Map<String, Long> getStatusCount() {
        List<Object[]> rows = staffingRepository.getStatusCount();

        Map<String, Long> map = new HashMap<>();
        map.put("selected", 0L);
        map.put("rejected", 0L);
        map.put("in progress", 0L);

        for (Object[] row : rows) {
            String status = (String) row[0];
            Long count = ((Number) row[1]).longValue();
            map.put(status.toLowerCase(), count);
        }

        return map;
    }
}