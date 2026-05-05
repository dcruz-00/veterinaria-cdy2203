package com.duoc.veterinaria.invoice;

import com.duoc.veterinaria.care.Care;
import com.duoc.veterinaria.medication.Medication;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;

public class InvoiceDetailDTO {
    private Long id;
    private String patientName;
    private LocalDate date;
    private LocalTime time;
    private List<Care> cares;
    private List<Medication> medications;
    private Double additionalCharges;
    private Double totalCost;

    public InvoiceDetailDTO(Invoice invoice) {
        this.id = invoice.getId();
        this.patientName = invoice.getPatientName();
        this.date = invoice.getDate();
        this.time = invoice.getTime();
        this.cares = invoice.getCares();
        this.medications = invoice.getMedications();
        this.additionalCharges = invoice.getAdditionalCharges();
        this.totalCost = invoice.getTotalCost();
    }

    public Long getId() { return id; }
    public String getPatientName() { return patientName; }
    public LocalDate getDate() { return date; }
    public LocalTime getTime() { return time; }
    public List<Care> getCares() { return cares; }
    public List<Medication> getMedications() { return medications; }
    public Double getAdditionalCharges() { return additionalCharges; }
    public Double getTotalCost() { return totalCost; }
}