package com.example.hireflow.model;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;

@Entity
@Table(name = "organizations")
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class Organization {

    @Id
//    @GeneratedValue(generator = "org-id-gen")
//    @org.hibernate.annotations.GenericGenerator(
//            name = "org-id-gen",
//            type = com.example.hireflow.config.PrefixedSequenceIdGenerator.class,
//            parameters = {
//                    @org.hibernate.annotations.Parameter(name = "sequence_name", value = "organization_seq"),
//                    @org.hibernate.annotations.Parameter(name = PrefixedSequenceIdGenerator.PREFIX_PARAM, value = "ORG-"),
//                    @org.hibernate.annotations.Parameter(name = PrefixedSequenceIdGenerator.NUMBER_FORMAT_PARAM, value = "%06d"),
//                    @org.hibernate.annotations.Parameter(name = "increment_size", value = "1")
//            }
//    )
    @Column(nullable = false, updatable = false)
    private String id;

    @Column(nullable = false, unique = true, length = 200)
    private String name;

    @Column(nullable = false, unique = true)
    private String email;

    private String description;

    private String website;

    @ManyToOne(optional = false)
    @JoinColumn(name = "created_by_user_id", nullable = false)
    private User createdBy;

    @Column(nullable = false)
    private LocalDateTime createdAt;

    @PrePersist
    void onCreate() {
        if (createdAt == null) createdAt = LocalDateTime.now();
    }
}
