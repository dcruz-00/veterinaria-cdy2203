package com.duoc.veterinaria;

import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;
import org.springframework.http.ResponseEntity;
import com.duoc.veterinaria.medication.MedicationService;
import com.duoc.veterinaria.medication.MedicationController;
import com.duoc.veterinaria.medication.Medication;
import java.util.Arrays;
import java.util.List;
import java.util.Optional;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.*;

class MedicationControllerTest {

    @Mock
    private MedicationService medicationService;

    @InjectMocks
    private MedicationController medicationController;

    public MedicationControllerTest() {
        MockitoAnnotations.openMocks(this);
    }

    @Test
    void testGetAllMedications() {
        Medication med1 = new Medication();
        med1.setId(1L);
        med1.setName("Antibiótico");
        med1.setCost(12000.0);

        Medication med2 = new Medication();
        med2.setId(2L);
        med2.setName("Analgésico");
        med2.setCost(9000.0);

        when(medicationService.getAllMedications()).thenReturn(Arrays.asList(med1, med2));

        List<Medication> result = medicationController.getAllMedications();

        assertEquals(2, result.size());
        assertEquals("Antibiótico", result.get(0).getName());
        verify(medicationService, times(1)).getAllMedications();
    }

    @Test
    void testGetMedicationById() {
        Medication med = new Medication();
        med.setId(1L);
        med.setName("Antibiótico");
        med.setCost(12000.0);

        when(medicationService.getMedicationById(1L)).thenReturn(Optional.of(med));

        ResponseEntity<Medication> result = medicationController.getMedicationById(1L);

        assertEquals("Antibiótico", result.getBody().getName());
        verify(medicationService, times(1)).getMedicationById(1L);
    }

    @Test
    void testSaveMedication() {
        Medication med = new Medication();
        med.setName("Antibiótico");
        med.setCost(12000.0);

        when(medicationService.saveMedication(med)).thenReturn(med);

        Medication result = medicationController.saveMedication(med);

        assertEquals("Antibiótico", result.getName());
        verify(medicationService, times(1)).saveMedication(med);
    }

    @Test
    void testDeleteMedication() {
        medicationController.deleteMedication(1L);
        verify(medicationService, times(1)).deleteMedication(1L);
    }
}