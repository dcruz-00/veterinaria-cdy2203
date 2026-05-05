package com.duoc.veterinaria;

import com.duoc.veterinaria.appointment.AppointmentService;
import com.duoc.veterinaria.care.CareService;
import com.duoc.veterinaria.invoice.InvoiceService;
import com.duoc.veterinaria.medication.MedicationService;
import com.duoc.veterinaria.patient.PatientService;
import com.duoc.veterinaria.web.WebController;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;
import org.springframework.ui.Model;
import java.util.ArrayList;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.*;

class WebControllerTest {

    @Mock private PatientService patientService;
    @Mock private AppointmentService appointmentService;
    @Mock private CareService careService;
    @Mock private MedicationService medicationService;
    @Mock private InvoiceService invoiceService;
    @Mock private Model model;

    @InjectMocks
    private WebController webController;

    public WebControllerTest() {
        MockitoAnnotations.openMocks(this);
    }

    @Test
    void testLogin() {
        assertEquals("login", webController.login());
    }

    @Test
    void testDashboard() {
        assertEquals("dashboard", webController.dashboard());
    }

    @Test
    void testPatients() {
        when(patientService.getAllPatients()).thenReturn(new ArrayList<>());
        assertEquals("patients", webController.patients(model));
        verify(model).addAttribute(eq("patients"), any());
    }

    @Test
    void testAppointments() {
        when(appointmentService.getAllAppointments()).thenReturn(new ArrayList<>());
        assertEquals("appointments", webController.appointments(model));
        verify(model).addAttribute(eq("appointments"), any());
    }

    @Test
    void testCares() {
        when(careService.getAllCares()).thenReturn(new ArrayList<>());
        assertEquals("cares", webController.cares(model));
        verify(model).addAttribute(eq("cares"), any());
    }

    @Test
    void testMedications() {
        when(medicationService.getAllMedications()).thenReturn(new ArrayList<>());
        assertEquals("medications", webController.medications(model));
        verify(model).addAttribute(eq("medications"), any());
    }

    @Test
    void testInvoices() {
        when(invoiceService.getAllInvoices()).thenReturn(new ArrayList<>());
        assertEquals("invoices", webController.invoices(model));
        verify(model).addAttribute(eq("invoices"), any());
    }
}