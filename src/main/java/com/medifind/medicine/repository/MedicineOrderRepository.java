package com.medifind.medicine.repository;
import com.medifind.medicine.entity.MedicineOrder;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
public interface MedicineOrderRepository extends JpaRepository<MedicineOrder, Long> {
    List<MedicineOrder> findByPatientUsernameOrderByCreatedAtDesc(String username);
}
