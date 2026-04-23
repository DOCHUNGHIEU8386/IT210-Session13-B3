package com.example.it210session13b3.entity;


import jakarta.persistence.*;
import java.util.*;

@Entity
@Table(name = "prescriptions")
public class Prescription {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String patientName;

    @OneToMany(
            mappedBy = "prescription",
            cascade = CascadeType.ALL,
            orphanRemoval = true,
            fetch = FetchType.LAZY
    )
    private List<PrescriptionDetail> details = new ArrayList<>();

    public void addDetail(PrescriptionDetail d) {
        details.add(d);
        d.setPrescription(this);
    }

    public void removeDetail(PrescriptionDetail d) {
        details.remove(d);
        d.setPrescription(null);
    }

    // getter setter
    public Long getId() { return id; }

    public String getPatientName() { return patientName; }

    public void setPatientName(String patientName) {
        this.patientName = patientName;
    }

    public List<PrescriptionDetail> getDetails() {
        return details;
    }
}