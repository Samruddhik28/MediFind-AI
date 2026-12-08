package com.medifind.medicine.repository;
import com.medifind.medicine.entity.Pharmacy;
import org.springframework.data.jpa.repository.JpaRepository;
public interface PharmacyRepository extends JpaRepository<Pharmacy, Long> {}
