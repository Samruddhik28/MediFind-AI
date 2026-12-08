package com.medifind.medicine.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;

@Entity
public class Medicine {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @NotBlank @Column(nullable=false) private String name;
    private String strength;
    private String activeIngredient;
    @NotNull @DecimalMin("0.0") private Double price = 0.0;
    @Min(0) private Integer quantity = 0;
    private String expiryDate;
    @ManyToOne(fetch=FetchType.EAGER) private Pharmacy pharmacy;

    public Medicine() {}
    public Medicine(String name, String strength, String activeIngredient, Double price, Integer quantity, String expiryDate, Pharmacy pharmacy) {
        this.name=name; this.strength=strength; this.activeIngredient=activeIngredient; this.price=price; this.quantity=quantity; this.expiryDate=expiryDate; this.pharmacy=pharmacy;
    }
    public Long getId(){return id;} public String getName(){return name;} public void setName(String name){this.name=name;}
    public String getStrength(){return strength;} public void setStrength(String strength){this.strength=strength;}
    public String getActiveIngredient(){return activeIngredient;} public void setActiveIngredient(String activeIngredient){this.activeIngredient=activeIngredient;}
    public Double getPrice(){return price;} public void setPrice(Double price){this.price=price;}
    public Integer getQuantity(){return quantity;} public void setQuantity(Integer quantity){this.quantity=quantity;}
    public String getExpiryDate(){return expiryDate;} public void setExpiryDate(String expiryDate){this.expiryDate=expiryDate;}
    public Pharmacy getPharmacy(){return pharmacy;} public void setPharmacy(Pharmacy pharmacy){this.pharmacy=pharmacy;}
    public boolean isAvailable(){return quantity != null && quantity > 0;}
}
