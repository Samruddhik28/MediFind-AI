package com.medifind.medicine.controller;

import com.medifind.medicine.entity.Medicine;
import com.medifind.medicine.repository.MedicineRepository;
import com.medifind.medicine.repository.MedicineOrderRepository;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequestMapping("/pharmacy")
public class PharmacyController {
    private final MedicineRepository medicines;
    private final MedicineOrderRepository orders;
    public PharmacyController(MedicineRepository medicines, MedicineOrderRepository orders){this.medicines=medicines;this.orders=orders;}

    @GetMapping("/dashboard")
    public String dashboard(Model model){
        model.addAttribute("medicines", medicines.findAll());
        model.addAttribute("orders", orders.findAll());
        model.addAttribute("medicineCount", medicines.count());
        model.addAttribute("orderCount", orders.count());
        return "pharmacy/dashboard";
    }

    @PostMapping("/medicine")
    public String addMedicine(@RequestParam String name, @RequestParam(required=false) String strength,
        @RequestParam(required=false) String ingredient, @RequestParam Double price, @RequestParam Integer quantity,
        RedirectAttributes redirect) {
        // Demo inventory entry uses the first configured pharmacy. Add pharmacy selection for a multi-store deployment.
        var pharmacy = medicines.findAll().stream().map(Medicine::getPharmacy).filter(p -> p != null).findFirst().orElse(null);
        if (pharmacy == null) { redirect.addFlashAttribute("error","No pharmacy exists yet. Restart the app to load sample data."); return "redirect:/pharmacy/dashboard"; }
        Medicine m = new Medicine(name, strength, ingredient, price, quantity, "", pharmacy);
        medicines.save(m);
        redirect.addFlashAttribute("success","Medicine added to demo inventory.");
        return "redirect:/pharmacy/dashboard";
    }
}
