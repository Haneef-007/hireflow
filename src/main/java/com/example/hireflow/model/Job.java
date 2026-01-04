package com.example.hireflow.model;

import com.example.hireflow.config.PrefixedSequenceIdGenerator;
import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Entity
@Table(name = "jobs")
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class Job {

//    @SuppressWarnings({"deprecation", "removal"})
    @Id
//    @GeneratedValue(generator = "job-id-gen")
//    @org.hibernate.annotations.GenericGenerator(
//            name = "job-id-gen",
//            type = com.example.hireflow.config.PrefixedSequenceIdGenerator.class,
//            parameters = {
//                    @org.hibernate.annotations.Parameter(name = "sequence_name", value = "job_seq"),
//                    @org.hibernate.annotations.Parameter(name = PrefixedSequenceIdGenerator.PREFIX_PARAM, value = "JOB-"),
//                    @org.hibernate.annotations.Parameter(name = PrefixedSequenceIdGenerator.NUMBER_FORMAT_PARAM, value = "%06d"),
//                    @org.hibernate.annotations.Parameter(name = "increment_size", value = "1")
//            }
//    )
    @Column(nullable = false, updatable = false)
    private String id;

    @Column(nullable = false, length = 200)
    private String title;

    @Column(nullable = false, length = 2000)
    private String description;

    private String requiredSkills;

    private String experience;

    private String location;

    private String employmentType;

    @ManyToOne(optional = false)
    @JoinColumn(name = "organization_id", nullable = false)
    private Organization organization;

    @Column(nullable = false)
    private LocalDate effectiveDate;

    @Column(nullable = false)
    private LocalDate expiryDate;

    @Column(nullable = false)
    private LocalDateTime createdAt;

    @PrePersist
    void onCreate() {
        if (createdAt == null) createdAt = LocalDateTime.now();
    }
}

