package com.medifind.medicine.entity;

import jakarta.persistence.*;

@Entity
public class Pharmacy {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column(nullable=false) private String name;
    private String address;
    private String city;
    private boolean verified = true;

    public Pharmacy() {}
    public Pharmacy(String name, String address, String city, boolean verified) {
        this.name=name; this.address=address; this.city=city; this.verified=verified;
    }
    public Long getId(){return id;} public String getName(){return name;}
    public void setName(String name){this.name=name;}
    public String getAddress(){return address;} public void setAddress(String address){this.address=address;}
    public String getCity(){return city;} public void setCity(String city){this.city=city;}
    public boolean isVerified(){return verified;} public void setVerified(boolean verified){this.verified=verified;}
}
