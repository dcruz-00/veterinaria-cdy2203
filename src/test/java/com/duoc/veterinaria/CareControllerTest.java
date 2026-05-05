package com.duoc.veterinaria;

import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;
import org.springframework.http.ResponseEntity;
import com.duoc.veterinaria.care.CareService;
import com.duoc.veterinaria.care.CareController;
import com.duoc.veterinaria.care.Care;
import java.util.Arrays;
import java.util.List;
import java.util.Optional;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.*;

class CareControllerTest {

    @Mock
    private CareService careService;

    @InjectMocks
    private CareController careController;

    public CareControllerTest() {
        MockitoAnnotations.openMocks(this);
    }

    @Test
    void testGetAllCares() {
        Care care1 = new Care();
        care1.setId(1L);
        care1.setName("Vacuna");
        care1.setCost(15000.0);

        Care care2 = new Care();
        care2.setId(2L);
        care2.setName("Baño");
        care2.setCost(8000.0);

        when(careService.getAllCares()).thenReturn(Arrays.asList(care1, care2));

        List<Care> result = careController.getAllCares();

        assertEquals(2, result.size());
        assertEquals("Vacuna", result.get(0).getName());
        verify(careService, times(1)).getAllCares();
    }

    @Test
    void testGetCareById() {
        Care care = new Care();
        care.setId(1L);
        care.setName("Vacuna");
        care.setCost(15000.0);

        when(careService.getCareById(1L)).thenReturn(Optional.of(care));

        ResponseEntity<Care> result = careController.getCareById(1L);

        assertEquals("Vacuna", result.getBody().getName());
        verify(careService, times(1)).getCareById(1L);
    }

    @Test
    void testSaveCare() {
        Care care = new Care();
        care.setName("Vacuna");
        care.setCost(15000.0);

        when(careService.saveCare(care)).thenReturn(care);

        Care result = careController.saveCare(care);

        assertEquals("Vacuna", result.getName());
        verify(careService, times(1)).saveCare(care);
    }

    @Test
    void testDeleteCare() {
        careController.deleteCare(1L);
        verify(careService, times(1)).deleteCare(1L);
    }
}