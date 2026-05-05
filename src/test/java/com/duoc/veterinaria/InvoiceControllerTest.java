package com.duoc.veterinaria;

import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;
import org.springframework.http.ResponseEntity;
import com.duoc.veterinaria.invoice.InvoiceService;
import com.duoc.veterinaria.invoice.InvoiceController;
import com.duoc.veterinaria.invoice.Invoice;
import com.duoc.veterinaria.invoice.InvoiceDetailDTO;
import com.duoc.veterinaria.care.Care;
import com.duoc.veterinaria.medication.Medication;
import java.util.Arrays;
import java.util.List;
import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class InvoiceControllerTest {

    @Mock
    private InvoiceService invoiceService;

    @InjectMocks
    private InvoiceController invoiceController;

    public InvoiceControllerTest() {
        MockitoAnnotations.openMocks(this);
    }

    private Invoice buildInvoice(Long id) {
        Care care = new Care();
        care.setId(1L);
        care.setName("Vacuna");
        care.setCost(15000.0);

        Medication med = new Medication();
        med.setId(1L);
        med.setName("Antibiótico");
        med.setCost(10000.0);

        Invoice invoice = new Invoice();
        invoice.setId(id);
        invoice.setPatientName("Firulais");
        invoice.setCares(Arrays.asList(care));
        invoice.setMedications(Arrays.asList(med));
        invoice.setAdditionalCharges(500.0);
        invoice.setTotalCost(25500.0);
        return invoice;
    }

    @Test
    void testGetAllInvoices() {
        Invoice inv1 = buildInvoice(1L);
        Invoice inv2 = buildInvoice(2L);

        when(invoiceService.getAllInvoices()).thenReturn(Arrays.asList(inv1, inv2));

        List<Invoice> result = invoiceController.getAllInvoices();

        assertEquals(2, result.size());
        assertEquals("Firulais", result.get(0).getPatientName());
        verify(invoiceService, times(1)).getAllInvoices();
    }

    @Test
    void testGetInvoiceById() {
        Invoice invoice = buildInvoice(1L);

        when(invoiceService.getInvoiceById(1L)).thenReturn(invoice);

        Invoice result = invoiceController.getInvoiceById(1L);

        assertEquals("Firulais", result.getPatientName());
        verify(invoiceService, times(1)).getInvoiceById(1L);
    }

    @Test
    void testGetInvoiceDetail_found() {
        Invoice invoice = buildInvoice(1L);

        when(invoiceService.getInvoiceById(1L)).thenReturn(invoice);

        ResponseEntity<InvoiceDetailDTO> result = invoiceController.getInvoiceDetail(1L);

        assertEquals(200, result.getStatusCode().value());
        assertEquals("Firulais", result.getBody().getPatientName());
        verify(invoiceService, times(1)).getInvoiceById(1L);
    }

    @Test
    void testGetInvoiceDetail_notFound() {
        when(invoiceService.getInvoiceById(99L)).thenReturn(null);

        ResponseEntity<InvoiceDetailDTO> result = invoiceController.getInvoiceDetail(99L);

        assertEquals(404, result.getStatusCode().value());
        verify(invoiceService, times(1)).getInvoiceById(99L);
    }

    @Test
    void testPrintInvoice_found() {
        Invoice invoice = buildInvoice(1L);

        when(invoiceService.getInvoiceById(1L)).thenReturn(invoice);

        ResponseEntity<?> result = invoiceController.printInvoice(1L);

        assertEquals(200, result.getStatusCode().value());
        verify(invoiceService, times(1)).getInvoiceById(1L);
    }

    @Test
    void testPrintInvoice_notFound() {
        when(invoiceService.getInvoiceById(99L)).thenReturn(null);

        ResponseEntity<?> result = invoiceController.printInvoice(99L);

        assertEquals(404, result.getStatusCode().value());
        verify(invoiceService, times(1)).getInvoiceById(99L);
    }

    @Test
    void testSaveInvoice() {
        Invoice invoice = buildInvoice(null);

        when(invoiceService.saveInvoice(invoice)).thenReturn(invoice);

        Invoice result = invoiceController.saveInvoice(invoice);

        assertEquals("Firulais", result.getPatientName());
        verify(invoiceService, times(1)).saveInvoice(invoice);
    }

    @Test
    void testDeleteInvoice() {
        invoiceController.deleteInvoice(1L);
        verify(invoiceService, times(1)).deleteInvoice(1L);
    }
}