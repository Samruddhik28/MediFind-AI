package com.medifind.medicine.service;

import com.medifind.medicine.entity.Medicine;
import com.medifind.medicine.entity.MedicineOrder;
import com.medifind.medicine.repository.MedicineOrderRepository;
import com.medifind.medicine.repository.MedicineRepository;
import com.medifind.medicine.repository.PharmacyRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;
import java.util.concurrent.ThreadLocalRandom;

@Service
public class MedicineService {
    private final MedicineRepository medicines;
    private final PharmacyRepository pharmacies;
    private final MedicineOrderRepository orders;

    public MedicineService(MedicineRepository medicines, PharmacyRepository pharmacies, MedicineOrderRepository orders) {
        this.medicines=medicines; this.pharmacies=pharmacies; this.orders=orders;
    }
    public List<Medicine> search(String q) {
        if (q == null || q.isBlank()) return medicines.findAll();
        return medicines.findByNameContainingIgnoreCase(q.trim());
    }
    public List<Medicine> allMedicines(){return medicines.findAll();}
    public long pharmacyCount(){return pharmacies.count();}
    public long orderCount(){return orders.count();}
    public long medicineCount(){return medicines.count();}
    public List<MedicineOrder> patientOrders(String username){return orders.findByPatientUsernameOrderByCreatedAtDesc(username);}

    @Transactional
    public MedicineOrder reserve(Long medicineId, String username) {
        Medicine medicine = medicines.findById(medicineId).orElseThrow(() -> new IllegalArgumentException("Medicine not found."));
        if (medicine.getQuantity() == null || medicine.getQuantity() < 1) throw new IllegalStateException("This medicine is currently out of stock.");
        medicine.setQuantity(medicine.getQuantity() - 1);
        String pin = String.format("%06d", ThreadLocalRandom.current().nextInt(0, 1_000_000));
        MedicineOrder order = new MedicineOrder(username, medicine, medicine.getPharmacy(), "PENDING_OTP", pin);
        return orders.save(order);
    }

    @Transactional
    public boolean verifyPin(Long orderId, String pin, String username) {
        MedicineOrder order = orders.findById(orderId).orElseThrow(() -> new IllegalArgumentException("Order not found."));
        if (!order.getPatientUsername().equals(username)) throw new IllegalArgumentException("You cannot verify this order.");
        if (order.getPinCode().equals(pin)) { order.setStatus("CONFIRMED"); orders.save(order); return true; }
        return false;
    }
}
