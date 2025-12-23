package com.hms.entity;

import jakarta.persistence.*;
import lombok.Data;
import java.time.LocalDate;

@Entity
@Data
@Table(name = "patients")
public class Patient {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String fullName;
    private int age;
    private String gender;
    private String contactNumber;

    @Column(columnDefinition = "TEXT")
    private String photoUrl; // Base64 or S3 URL

    private LocalDate registrationDate;

    @PrePersist
    public void onCreate() {
        this.registrationDate = LocalDate.now();
    }
}
