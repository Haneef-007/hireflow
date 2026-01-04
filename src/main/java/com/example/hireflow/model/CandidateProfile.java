package com.example.hireflow.model;

import com.example.hireflow.config.PrefixedSequenceIdGenerator;
import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import lombok.*;

@Entity
@Table(name = "candidate_profiles")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class CandidateProfile {

    @Id
//    @GeneratedValue(generator = "cand-id-gen")
//    @org.hibernate.annotations.GenericGenerator(
//            name = "cand-id-gen",
//            type = com.example.hireflow.config.PrefixedSequenceIdGenerator.class,
//            parameters = {
//                    @org.hibernate.annotations.Parameter(name = "sequence_name", value = "candidate_profile_seq"),
//                    @org.hibernate.annotations.Parameter(name = PrefixedSequenceIdGenerator.PREFIX_PARAM, value = "CAND-"),
//                    @org.hibernate.annotations.Parameter(name = PrefixedSequenceIdGenerator.NUMBER_FORMAT_PARAM, value = "%06d"),
//                    @org.hibernate.annotations.Parameter(name = "increment_size", value = "1")
//            }
//    )
    @Column(nullable = false, updatable = false)
    private String id;

    @NotNull(message = "User is required")
    @OneToOne
    @JoinColumn(name = "user_id", nullable = false, unique = true)
    private User user;

    @NotBlank(message = "First name is required")
    @Size(min = 2, max = 50)
    @Pattern(regexp = "^[A-Za-z][A-Za-z .'-]*$", message = "First name contains invalid characters")
    @Column(nullable = false, length = 50)
    private String firstName;

    @NotBlank(message = "Last name is required")
    @Size(min = 1, max = 50)
    @Pattern(regexp = "^[A-Za-z][A-Za-z .'-]*$", message = "Last name contains invalid characters")
    @Column(nullable = false, length = 50)
    private String lastName;

    @Size(max = 2000)
    @Column(length = 2000)
    private String summary;

    @Min(0)
    @Max(60)
    private Integer experienceYears;

    @Size(max = 1000)
    @Column(length = 1000)
    private String skills;

    @NotBlank(message = "Phone number is required")
    @Pattern(regexp = "^(\\+\\d{1,3}[- ]?)?\\d{10,15}$", message = "Invalid phone number format")
    @Column(length = 20)
    private String phoneNumber;

    @Email
    @Size(max = 254)
    @Column(length = 254)
    private String alternateEmail;

    @NotNull
    @Min(0)
    @Max(180)
    private Integer noticePeriodDays;
}