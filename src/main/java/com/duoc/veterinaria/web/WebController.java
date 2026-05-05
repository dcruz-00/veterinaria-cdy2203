package com.duoc.veterinaria.web;

import com.duoc.veterinaria.appointment.AppointmentService;
import com.duoc.veterinaria.care.CareService;
import com.duoc.veterinaria.invoice.InvoiceService;
import com.duoc.veterinaria.medication.MedicationService;
import com.duoc.veterinaria.patient.PatientService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("/web")
public class WebController {

    @Autowired private PatientService patientService;
    @Autowired private AppointmentService appointmentService;
    @Autowired private CareService careService;
    @Autowired private MedicationService medicationService;
    @Autowired private InvoiceService invoiceService;

    @GetMapping("/login")
    public String login() {
        return "login";
    }

    @GetMapping("/dashboard")
    public String dashboard() {
        return "dashboard";
    }

    @GetMapping("/patients")
    public String patients(Model model) {
        model.addAttribute("patients", patientService.getAllPatients());
        return "patients";
    }

    @GetMapping("/appointments")
    public String appointments(Model model) {
        model.addAttribute("appointments", appointmentService.getAllAppointments());
        return "appointments";
    }

    @GetMapping("/cares")
    public String cares(Model model) {
        model.addAttribute("cares", careService.getAllCares());
        return "cares";
    }

    @GetMapping("/medications")
    public String medications(Model model) {
        model.addAttribute("medications", medicationService.getAllMedications());
        return "medications";
    }

    @GetMapping("/invoices")
    public String invoices(Model model) {
        model.addAttribute("invoices", invoiceService.getAllInvoices());
        return "invoices";
    }
}