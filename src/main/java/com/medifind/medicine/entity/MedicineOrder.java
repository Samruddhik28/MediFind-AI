package com.medifind.medicine.entity;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name="medicine_orders")
public class MedicineOrder {
    @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long id;
    private String patientUsername;
    @ManyToOne(fetch=FetchType.EAGER) private Medicine medicine;
    @ManyToOne(fetch=FetchType.EAGER) private Pharmacy pharmacy;
    private String status;
    private String pinCode;
    private LocalDateTime createdAt;

    public MedicineOrder() {}
    public MedicineOrder(String patientUsername, Medicine medicine, Pharmacy pharmacy, String status, String pinCode) {
        this.patientUsername=patientUsername; this.medicine=medicine; this.pharmacy=pharmacy; this.status=status; this.pinCode=pinCode; this.createdAt=LocalDateTime.now();
    }
    public Long getId(){return id;} public String getPatientUsername(){return patientUsername;}
    public Medicine getMedicine(){return medicine;} public Pharmacy getPharmacy(){return pharmacy;}
    public String getStatus(){return status;} public void setStatus(String status){this.status=status;}
    public String getPinCode(){return pinCode;} public LocalDateTime getCreatedAt(){return createdAt;}
}
