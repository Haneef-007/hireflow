package com.example.hireflow.model;

import com.example.hireflow.config.PrefixedSequenceIdGenerator;
import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;

@Entity
@Table(name = "employees", uniqueConstraints = {
        @UniqueConstraint(columnNames = {"user_id"})
})
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Employee {

    @Id
//    @GeneratedValue(generator = "emp-id-gen")
//    @org.hibernate.annotations.GenericGenerator(
//            name = "emp-id-gen",
//            type = PrefixedSequenceIdGenerator.class,
//            parameters = {
//                    @org.hibernate.annotations.Parameter(name = "sequence_name", value = "employee_seq"),
//                    @org.hibernate.annotations.Parameter(name = PrefixedSequenceIdGenerator.PREFIX_PARAM, value = "EMP-"),
//                    @org.hibernate.annotations.Parameter(name = PrefixedSequenceIdGenerator.NUMBER_FORMAT_PARAM, value = "%06d")
//            }
//    )
    @Column(nullable = false, updatable = false)
    private String id;

    @OneToOne(optional = false)
    @JoinColumn(name = "user_id", nullable = false, unique = true)
    private User user;

    @ManyToOne
    @JoinColumn(name = "organization_id")
    private Organization organization;

    private String title;

    private LocalDateTime createdAt;

    @PrePersist
    void onCreate() {
        if (createdAt == null) createdAt = LocalDateTime.now();
    }
}
