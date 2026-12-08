package com.medifind.medicine.controller;

import com.medifind.medicine.service.MedicineService;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequestMapping("/patient")
public class PatientController {
    private final MedicineService service;
    public PatientController(MedicineService service){this.service=service;}

    @GetMapping("/dashboard")
    public String dashboard(Model model) {
        model.addAttribute("medicines", service.allMedicines().stream().limit(6).toList());
        return "patient/dashboard";
    }

    @GetMapping("/search")
    public String search(@RequestParam(required=false, defaultValue="") String q, Model model) {
        model.addAttribute("q", q);
        model.addAttribute("medicines", service.search(q));
        return "patient/search";
    }

    @PostMapping("/reserve/{id}")
    public String reserve(@PathVariable Long id, Authentication auth, RedirectAttributes redirect) {
        try {
            var order=service.reserve(id, auth.getName());
            redirect.addFlashAttribute("success", "Reservation created. Demo PIN: " + order.getPinCode() + " (not sent by SMS/email).");
            return "redirect:/patient/orders";
        } catch (RuntimeException ex) {
            redirect.addFlashAttribute("error", ex.getMessage());
            return "redirect:/patient/search";
        }
    }

    @GetMapping("/orders")
    public String orders(Authentication auth, Model model) {
        model.addAttribute("orders", service.patientOrders(auth.getName()));
        return "patient/orders";
    }

    @PostMapping("/verify/{id}")
    public String verify(@PathVariable Long id, @RequestParam String pin, Authentication auth, RedirectAttributes redirect) {
        try {
            boolean ok=service.verifyPin(id, pin, auth.getName());
            if(ok) redirect.addFlashAttribute("success","PIN verified. Reservation confirmed.");
            else redirect.addFlashAttribute("error","Incorrect PIN. Please try again.");
        } catch(RuntimeException ex) { redirect.addFlashAttribute("error",ex.getMessage()); }
        return "redirect:/patient/orders";
    }
}
