package com.ibm.staffing.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import com.ibm.staffing.entity.Candidate;

@Repository
public interface StaffingRepository extends JpaRepository<Candidate, Long> {
    
    List<Candidate> findAllByOrderByIdAsc();
    
    Optional<Candidate> findByEmailId(String emailId);
    
    void deleteByEmailId(String emailId);
    
    @Query("SELECT c.status, COUNT(c) FROM Candidate c GROUP BY c.status")
    List<Object[]> getStatusCount();
}