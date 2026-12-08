package com.medifind.medicine.controller;

import com.medifind.medicine.repository.MedicineRepository;
import com.medifind.medicine.repository.MedicineOrderRepository;
import com.medifind.medicine.repository.PharmacyRepository;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequestMapping("/admin")
public class AdminController {
    private final PharmacyRepository pharmacies;
    private final MedicineRepository medicines;
    private final MedicineOrderRepository orders;
    public AdminController(PharmacyRepository pharmacies, MedicineRepository medicines, MedicineOrderRepository orders){
        this.pharmacies=pharmacies;this.medicines=medicines;this.orders=orders;
    }
    @GetMapping("/dashboard")
    public String dashboard(Model model){
        model.addAttribute("pharmacies",pharmacies.findAll());
        model.addAttribute("medicineCount",medicines.count());
        model.addAttribute("orderCount",orders.count());
        model.addAttribute("pharmacyCount",pharmacies.count());
        return "admin/dashboard";
    }
    @PostMapping("/pharmacy/{id}/verify")
    public String verify(@PathVariable Long id, RedirectAttributes redirect){
        var pharmacy=pharmacies.findById(id).orElseThrow();
        pharmacy.setVerified(true); pharmacies.save(pharmacy);
        redirect.addFlashAttribute("success","Pharmacy marked as verified.");
        return "redirect:/admin/dashboard";
    }
}
