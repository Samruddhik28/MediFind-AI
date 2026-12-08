package com.medifind.medicine.config;

import com.medifind.medicine.entity.Medicine;
import com.medifind.medicine.entity.Pharmacy;
import com.medifind.medicine.repository.MedicineRepository;
import com.medifind.medicine.repository.PharmacyRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class DataInitializer {
    @Bean
    CommandLineRunner seedDemoData(PharmacyRepository pharmacies, MedicineRepository medicines) {
        return args -> {
            if (pharmacies.count() == 0) {
                Pharmacy p1=pharmacies.save(new Pharmacy("CarePlus Pharmacy","Main Road, Baramati","Baramati",true));
                Pharmacy p2=pharmacies.save(new Pharmacy("Wellness Medical Store","Station Road, Baramati","Baramati",false));
                medicines.save(new Medicine("Paracetamol","500 mg","Paracetamol",25.0,42,"2027-12",p1));
                medicines.save(new Medicine("Cetirizine","10 mg","Cetirizine",18.0,24,"2027-08",p1));
                medicines.save(new Medicine("Vitamin C","500 mg","Ascorbic acid",60.0,15,"2027-10",p2));
                medicines.save(new Medicine("ORS","Standard sachet","Oral rehydration salts",22.0,0,"2027-06",p2));
            }
        };
    }
}
