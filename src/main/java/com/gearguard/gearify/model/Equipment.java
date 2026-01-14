package com.gearguard.gearify.model;

import com.gearguard.gearify.Enumerators.EquipmentStatus;
import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Entity
@Table(name = "equipments")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Equipment {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // ---------------- BASIC INFO ----------------

    @Column(nullable = false)
    private String name;

    @Column(unique = true)
    private String serialNumber;

    private String location;

    private String department;

    // ---------------- DATES ----------------

    @Column(nullable = false)
    private LocalDate purchaseDate;

    private LocalDate installationDate;

    private LocalDate warrantyEndDate;

    // ---------------- STATUS ----------------

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private EquipmentStatus status;

    // ---------------- RELATIONS ----------------

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "company_id", nullable = false)
    private Company company;


    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "default_team_id")
    private Team defaultTeam;
    // ---------------- AUDIT ----------------

    @Column(updatable = false)
    private LocalDateTime createdAt;

    private LocalDateTime updatedAt;

    // ---------------- LIFECYCLE HOOKS ----------------

    @PrePersist
    protected void onCreate() {
        this.createdAt = LocalDateTime.now();
        this.updatedAt = LocalDateTime.now();
        this.status = EquipmentStatus.ACTIVE;
    }

    @PreUpdate
    protected void onUpdate() {
        this.updatedAt = LocalDateTime.now();
    }
}
