package com.ibm.staffing.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDate;

@Entity
@Table(name = "candidate")
@Getter
@Setter
public class Candidate {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String captive;

    @Column(name = "candidate_name", nullable = false)
    private String candidateName;

    @Column(name = "jrss_primary")
    private String jrssPrimary;

    @Column(name = "panelist_name")
    private String panelistName;

    @Column(name = "email_id")
    private String emailId;

    @Column(name = "profile_received_date")
    private LocalDate profileReceivedDate;

    @Column(name = "technical_evaluation_date")
    private LocalDate technicalEvaluationDate;

    private String progress;
    private String status;
    private String location;

    @Column(columnDefinition = "TEXT")
    private String comments;

    @Column(name = "resume")
    private byte[] candidateResume;

}